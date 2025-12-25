package restassured.tests;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class getRequestEdgeScenarios {

	Response response;
	// String jsonString;



//Scenario2: Query Parameter |  To validate which returns a specific Department
	/*
	 * Bug: Query Parameter is not working even tough right url is formed, it returns list of all objects
	 */

	@Test
	public void getDeptById()

	{
		given().baseUri("https://collectionapi.metmuseum.org/public/collection").log().all()
				.queryParam("departmentIds", 1)
	    .when()
	    	.get("/v1/objects")
	    .then().log().all().statusCode(200);

	}

}
