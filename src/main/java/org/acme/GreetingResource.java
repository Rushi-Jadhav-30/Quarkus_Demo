package org.acme;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Simple in-memory CRUD example for mobile names.
 *
 * <p>The list is static and thread-safe because JAX-RS resources are
 * created per request by default; an instance field would lose all
 * data between calls. In a real application this would be a database.</p>
 */
@Path("/mobile")
@Produces(MediaType.APPLICATION_JSON)
public class GreetingResource {

    private static final List<String> MOBILES = new CopyOnWriteArrayList<>();

    @GET
    public List<String> getMobileList() {
        return List.copyOf(MOBILES);
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    public Response addNewMobile(String mobileName) {
        if (mobileName == null || mobileName.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Mobile name must not be blank")
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
        MOBILES.add(mobileName.trim());
        return Response.status(Response.Status.CREATED).entity(List.copyOf(MOBILES)).build();
    }

    @PUT
    @Path("/{oldMobileName}")
    public Response updateMobile(@PathParam("oldMobileName") String oldMobileName,
                                 @QueryParam("newMobileName") String newMobileName) {
        int index = MOBILES.indexOf(oldMobileName);
        if (index < 0 || newMobileName == null || newMobileName.isBlank()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        MOBILES.set(index, newMobileName.trim());
        return Response.ok(List.copyOf(MOBILES)).build();
    }

    @DELETE
    @Path("/{mobileToDelete}")
    public Response deleteMobile(@PathParam("mobileToDelete") String mobileName) {
        boolean isRemoved = MOBILES.remove(mobileName);
        if (!isRemoved) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(List.copyOf(MOBILES)).build();
    }
}
