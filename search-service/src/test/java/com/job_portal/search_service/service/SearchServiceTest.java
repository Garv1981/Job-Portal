package com.job_portal.search_service.service;

import com.job_portal.search_service.dto.JobSearchResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SetOperations;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    // 1. MOCK REDIS SO WE DON'T NEED A REAL IN-MEMORY DB
    @Mock
    private RedisTemplate<String, Object> redisTemplate;

    @Mock
    private SetOperations<String, Object> setOperations;

    @InjectMocks
    private SearchService searchService;

    @Test
    void testSearch_EmptyRedis_ReturnsEmptyList() {
        // ARRANGE: When looking up Redis keys, pretend Redis has no matching sets
        when(redisTemplate.opsForSet()).thenReturn(setOperations);
        when(setOperations.members(anyString())).thenReturn(null);

        // ACT
        List<JobSearchResponse> results = searchService.search("Java", "New York", 0, 10, "latest", "desc");

        // ASSERT: Result should be completely empty and not throw a NullPointerException
        assertNotNull(results);
        assertTrue(results.isEmpty());
        
        // Verify we pinged Redis for members
        verify(setOperations, atLeastOnce()).members(anyString());
    }
}
