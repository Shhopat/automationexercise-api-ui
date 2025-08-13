package api.test;

import api.client.ProductClient;
import api.model.Response;
import extension.ObserverExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(ObserverExtension.class)
public class ProductTest {
    private static final ProductClient productClient = new ProductClient();

    @Test
    public void shouldGetProductList() {
        Assertions.assertNotNull(productClient.getProductList().get(0));
    }

    @Test
    public void shouldGetInvalidResponseForGetProducts() {
        Response response = productClient.getResponseInvalidForGetProducts();
        Assertions.assertEquals(405, response.getResponseCode());
        Assertions.assertEquals("This request method is not supported.", response.getMessage());
    }

    @Test
    public void shouldGetAllBrands() {
        Assertions.assertNotNull(productClient.getAllBrands().get(0));
    }

    @Test
    public void shouldGetInvalidResponseForGetBrands() {
        Response response = productClient.getResponseInvalidForGetBrands();
        Assertions.assertEquals(405, response.getResponseCode());
        Assertions.assertEquals("This request method is not supported.", response.getMessage());
    }

    @Test
    public void shouldSearchProductByNameThanGetProductList() {
        Assertions.assertNotNull(productClient.findProductByName("top").get(0));
    }

    @Test
    public void shouldGetInvalidResponseForSearchProduct(){
        Response response =  productClient.getInvalidResponseForSearchProduct("top");
        Assertions.assertEquals(400, response.getResponseCode());
        Assertions.assertEquals("Bad request, search_product parameter is missing in POST request.", response.getMessage());

    }
}
