package com.springboot.sqlserver;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.junit.jupiter.api.Test;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;


@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
@TestMethodOrder(OrderAnnotation.class)
class SpringBootSqlserverApplicationTests {
	private final RestTemplate restTemplate = new RestTemplate();

	/*@Test
	public void testMultipleRequests() {
		// Define the URL for the API
		String url = "http://localhost:8080/api/v2/criffInfo"; // Change to the actual endpoint
		String requestJson = "{\n"
				+ "  \"sno\": 0,\n"
				+ "  \"cibilid\": \"e4021c43\",\n"
				+ "  \"firstName\": \"Shiva\",\n"
				+ "  \"lastName\": null,\n"
				+ "  \"ph\": \"9553991190\",\n"
				+ "  \"gender\": \"Male\",\n"
				+ "  \"kyctypeId\": \"Pan Card\",\n"
				+ "  \"kycdocno\": \"EILPB9200C\",\n"
				+ "  \"kyctypeId2\": \"UID\",\n"
				+ "  \"kycdocno2\": \"667142512989\",\n"
				+ "  \"address1\": \"4-48,amrabad\",\n"
				+ "  \"address2\": \"Mahabub nagar\",\n"
				+ "  \"city\": \"Hyderabad\",\n"
				+ "  \"state\": \"Telangana\",\n"
				+ "  \"pincode\": \"509201\",\n"
				+ "  \"requiredamount\": 1300000,\n"
				+ "  \"criffUrl\": \"http://3.6.24.30:8088/PDF/e4021c43_criff.html\",\n"
				+ "  \"criffXmlUrl\": \"http://3.6.24.30:8088/PDF/e4021c43_criff.xml\",\n"
				+ "  \"customerType\": \"Applicant\",\n"
				+ "  \"appname\": \"CV\"\n"
				+ "}";
		
		 	HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        // Create the HttpEntity object with the request body and headers
	        HttpEntity<String> request = new HttpEntity<>(requestJson, headers);

	        // Perform the POST request
	        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);
	        
	        
		// Simulate hitting the API 100 times
		//List<ResponseEntity<String>> responses = IntStream.range(0, 100).parallel() // Run the requests in parallel
				//.mapToObj(i -> restTemplate.getForEntity(url, String.class)).collect(Collectors.toList());

		// Assert all responses have status code 200 (OK)
		//responses.forEach(response -> assertEquals(200, response.getStatusCodeValue()));
	        System.out.println(response);
	}*/

}
