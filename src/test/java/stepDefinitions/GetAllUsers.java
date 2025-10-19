package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.GetAllUsersResponse;
import utils.ApiUtils;

import java.util.List;

import static io.restassured.RestAssured.given;

public class GetAllUsers {

    RequestSpecification requestSpec;
    private Response response;
    private GetAllUsersResponse[] users;  // This is a array that ways we need to add this []


    @Given("the get base API is ready")
    public void the_get_base_api_is_ready() {

        requestSpec = ApiUtils.RequestSpecification();
    }

    @When("I send a GET request to fetch all users")
    public void i_send_a_get_request_to_fetch_all_users() {

        ApiUtils.RequestSpecification();

        response = given()
                .spec(requestSpec)
                .when()
                .get("/users");
    }

    @Then("the Get API should return status code")
    public void the_Get_api_should_return_status_code() {

        users = response.as(GetAllUsersResponse[].class);

        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        for (int i=0;i<users.length;i++) {

            GetAllUsersResponse user = users[i];

            System.out.println("Users :" + (i+1));
            System.out.println("UserId : " +user.getId());
            System.out.println("UserName : "+user.getName());
            System.out.println("City :" +user.getAddress().getCity());
            System.out.println("Location :" + user.getAddress().getGeolocation().getLat());
            System.out.println("FirstName :"+user.getName().getFirstname());
        }
    }
}

