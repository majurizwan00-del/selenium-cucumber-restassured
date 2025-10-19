package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.junit.CucumberOptions;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojo.LoginRequest;
import pojo.LoginResponse;
import utils.ApiUtils;
import utils.JsonDataReader;

import java.io.IOException;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertNotNull;
import static utils.ApiUtils.requestSpec;

public class LoginSteps {

    LoginRequest loginRequest;
    LoginResponse loginResponse;

    private RequestSpecification requestSpec;
    private Response response;

    @Given("the login API is ready")
    public void the_login_api_is_ready() {
        requestSpec = ApiUtils.RequestSpecification();
    }

    @When("send a POST request with valid username and password")
    public void send_a_post_request_with_valid_username_and_password() throws IOException {

        loginRequest = new LoginRequest();

        List<List<String>> rawAddress = JsonDataReader.getJsonData("LoginData.json");
        String username = rawAddress.get(0).get(1);
        String password = rawAddress.get(1).get(1);

        loginRequest.setUsername(username);
        loginRequest.setPassword(password);

        response = given()
                .spec(requestSpec)
                .body(loginRequest)
                .when()
                .post("/auth/login");
    }

    @Then("user should receive a valid token in response")
    public void user_should_receive_a_valid_token_in_response() {

        LoginResponse loginResponse = response.as(LoginResponse.class);
        String token = loginResponse.getToken();
        System.out.println(" Token received: " + token);

    }
}
