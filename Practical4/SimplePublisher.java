package Practical4;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class SimplePublisher {
    public static void main(String[] args) {
        try {
            // Connect to ActiveMQ running locally
            ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
            Connection connection = factory.createConnection();
            connection.start();
            // Create session and topic
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic("MyTopic");
            // Create message producer (publisher)
            MessageProducer producer = session.createProducer(topic);
            // Send a simple message
            TextMessage message = session.createTextMessage("Hello from Publisher!");
            producer.send(message);
            System.out.println(" Message sent successfully!");
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}