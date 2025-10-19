package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.AddUserRequest;
import pojo.AddUserResponse;
import pojo.LoginResponse;
import utils.ApiUtils;
import utils.JsonDataReader;

import java.io.IOException;
import java.util.List;

import static io.restassured.RestAssured.given;

public class AddUserSteps {

    RequestSpecification requestSpec;
    private Response response;
    AddUserRequest addUserRequest;

    @Given("the base API is ready")
    public void the_base_api_is_ready() {

        requestSpec = ApiUtils.RequestSpecification();
    }

    @Given("I have valid user details with Id , username, email , and password")
    public void i_have_valid_user_details_with_id_username_email_and_password() throws IOException {

        addUserRequest = new AddUserRequest();
        List<List<String>> rawAddress = JsonDataReader.getJsonData("LoginData.json");

        String Id = rawAddress.get(0).get(1);
        String username = rawAddress.get(1).get(1);

        addUserRequest.setId(Id);
        addUserRequest.setUsername(username);
    }

    @When("I send a POST request to create a new user")
    public void i_send_a_post_request_to_create_a_new_user() {
        response = given()
                .spec(requestSpec)
                .body(addUserRequest)
                .when()
                .post("/users");
    }

    @Then("the API should return status code")
    public void the_api_should_return_status_code() {

        AddUserResponse addUserResponse = response.as(AddUserResponse.class);

        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        String Id = addUserResponse.getId();
        System.out.println("Id :" + Id);

    }

}
