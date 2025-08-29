package com.what2eat.controller;

import com.what2eat.service.RestaurantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RestaurantController.class)
@ActiveProfiles("test")
class RestaurantControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private RestaurantService restaurantService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    void testSearchRestaurants_Success() throws Exception {
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("totalCount", 5);
        
        when(restaurantService.searchRestaurants(any()))
                .thenReturn(Mono.just(mockResponse));
        
        mockMvc.perform(get("/api/restaurants")
                .param("latitude", "25.0574")
                .param("longitude", "121.5278")
                .param("type", "chinese")
                .param("radius", "5000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalCount").value(5));
    }
    
    @Test
    void testSearchRestaurants_MissingRequiredParams() throws Exception {
        mockMvc.perform(get("/api/restaurants"))
                .andExpect(status().isBadRequest());
    }
}