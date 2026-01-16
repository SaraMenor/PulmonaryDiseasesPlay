package controllers;

import com.fasterxml.jackson.databind.JsonNode;
import model.Patient;
import play.libs.Json;
import play.mvc.*;

import services.DroolsService;

import javax.inject.Inject;

public class EvalController extends Controller {

    private final DroolsService droolsService;

    @Inject
    public EvalController(DroolsService droolsService) {
        this.droolsService = droolsService;
    }

    @BodyParser.Of(BodyParser.Json.class)
    public Result evaluate(Http.Request request) {
        JsonNode body = request.body().asJson();
        if (body == null) return badRequest("Expected application/json");

        Patient p = Json.fromJson(body, Patient.class);
        if (p == null) return badRequest("Invalid JSON");

        if (p.getRiskFactor() == null || p.getSymptom() == null || p.getPhysiology() == null) {
            return badRequest("riskFactor, symptom and physiology are required");
        }

        return ok(Json.toJson(droolsService.evaluate(p)));
    }
}
