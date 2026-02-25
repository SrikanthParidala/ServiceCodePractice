package hooks;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.cucumber.java.Before;

public class Hooks {
    public static RequestSpecification requestSpec;
    @Before
    public void setup(){
        requestSpec=new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getBaseUrl())
                .addHeader("Content-Type",ConfigReader.getContentType())
                .addHeader("Tenantid", ConfigReader.getTenantID())
                .addHeader("Authorization",ConfigReader.getAuthorization())
                .build();

    }

}
