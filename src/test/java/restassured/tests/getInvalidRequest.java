package restassured.tests;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class getInvalidRequest {

//Scenario1: To validate when an Invalid object id is provided in the request 
//Bug: Invalid http code

	@Test
	public void inValidObjectId() {
		RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection";

		String invalidObjectRes =

				given()
				.when()
					.get("/v1/objects/437134")
				.then()
					.assertThat().statusCode(404).extract().response().asString();
		System.out.println("Message is" + invalidObjectRes);
	}

//Scenario2: To validate when an Invalid object id i.e. Special characters is provided in the request
	@Test
	public void inValidObjectId_SpecialChars() {
		RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection";

		given()
		
		.when()
			.get("/v1/objects/@#$")
		.then()
		.log().all()
		.statusCode(400);
	}

//Scenario3: To validate when an negative object id is provided in the request 	
	@Test
	public void negativeObjectId() {
		RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection";



				given()
				.when()
					.get("/v1/objects/-437134")
				.then()
					.assertThat().statusCode(404).extract().response().asString();

	}
	

//Scenario4: To validate when an zero object id is provided in the request 	
		@Test
		public void zeroObjectId() {
			RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection";

		

					given()
					.when()
						.get("/v1/objects/0")
					.then()
						.assertThat().statusCode(404).extract().response().asString();

		}	
	
//Scenario5: To validate when an empty object id is provided in the request 	
				@Test
				public void emptyObjectId() {
					RestAssured.baseURI = "https://collectionapi.metmuseum.org/public/collection";

				

							given()
							.when()
								.get("/v1/objects/")
							.then()
								.assertThat().statusCode(404).extract().response().asString();

				}	

}
