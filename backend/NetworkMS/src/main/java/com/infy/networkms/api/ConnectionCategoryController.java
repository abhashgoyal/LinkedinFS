package com.infy.networkms.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.networkms.dto.ApiResponse;
import com.infy.networkms.entity.ConnectionCategory;
//import com.infy.networkms.service.ConnectionCategoryService;
import com.infy.networkms.service.ConnectionCategoryServiceImpl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@RestController
@RequestMapping("/api/v1/connections/categories")
@Validated
public class ConnectionCategoryController {

	@Autowired
    private ConnectionCategoryServiceImpl service;

    @PostMapping
    public ApiResponse<String> addCategory(
            @RequestParam @NotNull Long userId,
            @RequestParam @NotNull Long connectionId,
            @RequestParam @NotBlank String categoryName) {

        service.addCategory(userId, connectionId, categoryName);
        return ApiResponse.success(null, "Category added");
    }

    @GetMapping
    public ApiResponse<List<ConnectionCategory>> viewCategories(
            @RequestParam @NotNull Long userId) {

        return ApiResponse.success(
                service.getCategories(userId),
                "Categories fetched");
    }
}
