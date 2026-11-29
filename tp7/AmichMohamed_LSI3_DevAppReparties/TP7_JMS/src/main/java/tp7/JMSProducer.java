package tp7;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {
    public static void main(String[] args) throws JMSException {
        String sender = args.length == 0 ? "Mohamed Amich" : String.join(" ", args);
        ConnectionFactory factory = new ActiveMQConnectionFactory(Config.BROKER_URL);
        try (Connection connection = factory.createConnection()) {
            connection.start();
            try (Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE)) {
                Topic topic = session.createTopic(Config.TOPIC);
                try (MessageProducer producer = session.createProducer(topic)) {
                    producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);
                    TextMessage message = session.createTextMessage("Hello World! From: " + sender);
                    producer.send(message);
                    session.commit();
                    System.out.println("Transaction validee sur " + Config.TOPIC);
                    System.out.println(message.getJMSMessageID());
                    System.out.println(message.getText());
                }
            }
        }
    }
}
