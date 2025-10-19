package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class ApiUtils {

    public static RequestSpecification requestSpec;

    public static RequestSpecification RequestSpecification() {
        if (requestSpec == null) {

            requestSpec = new RequestSpecBuilder()

                    .setBaseUri("https://fakestoreapi.com")
                    .addHeader("Content-Type", "application/json")
                    .addHeader("Accept", "application/json")
                    .build();
        }
        return requestSpec;
        }

}
