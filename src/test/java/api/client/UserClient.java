package api.client;

import api.model.UserDetails;
import api.model.UserRequest;
import api.model.Response;
import api.specification.AutoSpec;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import enums.AutEndPoint;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import java.util.Map;

public class UserClient {
    private static final ObjectMapper objectMapper = new ObjectMapper();


    public Response createUser(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        Map<String, Object> params = objectMapper.convertValue(userRequest, new TypeReference<>() {
        });

        String body = RestAssured.given()
                .formParams(params)
                .when()
                .post(AutEndPoint.CREATE_USER.getPath())
                .then().contentType(ContentType.HTML).log().all()
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));

    }

    public Response invalidCreateUserExpectStatus404(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .formParams("email", userRequest.getEmail())
                .formParams("password", " ")
                .when()
                .post(AutEndPoint.VERIFY_USER.getPath())
                .then().log().all()
                .extract()
                .body().htmlPath().getString("body");

        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public Response checkRegisteredUser(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .formParam("email", userRequest.getEmail())
                .formParam("password", userRequest.getPassword())
                .when()
                .post(AutEndPoint.VERIFY_USER.getPath())
                .then().log().all()
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public UserDetails getDetailsUserByEmail(String userEmail) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .formParam("email", userEmail)
                .when()
                .get(AutEndPoint.DATA_ABOUT_USER.getPath())
                .then().log().all()
                .contentType(ContentType.HTML)
                .extract()
                .body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return jsonPath.getObject("user", UserDetails.class);

    }

    public Response updateUser(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        Map<String, Object> params = objectMapper.convertValue(userRequest, new TypeReference<>() {
        });
        String body = RestAssured.given()
                .formParams(params)
                .when()
                .put(AutEndPoint.UPDATE_USER.getPath())
                .then().log().all()
                .contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");

        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public Response deleteUserByEmailAndPassword(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .formParam("email", userRequest.getEmail())
                .formParam("password", userRequest.getPassword())
                .when()
                .delete(AutEndPoint.DELETE_USER.getPath())
                .then().log().all().contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public Response invalidDeleteUser(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());

        String body = RestAssured.given().when()
                .delete(AutEndPoint.VERIFY_USER.getPath())
                .then().contentType(ContentType.HTML)
                .log().all()
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public Response notSupportedRequest(UserRequest userRequest) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());

        String body = RestAssured.given().when()
                .post(AutEndPoint.VERIFY_USER.getPath())
                .then().contentType(ContentType.HTML).log().all()
                .extract().body().htmlPath().getString("body");

        JsonPath jsonPath = new JsonPath(body);

        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));


    }


}
