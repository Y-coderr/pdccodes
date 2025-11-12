package Practical5;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.URL;

// Client that consumes the Web Service
public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Connect to the WSDL URL
            URL url = new URL("http://localhost:8080/calculator?wsdl");
            // Define service details (namespace + service name must match server)
            QName qname = new QName("http://", "CalculatorServiceService");
            // Create service
            Service service = Service.create(url, qname);
            // Get service port (the interface to invoke methods)
            CalculatorService calc = service.getPort(CalculatorService.class);
            // Call the add() method
            int result = calc.add(15, 25);
            System.out.println(" Result from Web Service: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}