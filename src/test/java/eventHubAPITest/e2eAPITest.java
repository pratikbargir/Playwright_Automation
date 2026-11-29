package eventHubAPITest;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Selectors;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.Test;

import java.util.HashMap;

public class e2eAPITest {

    @Test
    public void testE2EAPI() {

        Playwright playwright = Playwright.create();
        APIRequestContext apiRequest = playwright.request().newContext();

        //Register User API request
        HashMap<Object, Object> registerPayload = new HashMap<>();
        registerPayload.put("email","savitabargir@gmail.com");
        registerPayload.put("password","Savita@1234");

        APIResponse Registerresponce = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/register", RequestOptions.create().setData(registerPayload));
        String registerToken = JsonPath.read(Registerresponce.text(), "$.token");
        System.out.println("Register Token: " + registerToken);

        // Login API request
        HashMap<Object, Object> loginPayload = new HashMap<>();
        loginPayload.put("email","savitabargir@gmail.com");
        loginPayload.put("password","Savita@1234");

        APIResponse loginResponce =apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login", RequestOptions.create().setData(loginPayload));
        String loginToken = JsonPath.read(loginResponce.text(),"$.token");
        System.out.println("Login Token: " + loginToken);

        // Create Event API request
        HashMap<Object, Object> eventPayload = new HashMap<>();
        eventPayload.put("title","API Testing Traning");
        eventPayload.put("description", "Advance QA API Testing Traning with AI");
        eventPayload.put("category", "Conference");
        eventPayload.put("venue", "TCS Pune");
        eventPayload.put("city", "Pune");
        eventPayload.put("eventDate","2027-01-01T14:49:00.000Z");
        eventPayload.put("price","500");
        eventPayload.put("totalSeats","300");

       APIResponse EventCreateResponce = apiRequest.post("https://api.eventhub.rahulshettyacademy.com/api/events",RequestOptions.create().setHeader("Authorization", "Bearer " + loginToken).setData(eventPayload));
       System.out.println(EventCreateResponce.text());
       String EventId = JsonPath.read(EventCreateResponce.text(), "$.data.id").toString();
       System.out.println("Event ID: " + EventId);

       // Get Event API request
        APIResponse getResponce = apiRequest.get("https://api.eventhub.rahulshettyacademy.com/api/events?page=1&limit=12", RequestOptions.create().setHeader("Authorization", "Bearer " + loginToken));
        System.out.println(getResponce.text());

        // Delete Event API request
        APIResponse deleteResponce = apiRequest.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+EventId, RequestOptions.create().setHeader("Authorization", "Bearer " + loginToken));
        System.out.println(deleteResponce.text());

    }
}
