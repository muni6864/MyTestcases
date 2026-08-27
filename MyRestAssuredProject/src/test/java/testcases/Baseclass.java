package testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import utilities.ConfigReader;

public class Baseclass {

    protected ConfigReader configReader;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        configReader = new ConfigReader();

        RestAssured.baseURI = configReader.getProperty("baseUrl");

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @AfterClass(alwaysRun = true)
    public void teardown() {
        RestAssured.reset();
    }
}