package com.infy.networkms.service;

import java.util.List;

import com.infy.networkms.entity.ConnectionCategory;

public interface ConnectionCategoryService {

	void addCategory(Long userId, Long connectionId, String categoryName);
    List<ConnectionCategory> getCategories(Long userId);
}
