package Practical4;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class SimpleSubscriber {
    public static void main(String[] args) {
        try {
            // Connect to ActiveMQ running locally
            ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
            Connection connection = factory.createConnection();
            connection.start();
            // Create session and topic
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic("MyTopic");
            // Create message consumer (subscriber)
            MessageConsumer consumer = session.createConsumer(topic);
            // Receive a message
            System.out.println(" Waiting for message...");
            Message msg = consumer.receive();
            if (msg instanceof TextMessage) {
                TextMessage text = (TextMessage) msg;
                System.out.println(" Received: " + text.getText());
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}