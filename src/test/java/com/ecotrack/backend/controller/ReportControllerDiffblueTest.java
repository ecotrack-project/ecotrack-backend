package com.ecotrack.backend.controller;

import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.ReportService;
import com.ecotrack.backend.to.CreateReportTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {ReportController.class})
@ExtendWith(SpringExtension.class)
@DisabledInAotMode
class ReportControllerDiffblueTest {
    @Autowired
    private ReportController reportController;

    @MockBean
    private ReportService reportService;

    /**
     * Test {@link ReportController#createReport(CreateReportTO)}.
     * <p>
     * Method under test: {@link ReportController#createReport(CreateReportTO)}
     */
    @Test
    @DisplayName("Test createReport(CreateReportTO)")
    void testCreateReport() throws Exception {
        // Arrange
        when(reportService.createReport(Mockito.<CreateReportTO>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder contentTypeResult = MockMvcRequestBuilders.post("/report/create")
                .contentType(MediaType.APPLICATION_JSON);

        ObjectMapper objectMapper = new ObjectMapper();
        MockHttpServletRequestBuilder requestBuilder = contentTypeResult.content(objectMapper.writeValueAsString(
                new CreateReportTO("jane.doeexample.org", 1L, "The characteristics of someone or something")));

        // Act and Assert
        MockMvcBuilders.standaloneSetup(reportController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link ReportController#getReportList()}.
     * <p>
     * Method under test: {@link ReportController#getReportList()}
     */
    @Test
    @DisplayName("Test getReportList()")
    void testGetReportList() throws Exception {
        // Arrange
        when(reportService.getReportList()).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/report/list");

        // Act and Assert
        MockMvcBuilders.standaloneSetup(reportController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }
}
