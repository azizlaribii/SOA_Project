package resources;

import entities.Module;
import filtres.Secured;
import metiers.ModuleBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/modules")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModuleResources {

    private static ModuleBusiness moduleBusiness = new ModuleBusiness();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllModules() {
        List<Module> modules = moduleBusiness.getModules();
        if (modules.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Aucun module trouvé").build();
        }
        return Response.ok(modules).build();
    }

    @GET
    @Path("/{matricule}")
    public Response getModuleByMatricule(@PathParam("matricule") String matricule) {
        Module module = moduleBusiness.getModuleByMatricule(matricule);
        if (module == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Module non trouvé").build();
        }
        return Response.ok(module).build();
    }
    @Secured
    @POST
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addModule(Module module) {
        boolean added = moduleBusiness.addModule(module);
        if (added) {
            return Response.status(Response.Status.CREATED).entity(module).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Erreur lors de l’ajout du module").build();
        }
    }

    @DELETE
    @Path("/{matricule}")
    public Response deleteModule(@PathParam("matricule") String matricule) {
        boolean deleted = moduleBusiness.deleteModule(matricule);
        if (deleted) {
            return Response.ok("Module supprimé avec succès").build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Module non trouvé").build();
        }
    }
    @PUT
    @Path("{matricule}")
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modifierModule(@PathParam("matricule") String matricule, Module module) {
        boolean updated = moduleBusiness.updateModule(matricule, module);
        if (updated) {
            return Response.status(Response.Status.OK)
                    .entity(moduleBusiness.getModules()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Module not found for update").build();
        }
    }
}
