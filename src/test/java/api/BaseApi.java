package api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;
import utils.DriverFactory;

public class BaseApi {

    @BeforeClass
    public void setupApi()
    {
        RestAssured.baseURI = ConfigReader.getProperties().getProperty("apiUrl");
    }

}
