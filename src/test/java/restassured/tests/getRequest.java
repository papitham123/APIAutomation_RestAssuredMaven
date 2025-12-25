package restassured.tests;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;


public class getRequest {

	Response response;
	// String jsonString;

//Scenario 1: To validate if all objects list are returned

	/*
	 * Bug 1: 
	 * Entire Json response is not returned on the console.
	 * Manual Request in Postman works at times/not
	 */

	@Test
	public void getObjects() {
		RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection/v1/objects";

			 given().log().all()
			.when()
				.get()
			.then().log().body().assertThat().statusCode(200).body("total", equalTo(499087));
	}

//Scenario2: To validate if all the records are returned for an object using ObjectId 

	@Test
	public void getObjectsId() {
		RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection/v1/objects/437133";

			given()
			.when()
				.get()
			.then()
				.assertThat()
				.statusCode(200)
				.assertThat().body("objectID", equalTo(437133));
				}

	
//Scenario3: To validate which returns a list of all Departments 

		@Test
		public void getAllDepartments() {
			RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection/v1/departments";

			given().log().all();
			when().get().then().log().body().assertThat().statusCode(200);
		}	
	
}
