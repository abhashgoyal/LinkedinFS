package com.infy.networkms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.networkms.entity.ConnectionCategory;
import com.infy.networkms.repository.ConnectionCategoryRepository;

@Service
public class ConnectionCategoryServiceImpl implements ConnectionCategoryService {
	
	@Autowired
    private ConnectionCategoryRepository repository;

    @Override
    public void addCategory(Long userId, Long connectionId, String categoryName) {
    	ConnectionCategory category = new ConnectionCategory();
    	category.setUserId(userId);
    	category.setConnectionId(connectionId);
    	category.setCategoryName(categoryName);
        repository.save(category);
    }

    @Override
    public List<ConnectionCategory> getCategories(Long userId) {
        return repository.findByUserId(userId);
    }	
}