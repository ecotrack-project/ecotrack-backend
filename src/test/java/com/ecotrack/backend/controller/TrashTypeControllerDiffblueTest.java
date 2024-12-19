package com.ecotrack.backend.controller;

import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashTypeService;
import com.ecotrack.backend.to.CreateTrashTypeTO;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {TrashTypeController.class})
@ExtendWith(SpringExtension.class)
@DisabledInAotMode
class TrashTypeControllerDiffblueTest {
    @Autowired
    private TrashTypeController trashTypeController;

    @MockBean
    private TrashTypeService trashTypeService;

    /**
     * Test {@link TrashTypeController#deleteTrashType(Long)}.
     * <p>
     * Method under test: {@link TrashTypeController#deleteTrashType(Long)}
     */
    @Test
    @DisplayName("Test deleteTrashType(Long)")
    void testDeleteTrashType2() throws Exception {
        // Arrange
        when(trashTypeService.deleteTrashType(Mockito.<Long>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder deleteResult = MockMvcRequestBuilders.delete("/trashtype/42");
        MockHttpServletRequestBuilder requestBuilder = deleteResult.param("trashtypeId", String.valueOf(1L));

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashTypeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashTypeController#createTrashType(CreateTrashTypeTO)}.
     * <p>
     * Method under test:
     * {@link TrashTypeController#createTrashType(CreateTrashTypeTO)}
     */
    @Test
    @DisplayName("Test createTrashType(CreateTrashTypeTO)")
    void testCreateTrashType() throws Exception {
        // Arrange
        MockHttpServletRequestBuilder contentTypeResult = MockMvcRequestBuilders.post("/trashtype")
                .contentType(MediaType.APPLICATION_JSON);

        ObjectMapper objectMapper = new ObjectMapper();
        MockHttpServletRequestBuilder requestBuilder = contentTypeResult
                .content(objectMapper.writeValueAsString(new CreateTrashTypeTO()));

        // Act
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(trashTypeController)
                .build()
                .perform(requestBuilder);

        // Assert
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400));
    }

    /**
     * Test {@link TrashTypeController#getTrashTypeList()}.
     * <p>
     * Method under test: {@link TrashTypeController#getTrashTypeList()}
     */
    @Test
    @DisplayName("Test getTrashTypeList()")
    void testGetTrashTypeList() throws Exception {
        // Arrange
        when(trashTypeService.getTrashTypeList()).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/trashtype/list");

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashTypeController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashTypeController#deleteTrashType(CreateTrashTypeTO)}.
     * <p>
     * Method under test:
     * {@link TrashTypeController#deleteTrashType(CreateTrashTypeTO)}
     */
    @Test
    @DisplayName("Test deleteTrashType(CreateTrashTypeTO)")
    void testDeleteTrashType() throws Exception {
        // Arrange
        MockHttpServletRequestBuilder contentTypeResult = MockMvcRequestBuilders.delete("/trashtypeID/")
                .contentType(MediaType.APPLICATION_JSON);

        ObjectMapper objectMapper = new ObjectMapper();
        MockHttpServletRequestBuilder requestBuilder = contentTypeResult
                .content(objectMapper.writeValueAsString(new CreateTrashTypeTO()));

        // Act
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(trashTypeController)
                .build()
                .perform(requestBuilder);

        // Assert
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(404));
    }
}
