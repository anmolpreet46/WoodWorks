package com.mohali.woodworks.Controller;

import com.mohali.woodworks.controller.EstimateController;
import com.mohali.woodworks.exception.ResourceNotFoundException;
import com.mohali.woodworks.service.EstimateService;
import com.mohali.woodworks.service.PdfService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EstimateController.class)
public class EstimateControllerTest{
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private EstimateService estimateService;
    @MockitoBean
    private PdfService pdfService;

    @Test
    void getSummaryReturns404WhenEstimateMissing() throws Exception{
        when(estimateService.getEstimateSummary(99L)).thenThrow(new ResourceNotFoundException("Estimate not found!"));
        mockMvc.perform(get("/api/estimates/99/summary")).andExpect(status().isNotFound());
    }
}
