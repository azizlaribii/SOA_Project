package resources;

import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/ue")
public class UeResources {

    public static UniteEnseignementBusiness Ueb = new UniteEnseignementBusiness();

    @POST
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response ajouterUE(UniteEnseignement ue) {
        if (Ueb.addUniteEnseignement(ue)) {
            return Response.status(Response.Status.CREATED).entity(Ueb.getListeUE()).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
//    @GET @Produces(MediaType.APPLICATION_JSON)
//    public List<UniteEnseignement> getAllList()
//    { return Ueb.getListeUE();
//    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUE(
            @QueryParam("semester") String semester,
            @QueryParam("code") String codeParam) {

        List<UniteEnseignement> liste;

        try {
            if (codeParam != null && !codeParam.trim().isEmpty()) {
                // Filter by code
                int code = Integer.parseInt(codeParam.trim());
                UniteEnseignement ue = Ueb.getUEByCode(code);
                if (ue != null) {
                    return Response.status(Response.Status.OK).entity(ue).build();
                } else {
                    return Response.status(Response.Status.NOT_FOUND).entity("UE not found").build();
                }
            } else if (semester != null && !semester.trim().isEmpty()) {
                // Filter by semester
                int sem = Integer.parseInt(semester.trim());
                liste = Ueb.getUEBySemestre(sem);
            } else {
                // Return all
                liste = Ueb.getListeUE();
            }
        } catch (NumberFormatException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Invalid number format").build();
        }

        if (liste.isEmpty()) {
            return Response.status(Response.Status.NO_CONTENT).build();
        }

        return Response.status(Response.Status.OK).entity(liste).build();
    }

    @DELETE
    @Path("{code}")
    public Response supprimerUE(@PathParam(value = "code") int code) {
        if (Ueb.deleteUniteEnseignement(code))
            return Response.status(Response.Status.OK).build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("{code}")
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modifierUE(@PathParam("code") int code, UniteEnseignement ue) {
        boolean updated = Ueb.updateUniteEnseignement(code, ue);
        if (updated) {
            return Response.status(Response.Status.OK)
                    .entity(Ueb.getListeUE()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("UE not found for update").build();
        }
    }


}