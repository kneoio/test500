package com.example.resource;

import com.example.entity.Candidate;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/candidates")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("user")
public class CandidateResource {

    @GET
    public List<Candidate> getAllCandidates() {
        return Candidate.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getCandidateById(@PathParam("id") Long id) {
        Candidate candidate = Candidate.findById(id);
        if (candidate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(candidate).build();
    }

    @POST
    @Transactional
    @RolesAllowed("admin")
    public Response createCandidate(Candidate candidate) {
        try {
            candidate.persist();
            return Response.status(Response.Status.CREATED).entity(candidate).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error creating candidate: " + e.getMessage()).build();
        }
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed("admin")
    public Response updateCandidate(@PathParam("id") Long id, Candidate updatedCandidate) {
        Candidate candidate = Candidate.findById(id);
        if (candidate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        candidate.firstName = updatedCandidate.firstName;
        candidate.lastName = updatedCandidate.lastName;
        candidate.email = updatedCandidate.email;
        candidate.phone = updatedCandidate.phone;
        candidate.bio = updatedCandidate.bio;
        candidate.yearsOfExperience = updatedCandidate.yearsOfExperience;
        candidate.skills = updatedCandidate.skills;
        
        return Response.ok(candidate).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed("admin")
    public Response deleteCandidate(@PathParam("id") Long id) {
        Candidate candidate = Candidate.findById(id);
        if (candidate == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        
        candidate.delete();
        return Response.noContent().build();
    }

    @GET
    @Path("/search/skill/{skill}")
    public List<Candidate> getCandidatesBySkill(@PathParam("skill") String skill) {
        return Candidate.findBySkill(skill);
    }

    @GET
    @Path("/search/experience/{years}")
    public List<Candidate> getCandidatesByExperience(@PathParam("years") Integer years) {
        return Candidate.findByExperienceGreaterThan(years);
    }
}
