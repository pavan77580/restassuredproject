package api.test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import api.endpoints.UserEndPoints;
import api.utilites.ExtentReportManager;
import io.restassured.response.Response;

public class UsersTest {
	
	 ExtentReports extent = ExtentReportManager.getReportInstance();
	    ExtentTest test;
	
	@Test(priority=1)
	public void getall() {
		 test = extent.createTest("get all Products");
		Response response=UserEndPoints.getproducts();
		response.then()
		.log()
		.all();
		
		System.out.println("pavan is a devotte of hanuman");
		test.info("Request sent to get all products");
        test.info("Response Body: " + response.asString());
		Assert.assertEquals(response.getStatusCode(),200);
		
	}
	@Test(priority=2)
	public void getSingleProduct() {
		test = extent.createTest("get single Product");
		
		Response response=UserEndPoints.singleproduct();
		response.then()
		.log().all();
		test.info("Request sent to get single product");
        test.info("Response Body: " + response.asString());
		Assert.assertEquals(response.getStatusCode(),200);
		
	}
@Test(priority=3)
public void getallcategories() {
	
	test = extent.createTest("get all categories");
	Response response=UserEndPoints.allcategories();
	response.then()
	.log().all();
	test.info("Request sent to get all categories");
    test.info("Response Body: " + response.asString());
	Assert.assertEquals(response.getStatusCode(),200);
	
	
}
@Test(priority=4)
public void GetElectronics() {
	test = extent.createTest("get electronics");
	Response response = UserEndPoints.getelectronics();
	response.then().log().all();
	test.info("Request sent to get electronics");
    test.info("Response Body: " + response.asString());
	Assert.assertEquals(response.getStatusCode(),200);
	}

@Test(priority=5)
public void postproducts() {
	test = extent.createTest("post products");
	
	Response response=UserEndPoints.postProducts();
	response.then().log().all();
	test.info("Request sent to post product");
    test.info("Response Body: " + response.asString());
	Assert.assertEquals(response.getStatusCode(),201);
}
@Test(priority=6)

public void UpdateProduct() {
	test = extent.createTest("update product");
	
	Response response=UserEndPoints.updateproduct();
	response.then().log().all();
	test.info("Request sent to update product");
    test.info("Response Body: " + response.asString());
	Assert.assertEquals(response.getStatusCode(),200);
}

@AfterClass
public void teardown() {
	System.out.println("its running");
	extent.flush();
}



}
