package Practical5;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.xml.ws.Endpoint;

// This class defines the Web Service
@WebService
public class CalculatorService {
    // A simple operation (Addition)
    @WebMethod
    public int add(int a, int b) {
        return a + b;
    }

    // Main method to publish the service
    public static void main(String[] args) {
        String url = "http://localhost:8080/calculator";
        Endpoint.publish(url, new CalculatorService());
        System.out.println(" Web Service is running at: " + url + "?wsdl");
    }
}