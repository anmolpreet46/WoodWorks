package com.mohali.woodworks.Controller;

import com.mohali.woodworks.config.SecurityConfig;
import com.mohali.woodworks.controller.WoodController;
import com.mohali.woodworks.service.WoodService;
import lombok.With;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WoodController.class)
@Import(SecurityConfig.class)
public class WoodControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private WoodService woodService;
    @Test
    void getWoodReturnsOk() throws Exception{
        mockMvc.perform(get("/api/woods")).andExpect(status().isOk());
    }

    @Test
    void postWoodWithoutLoginIsRejected() throws Exception{
        mockMvc.perform(post("/api/woods")).andExpect(status().isUnauthorized());
    }
}
