package api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserRequest {
    @Builder.Default
    private String name = "defaultName";
    @Builder.Default
    private String email = "default.email@example.com";
    @Builder.Default
    private String password = "12121997";
    @Builder.Default
    private String title = "Mr";
    @Builder.Default
    private int birth_date = 1;
    @Builder.Default
    private int birth_month = 1;
    @Builder.Default
    private int birth_year = 1990;
    @Builder.Default
    private String firstname = "John";
    @Builder.Default
    private String lastname = "Doe";
    @Builder.Default
    private String company = "Default Company";
    @Builder.Default
    private String address1 = "123 Default St";
    @Builder.Default
    private String address2 = "Apt 101";
    @Builder.Default
    private String country = "United States";
    @Builder.Default
    private String zipcode = "00000";
    @Builder.Default
    private String state = "CA";
    @Builder.Default
    private String city = "Los Angeles";
    @Builder.Default
    private String mobile_number = "+10000000000";
}
