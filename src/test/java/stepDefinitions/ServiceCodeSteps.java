package stepDefinitions;

import endPoints.APIResources;
import hooks.Hooks;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import payload.ServiceCodePayloadBuilder;
import pojo.Addservicecode.AddServiceCodeRequest;
import pojo.servicecode.ServiceCodes;
import pojo.servicecode.ServiceCodesResponse;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class ServiceCodeSteps {
    RequestSpecification req;
    Response response;
    private String requestedIdentifier;

    @Given("ServiceCodes API is available")
    public void service_codes_api_is_available() {

        req=given().log().all().spec(Hooks.requestSpec);

    }
    @When("the client requests all service codes")
    public void the_client_requests_all_service_codes() {

        response =req.when().get(APIResources.GET_SERVICE_CODES.getResource());

    }
    @Then("the response status should be {int}")
    public void the_response_status_should_be(Integer expectedStatus) {
       String RespResult= response.then().log().all().extract().response().asString();
       assertEquals(expectedStatus.intValue(),response.getStatusCode());
    }
    @Then("responseSource should be {string}")
    public void response_source_should_be(String expectedValue) {
     String actualValue= response.jsonPath().getString("responseSource");
     assertEquals(expectedValue,actualValue);
    }
    @Then("the response should contain Service codes")
    public void the_response_should_contain_service_codes() {

        ServiceCodesResponse responsePojo=response.as(ServiceCodesResponse.class);
        List<ServiceCodes> servicecodes =
                responsePojo.getPayload().getServiceCodes();


        assertTrue(servicecodes.size() > 0);

        String firstCode = servicecodes.get(0).getSvcCodeMod();
       // System.out.println(firstCode);
       assertNotNull(firstCode);

    }
    @Given("the service code creation API is available")
    public void the_service_code_creation_api_is_available() {
       req =given().log().all().spec(Hooks.requestSpec);
    }
    @When("the user creates a service code with identifier {string}")
    public void the_user_creates_a_service_code_with_identifier(String svcCodeMod) {
        AddServiceCodeRequest payload=ServiceCodePayloadBuilder.createServiceCode(svcCodeMod);
        response = req.body(payload)
                    .when()
                    .post(APIResources.ADD_SERVICE_CODES.getResource());
    }
    @Then("the response should contain success message")
    public void the_response_should_contain_success_message() {
     String actualMessage =response.jsonPath().getString("responseCodes[0].message");
        System.out.println(actualMessage);
        assertEquals("Service Code has been Saved successfully.",actualMessage);
    }


    @Given("the ServiceCodeDetails API is available")
    public void the_service_code_details_api_is_available() {
        req=given().log().all().spec(Hooks.requestSpec);

    }
    @When("the user retrieves service code  with identifier {string}")
    public void the_user_retrieves_service_code_with_identifier(String svcCodeMod) {
        requestedIdentifier = svcCodeMod;
        req=  req.queryParam("sortBy","svcCodeMod")
                .queryParam("orderBy","asc")
                .queryParam("svcCodeMod",svcCodeMod);
    }
    @When("limits the results to {int}")
    public void limits_the_results_to(Integer limit) {
     response=  req.queryParam("limit",limit).queryParam("offset","1")
             .when().get(APIResources.GET_SERVICE_CODES.getResource());
    }
    @Then("the system should return the matching service code details")
    public void the_system_should_return_the_matching_service_code_details() {
    List<String> serviceCodes=response.jsonPath().getList("payload.serviceCodes.svcCodeMod");
        assertFalse(serviceCodes.isEmpty());
        for(String code: serviceCodes){
            assertTrue("Service code does not match filter: " + code,code.toLowerCase().contains(requestedIdentifier.toLowerCase()));
        }

    }
    @Then("the number of returned records should not exceed {int}")
    public void the_number_of_returned_records_should_not_exceed(Integer expectedlimit) {
    List<Object> serviceCodes=response.jsonPath().getList("payload.serviceCodes");
        assertTrue(serviceCodes.size()==expectedlimit);
    }


}
