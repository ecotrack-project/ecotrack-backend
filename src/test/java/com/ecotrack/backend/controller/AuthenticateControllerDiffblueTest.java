package com.ecotrack.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ecotrack.backend.rto.BaseResponseRTO;
import com.ecotrack.backend.security.models.AuthenticationRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;

class AuthenticateControllerDiffblueTest {
    /**
     * Test
     * {@link AuthenticateController#createAuthenticationToken(AuthenticationRequest)}.
     * <ul>
     *   <li>Then Body return {@link BaseResponseRTO}.</li>
     * </ul>
     * <p>
     * Method under test:
     * {@link AuthenticateController#createAuthenticationToken(AuthenticationRequest)}
     */
    @Test
    @DisplayName("Test createAuthenticationToken(AuthenticationRequest); then Body return BaseResponseRTO")
    void testCreateAuthenticationToken_thenBodyReturnBaseResponseRTO() {
        //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
        //   Run dcover create --keep-partial-tests to gain insights into why
        //   a non-Spring test was created.

        // Arrange
        AuthenticateController authenticateController = new AuthenticateController();
        AuthenticationRequest authRequest = mock(AuthenticationRequest.class);
        when(authRequest.getEmail()).thenThrow(new BadCredentialsException("Msg"));

        // Act
        ResponseEntity<Object> actualCreateAuthenticationTokenResult = authenticateController
                .createAuthenticationToken(authRequest);

        // Assert
        verify(authRequest).getEmail();
        Object body = actualCreateAuthenticationTokenResult.getBody();
        assertTrue(body instanceof BaseResponseRTO);
        HttpStatusCode statusCode = actualCreateAuthenticationTokenResult.getStatusCode();
        assertTrue(statusCode instanceof HttpStatus);
        assertEquals("Error Credentials", ((BaseResponseRTO) body).getErrorRTO().getError());
        assertNull(((BaseResponseRTO) body).getResponse());
        assertEquals(401, actualCreateAuthenticationTokenResult.getStatusCode().value());
        assertEquals(HttpStatus.UNAUTHORIZED, statusCode);
        assertTrue(actualCreateAuthenticationTokenResult.hasBody());
        assertTrue(actualCreateAuthenticationTokenResult.getHeaders().isEmpty());
    }
}
