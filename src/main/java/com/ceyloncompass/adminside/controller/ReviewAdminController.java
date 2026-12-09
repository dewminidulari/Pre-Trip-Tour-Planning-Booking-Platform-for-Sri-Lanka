package com.ceyloncompass.adminside.controller;

import com.ceyloncompass.adminside.dto.common.ApiResponse;
import com.ceyloncompass.adminside.dto.common.PagedResult;
import com.ceyloncompass.adminside.security.AdminAuthorizationService;
import com.ceyloncompass.adminside.service.ReviewAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/reviews")
@RequiredArgsConstructor
public class ReviewAdminController {

    private final ReviewAdminService reviewAdminService;
    private final AdminAuthorizationService authService;

    @GetMapping
    public ApiResponse<PagedResult<Map<String, Object>>> listReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        authService.verifyModule("REVIEWS");
        return ApiResponse.ok("Reviews fetched", reviewAdminService.listReviews(page, size));
    }

    @PatchMapping("/{reviewId}/moderation")
    public ApiResponse<Map<String, Object>> moderate(
            @PathVariable String reviewId,
            @RequestParam boolean approved) {
        authService.verifyModule("REVIEWS");
        return ApiResponse.ok("Review moderation updated", reviewAdminService.moderateReview(reviewId, approved));
    }

    @DeleteMapping("/{reviewId}")
    public ApiResponse<Void> delete(@PathVariable String reviewId) {
        authService.verifyModule("REVIEWS");
        reviewAdminService.deleteReview(reviewId);
        return ApiResponse.ok("Review deleted", null);
    }
}
