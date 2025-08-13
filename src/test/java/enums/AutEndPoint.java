package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AutEndPoint {
    CREATE_USER("/api/createAccount"),
    VERIFY_USER("/api/verifyLogin"),
    DATA_ABOUT_USER("/api/getUserDetailByEmail"),
    UPDATE_USER("/api/updateAccount"),
    DELETE_USER("/api/deleteAccount"),
    GET_PRODUCT_LIST("/api/productsList"),
    GET_ALL_BRANDS("/api/brandsList"),
    SEARCH_PRODUCT("/api/searchProduct");

    private final String path;


}
