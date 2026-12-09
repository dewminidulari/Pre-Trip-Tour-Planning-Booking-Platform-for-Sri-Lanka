package com.ceyloncompass.adminside.utils;

import com.ceyloncompass.adminside.dto.common.PagedResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class MongoQueryHelper {

    private static final Set<String> SENSITIVE_FIELDS = Set.of(
            "password", "passwordHash", "password_hash", "salt", "refreshToken", "refresh_token"
    );

    private MongoQueryHelper() {}

    public static Criteria idCriteria(String id) {
        if (id != null && ObjectId.isValid(id)) {
            return new Criteria().orOperator(
                    Criteria.where("_id").is(new ObjectId(id)),
                    Criteria.where("_id").is(id)
            );
        }
        return Criteria.where("_id").is(id);
    }

    public static Optional<Document> findById(MongoTemplate template, String collection, String id) {
        Document doc = template.findOne(new Query(idCriteria(id)), Document.class, collection);
        return Optional.ofNullable(doc);
    }

    public static PagedResult<Map<String, Object>> findPage(
            MongoTemplate template,
            String collection,
            Query baseQuery,
            int page,
            int size,
            boolean stripSensitive) {
        int safePage = Math.max(page, 0);
        int safeSize = size <= 0 ? 20 : Math.min(size, 100);

        long total = template.count(baseQuery, collection);

        baseQuery.skip((long) safePage * safeSize)
                .limit(safeSize)
                .with(Sort.by(Sort.Direction.DESC, "_id"));

        List<Document> docs = template.find(baseQuery, Document.class, collection);
        List<Map<String, Object>> items = docs.stream()
                .map(doc -> toMap(doc, stripSensitive))
                .toList();

        int totalPages = (int) Math.ceil((double) total / safeSize);
        return new PagedResult<>(items, safePage, safeSize, total, totalPages);
    }

    public static String resolveCollection(MongoTemplate template, String defaultName, String... alternatives) {
        if (template.collectionExists(defaultName)) {
            return defaultName;
        }
        for (String alt : alternatives) {
            if (template.collectionExists(alt)) {
                return alt;
            }
        }
        return defaultName;
    }

    public static Map<String, Object> toMap(Document doc, boolean stripSensitive) {
        if (doc == null) {
            return Map.of();
        }
        Map<String, Object> result = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : doc.entrySet()) {
            String key = entry.getKey();
            if (stripSensitive && SENSITIVE_FIELDS.contains(key)) {
                continue;
            }
            if ("_id".equals(key)) {
                result.put("id", normalizeValue(entry.getValue(), stripSensitive));
            } else {
                result.put(key, normalizeValue(entry.getValue(), stripSensitive));
            }
        }
        return result;
    }

    private static Object normalizeValue(Object value, boolean stripSensitive) {
        if (value instanceof ObjectId oid) {
            return oid.toHexString();
        }
        if (value instanceof Document nested) {
            return toMap(nested, stripSensitive);
        }
        if (value instanceof List<?> list) {
            List<Object> converted = new ArrayList<>(list.size());
            for (Object item : list) {
                converted.add(normalizeValue(item, stripSensitive));
            }
            return converted;
        }
        return value;
    }
}
