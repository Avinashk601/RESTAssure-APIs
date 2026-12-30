package project;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import org.json.simple.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Rest {
	@BeforeClass
	public void setup() {
		baseURI = "https://jsonplaceholder.typicode.com";
	}

	@Test(priority = 1)
	public void testGet() {

		given().accept(ContentType.JSON).when().get("/posts/1").then().statusCode(200).contentType(ContentType.JSON)
				.body("id", equalTo(1)).body("userId", notNullValue()).log().ifValidationFails();

	}

	@Test(priority = 2)
	public void testpost() {
		JSONObject body = new JSONObject();
		body.put("title", "QA Smoke Post");
		body.put("body", "REST Assured POST check");
		body.put("userId", 1);
		given().contentType(ContentType.JSON).body(body.toJSONString()).when().post("/posts").then().statusCode(201)
				.body("title", equalTo("QA Smoke Post")).body("id", notNullValue());
	}

	@Test(priority = 3)
	public void testput() {
		JSONObject djj = new JSONObject();
		djj.put("id", 1);
		djj.put("title", "foo");
		djj.put("body", "bar");
		djj.put("userId", 1);

		given().contentType(ContentType.JSON).body(djj.toJSONString()).when().put("/posts/1").then().statusCode(200)
				.body("title", equalTo("foo"));
	}

	@Test(priority = 4)
	public void testpatch() {
		JSONObject root = new JSONObject();

		root.put("title", "foo");

		given().contentType(ContentType.JSON).body(root.toJSONString()).when().patch("/posts/1").then().statusCode(200)
				.body("title", equalTo("foo"));

	}

	@Test(priority = 5)
	public void testdelete() {
		given().when().delete("/posts/1").then().statusCode(anyOf(is(200), is(204)));

	}
}
