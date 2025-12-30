package com.infy.networkms.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.infy.networkms.dto.ConnectionDTO;
import com.infy.networkms.dto.ResponseDTO;
import com.infy.networkms.entity.Connection;
import com.infy.networkms.exception.LinkedInException;
import com.infy.networkms.repository.ConnectionRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ConnectionServiceImpl implements ConnectionService {

	@Autowired
    private ConnectionRepository repository;

    @Override
    @CircuitBreaker(name = "networkService", fallbackMethod = "fallback")
    public ResponseDTO viewConnections(
            Long userId, String keyword,
            String industry, String location,
            String sortBy, int page, int size) {

        Page<Connection> pageData =
                repository.findByUserId(userId, PageRequest.of(page, size));

        List<ConnectionDTO> result =
                pageData.getContent().stream()
                        .filter(c -> keyword == null ||
                                c.getFullName().toLowerCase().contains(keyword.toLowerCase()) ||
                                c.getJobTitle().toLowerCase().contains(keyword.toLowerCase()))
                        .filter(c -> industry == null ||
                                industry.equalsIgnoreCase(c.getIndustry()))
                        .filter(c -> location == null ||
                                location.equalsIgnoreCase(c.getLocation()))
                        .sorted(sort(sortBy))
                        .map(this::map)
                        .toList();

        return new ResponseDTO(result, pageData.getTotalElements());
    }

    @Override
    public ResponseDTO peopleYouMayKnow(Long userId, int page, int size) throws LinkedInException {

        List<Connection> base = repository.findByUserId(userId);
        if (base.isEmpty())
            throw new LinkedInException("No data for suggestions");

        Connection ref = base.get(0);

        Page<Connection> pageData =
                repository.findPeopleYouMayKnow(
                        userId, ref.getIndustry(), ref.getLocation(),
                        PageRequest.of(page, size));

        return new ResponseDTO(
                pageData.getContent().stream().map(this::map).toList(),
                pageData.getTotalElements());
    }

    @Override
    public ResponseDTO mutualConnections(Long userId, Long targetUserId) {

        List<Long> a = repository.findConnectedUserIds(userId);
        List<Long> b = repository.findConnectedUserIds(targetUserId);

        List<Long> mutual = a.stream().filter(b::contains).toList();

        if (mutual.isEmpty())
            return new ResponseDTO(List.of(), 0);

        return new ResponseDTO(
                repository.findMutualConnections(userId, mutual)
                        .stream().map(this::map).toList(),
                mutual.size());
    }

    private Comparator<Connection> sort(String sortBy) {
        if ("recent".equalsIgnoreCase(sortBy))
            return Comparator.comparing(Connection::getLastActive).reversed();
        return Comparator.comparing(Connection::getConnectionStrength).reversed();
    }

    private ConnectionDTO map(Connection c) {
        return new ConnectionDTO(
                c.getId(), c.getFullName(), c.getJobTitle(),
                c.getIndustry(), c.getLocation(), c.getProfilePhotoUrl());
    }

    public ResponseDTO fallback(
            Long userId, String keyword,
            String industry, String location,
            String sortBy, int page, int size, Throwable ex) {

        log.error("Circuit breaker fallback", ex);
        return new ResponseDTO(List.of(), 0);
    }
}