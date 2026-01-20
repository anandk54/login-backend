package com.login.backend.resource;

import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import com.login.backend.dto.LoginRequestDto;
import com.login.backend.dto.LoginResponseDto;
import com.login.backend.service.interfaces.LoginService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/auth")
public class LoginResource {

    @Inject
    private LoginService loginService;

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(@RequestBody LoginRequestDto request) {
        LoginResponseDto response = loginService.login(request);
        return Response.ok(response).build();
    }
}
