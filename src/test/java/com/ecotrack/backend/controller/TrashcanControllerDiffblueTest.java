package com.ecotrack.backend.controller;

import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.TrashcanService;
import com.ecotrack.backend.to.CreateTrashcanTO;
import com.ecotrack.backend.to.UpdateTrashcanTO;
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

@ContextConfiguration(classes = {TrashcanController.class})
@ExtendWith(SpringExtension.class)
@DisabledInAotMode
class TrashcanControllerDiffblueTest {
    @Autowired
    private TrashcanController trashcanController;

    @MockBean
    private TrashcanService trashcanService;

    /**
     * Test {@link TrashcanController#createTrashcan(CreateTrashcanTO)}.
     * <p>
     * Method under test:
     * {@link TrashcanController#createTrashcan(CreateTrashcanTO)}
     */
    @Test
    @DisplayName("Test createTrashcan(CreateTrashcanTO)")
    @Disabled("TODO: Complete this test")
    void testCreateTrashcan() {
        // TODO: Diffblue Cover was only able to create a partial test for this method:
        //   Reason: No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   jakarta.servlet.ServletException: Request processing failed: jakarta.validation.UnexpectedTypeException: HV000030: No validator could be found for constraint 'jakarta.validation.constraints.NotEmpty' validating type 'java.lang.Long'. Check configuration for 'trashTypeId'
        //       at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:590)
        //       at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:658)
        //   jakarta.validation.UnexpectedTypeException: HV000030: No validator could be found for constraint 'jakarta.validation.constraints.NotEmpty' validating type 'java.lang.Long'. Check configuration for 'trashTypeId'
        //       at org.hibernate.validator.internal.engine.constraintvalidation.ConstraintTree.getExceptionForNullValidator(ConstraintTree.java:116)
        //       at org.hibernate.validator.internal.engine.constraintvalidation.ConstraintTree.getInitializedConstraintValidator(ConstraintTree.java:162)
        //       at org.hibernate.validator.internal.engine.constraintvalidation.SimpleConstraintTree.validateConstraints(SimpleConstraintTree.java:58)
        //       at org.hibernate.validator.internal.engine.constraintvalidation.ConstraintTree.validateConstraints(ConstraintTree.java:75)
        //       at org.hibernate.validator.internal.metadata.core.MetaConstraint.doValidateConstraint(MetaConstraint.java:130)
        //       at org.hibernate.validator.internal.metadata.core.MetaConstraint.validateConstraint(MetaConstraint.java:123)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validateMetaConstraint(ValidatorImpl.java:555)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validateConstraintsForSingleDefaultGroupElement(ValidatorImpl.java:518)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validateConstraintsForDefaultGroup(ValidatorImpl.java:488)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validateConstraintsForCurrentGroup(ValidatorImpl.java:450)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validateInContext(ValidatorImpl.java:400)
        //       at org.hibernate.validator.internal.engine.ValidatorImpl.validate(ValidatorImpl.java:172)
        //       at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:590)
        //       at jakarta.servlet.http.HttpServlet.service(HttpServlet.java:658)
        //   See https://diff.blue/R013 to resolve this issue.

        // Arrange
        TrashcanController trashcanController = new TrashcanController();

        // Act
        trashcanController.createTrashcan(new CreateTrashcanTO(10.0d, 10.0d, 1L));
    }

    /**
     * Test {@link TrashcanController#updateTrashcan(Long, UpdateTrashcanTO)}.
     * <p>
     * Method under test:
     * {@link TrashcanController#updateTrashcan(Long, UpdateTrashcanTO)}
     *
    @Test
    @DisplayName("Test updateTrashcan(Long, UpdateTrashcanTO)")
    void testUpdateTrashcan() throws Exception {
        // Arrange
        when(trashcanService.updateTrashcan(Mockito.<Long>any(), Mockito.<UpdateTrashcanTO>any()))
                .thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder contentTypeResult = MockMvcRequestBuilders.put("/trashcan/{trashcanId}", 1L)
                .contentType(MediaType.APPLICATION_JSON);

        ObjectMapper objectMapper = new ObjectMapper();
        MockHttpServletRequestBuilder requestBuilder = contentTypeResult
                .content(objectMapper.writeValueAsString(new UpdateTrashcanTO(1, 1)));

        // Act and Assert
        MockMvcBuilders.standaloneSetup(trashcanController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }*/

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
