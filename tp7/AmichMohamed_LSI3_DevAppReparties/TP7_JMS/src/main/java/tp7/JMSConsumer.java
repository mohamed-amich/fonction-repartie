package tp7;

import java.util.concurrent.CountDownLatch;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ActiveMQConnectionFactory(Config.BROKER_URL);
        CountDownLatch disconnected = new CountDownLatch(1);
        try (Connection connection = factory.createConnection();
             Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
             MessageConsumer consumer = session.createConsumer(session.createTopic(Config.TOPIC))) {
            connection.setExceptionListener(error -> {
                System.err.println("Connexion interrompue : " + error.getMessage());
                disconnected.countDown();
            });
            consumer.setMessageListener(JMSConsumer::onMessage);
            connection.start();
            System.out.println("Abonne a " + Config.TOPIC + " sur " + Config.BROKER_URL);
            disconnected.await();
        }
    }

    private static void onMessage(Message message) {
        try {
            if (message instanceof TextMessage) {
                System.out.println("Message recu sur " + Config.TOPIC);
                System.out.println(message.getJMSMessageID());
                System.out.println(((TextMessage) message).getText());
            }
        } catch (JMSException error) {
            throw new IllegalStateException("Lecture du message impossible", error);
        }
    }
}
