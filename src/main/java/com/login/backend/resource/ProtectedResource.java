package com.login.backend.resource;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.HashMap;
import java.util.Map;

@Path("/api/protected")
public class ProtectedResource {

    @Inject
    private JsonWebToken jwt;

    @GET
    @Path("/profile")
    @RolesAllowed({"user", "admin"})
    @Produces(MediaType.APPLICATION_JSON)
    public Response getProfile() {
        Map<String, Object> profile = new HashMap<>();
        profile.put("username", jwt.getName());
        profile.put("subject", jwt.getSubject());
        profile.put("groups", jwt.getGroups());
        profile.put("issuer", jwt.getIssuer());
        profile.put("expirationTime", jwt.getExpirationTime());
        
        return Response.ok(profile).build();
    }

    @GET
    @Path("/admin")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response adminOnly() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Welcome Admin: " + jwt.getName());
        return Response.ok(response).build();
    }
}
