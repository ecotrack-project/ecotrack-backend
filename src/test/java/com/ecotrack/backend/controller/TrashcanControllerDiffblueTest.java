package com.ecotrack.backend.controller;

import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashcanService;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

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

@ContextConfiguration(classes = {TrashcanController.class})
@ExtendWith(SpringExtension.class)
@DisabledInAotMode
class TrashcanControllerDiffblueTest {
    @Autowired
    private TrashcanController trashcanController;

    @MockBean
    private TrashcanService trashcanService;

    /**
     * Test {@link TrashcanController#updateTrashcan(Long, UpdateTrashcanTO)}.
     * <p>
     * Method under test:
     * {@link TrashcanController#updateTrashcan(Long, UpdateTrashcanTO)}
     *
     * @Test @DisplayName("Test updateTrashcan(Long, UpdateTrashcanTO)") void
     *       testUpdateTrashcan() throws Exception { // Arrange
     *       when(trashcanService.updateTrashcan(Mockito.<Long>any(),
     *       Mockito.<UpdateTrashcanTO>any())) .thenReturn(new BaseResponseRTO());
     *       MockHttpServletRequestBuilder contentTypeResult =
     *       MockMvcRequestBuilders.put("/trashcan/{trashcanId}", 1L)
     *       .contentType(MediaType.APPLICATION_JSON);
     *
     *       ObjectMapper objectMapper = new ObjectMapper();
     *       MockHttpServletRequestBuilder requestBuilder = contentTypeResult
     *       .content(objectMapper.writeValueAsString(new UpdateTrashcanTO(1, 1)));
     *
     *       // Act and Assert MockMvcBuilders.standaloneSetup(trashcanController)
     *       .build() .perform(requestBuilder)
     *       .andExpect(MockMvcResultMatchers.status().isOk())
     *       .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
     *       .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
     *       }
     */

    /**
     * Test {@link TrashcanController#createTrashcan(CreateTrashcanTO)}.
     * <p>
     * Method under test:
     * {@link TrashcanController#createTrashcan(CreateTrashcanTO)}
     */
    @Test
    @DisplayName("Test createTrashcan(CreateTrashcanTO)")
    void testCreateTrashcan() throws Exception {
        // Arrange
        when(trashcanService.createTrashcan(Mockito.<CreateTrashcanTO>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder contentTypeResult = MockMvcRequestBuilders.post("/trashcan/create")
                .contentType(MediaType.APPLICATION_JSON);

        ObjectMapper objectMapper = new ObjectMapper();
        MockHttpServletRequestBuilder requestBuilder = contentTypeResult
                .content(objectMapper.writeValueAsString(new CreateTrashcanTO(10.0d, 10.0d, 1L)));

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashcanController#updateTrashcanList(List)}.
     * <p>
     * Method under test: {@link TrashcanController#updateTrashcanList(List)}
     */
    @Test
    @DisplayName("Test updateTrashcanList(List)")
    void testUpdateTrashcanList() throws Exception {
        // Arrange
        when(trashcanService.updateTrashcanList(Mockito.<List<UpdateTrashcanTO>>any())).thenReturn(new BaseResponseRTO());

        ArrayList<UpdateTrashcanTO> updateTrashcanTOList = new ArrayList<>();
        updateTrashcanTOList.add(new UpdateTrashcanTO(1L, 1, 1));
        String content = (new ObjectMapper()).writeValueAsString(updateTrashcanTOList);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.put("/trashcan/list")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashcanController#getTrashcanList()}.
     * <p>
     * Method under test: {@link TrashcanController#getTrashcanList()}
     */
    @Test
    @DisplayName("Test getTrashcanList()")
    void testGetTrashcanList() throws Exception {
        // Arrange
        when(trashcanService.getTrashcanList()).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/trashcan/list");

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashcanController#getTrashcanListByTrashType(Long)}.
     * <p>
     * Method under test:
     * {@link TrashcanController#getTrashcanListByTrashType(Long)}
     */
    @Test
    @DisplayName("Test getTrashcanListByTrashType(Long)")
    void testGetTrashcanListByTrashType() throws Exception {
        // Arrange
        when(trashcanService.getTrashcanList()).thenReturn(new BaseResponseRTO());
        when(trashcanService.getTrashcanListByTrashType(Mockito.<Long>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/trashcan/list/{trashTypeId}", "",
                "Uri Variables");

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashcanController#getTrashcanListByTrashType(Long)}.
     * <ul>
     *   <li>When one.</li>
     * </ul>
     * <p>
     * Method under test:
     * {@link TrashcanController#getTrashcanListByTrashType(Long)}
     */
    @Test
    @DisplayName("Test getTrashcanListByTrashType(Long); when one")
    void testGetTrashcanListByTrashType_whenOne() throws Exception {
        // Arrange
        when(trashcanService.getTrashcanListByTrashType(Mockito.<Long>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/trashcan/list/{trashTypeId}", 1L);

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }

    /**
     * Test {@link TrashcanController#deleteTrashcan(Long)}.
     * <p>
     * Method under test: {@link TrashcanController#deleteTrashcan(Long)}
     */
    @Test
    @DisplayName("Test deleteTrashcan(Long)")
    void testDeleteTrashcan() throws Exception {
        // Arrange
        when(trashcanService.deleteTrashcan(Mockito.<Long>any())).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.delete("/trashcan/{trashcanId}", 1L);

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }
}
