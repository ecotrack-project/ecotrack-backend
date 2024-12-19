package com.ecotrack.backend.controller;

import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.service.AdminService;
import com.ecotrack.backend.to.CreateAdminTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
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

@ContextConfiguration(classes = {AdminController.class})
@ExtendWith(SpringExtension.class)
@DisabledInAotMode
class AdminControllerDiffblueTest {
    @Autowired
    private AdminController adminController;

    @MockBean
    private AdminService adminService;

    /**
     * Test {@link AdminController#createAdmin(CreateAdminTO)}.
     * <p>
     * Method under test: {@link AdminController#createAdmin(CreateAdminTO)}
     */
    @Test
    @DisplayName("Test createAdmin(CreateAdminTO)")
    void testCreateAdmin() throws Exception {
        // Arrange
        CreateAdminTO createAdminTO = new CreateAdminTO();
        createAdminTO.setEmail("jane.doe@example.org");
        createAdminTO.setName("Name");
        createAdminTO.setPassword("iloveyou");
        createAdminTO.setSurname("Doe");
        createAdminTO.setZone(1);
        String content = (new ObjectMapper()).writeValueAsString(createAdminTO);
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/admin/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(content);

        // Act
        ResultActions actualPerformResult = MockMvcBuilders.standaloneSetup(adminController)
                .build()
                .perform(requestBuilder);

        // Assert
        actualPerformResult.andExpect(MockMvcResultMatchers.status().is(400));
    }

    /**
     * Test {@link AdminController#getAdminList()}.
     * <p>
     * Method under test: {@link AdminController#getAdminList()}
     */
    @Test
    @DisplayName("Test getAdminList()")
    void testGetAdminList() throws Exception {
        // Arrange
        when(adminService.getAdminRTOList()).thenReturn(new BaseResponseRTO());
        MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/admin/list");

        // Act and Assert
        MockMvcBuilders.standaloneSetup(adminController)
                .build()
                .perform(requestBuilder)
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
                .andExpect(MockMvcResultMatchers.content().string("{\"response\":null,\"errorRTO\":null}"));
    }
}
