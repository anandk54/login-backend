package com.login.backend.resource;

import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import com.login.backend.dto.RegisterRequestDto;
import com.login.backend.service.interfaces.RegisterService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/auth")
public class RegisterResource {

    @Inject
    private RegisterService registerService;

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response register(@RequestBody RegisterRequestDto request) {
        // Validate the request
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Username is required\"}")
                    .build();
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Email is required\"}")
                    .build();
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Password is required\"}")
                    .build();
        }

        registerService.registerUser(request);

        return Response.status(Response.Status.CREATED)
                .entity("{\"message\": \"User registered successfully\", \"username\": \"" + request.getUsername() + "\"}")
                .build();
    }
}
