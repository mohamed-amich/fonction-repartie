package tp7;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {
    public static void main(String[] args) throws Exception {
        BrokerService broker = new BrokerService();
        broker.setBrokerName("TP7");
        broker.setPersistent(false);
        broker.addConnector("tcp://0.0.0.0:" + Config.PORT);
        broker.start();
        broker.waitUntilStarted();
        System.out.println("Broker TP7 actif sur le port " + Config.PORT);
        broker.waitUntilStopped();
    }
}
