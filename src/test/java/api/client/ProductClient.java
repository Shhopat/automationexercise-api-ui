package api.client;

import api.model.Brand;
import api.model.Product;
import api.model.Response;
import api.specification.AutoSpec;
import enums.AutEndPoint;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import java.util.List;

public class ProductClient {


    public List<Product> getProductList() {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .when().get(AutEndPoint.GET_PRODUCT_LIST.getPath())
                .then().log().all()
                .contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");

        return new JsonPath(body).getList("products", Product.class);

    }

    public Response getResponseInvalidForGetProducts() {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .when().post(AutEndPoint.GET_PRODUCT_LIST.getPath())
                .then().log().all()
                .contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));
    }

    public List<Brand> getAllBrands() {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .when().get(AutEndPoint.GET_ALL_BRANDS.getPath())
                .then().log().all().contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");
        return new JsonPath(body).getList("brands", Brand.class);

    }

    public Response getResponseInvalidForGetBrands() {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .when().put(AutEndPoint.GET_ALL_BRANDS.getPath())
                .then().log().all().contentType(ContentType.HTML)
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));

    }

    public List<Product> findProductByName(String productName) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .formParam("search_product", productName)
                .when()
                .post(AutEndPoint.SEARCH_PRODUCT.getPath())
                .then().log().all()
                .extract().body().htmlPath().getString("body");
        return new JsonPath(body).getList("products", Product.class);
    }
    public Response getInvalidResponseForSearchProduct(String productName) {
        AutoSpec.installSpecification(AutoSpec.requestSpec(), AutoSpec.responseSpecExpectStatus200());
        String body = RestAssured.given()
                .when()
                .post(AutEndPoint.SEARCH_PRODUCT.getPath())
                .then().log().all()
                .extract().body().htmlPath().getString("body");
        JsonPath jsonPath  = new JsonPath(body);
        return new Response(jsonPath.getInt("responseCode"), jsonPath.getString("message"));

    }
}
