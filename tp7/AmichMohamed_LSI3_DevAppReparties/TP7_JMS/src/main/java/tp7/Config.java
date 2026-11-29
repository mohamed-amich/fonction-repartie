package tp7;

final class Config {
    static final int PORT = 61616;
    static final String BROKER_URL = "tcp://localhost:" + PORT;
    static final String TOPIC = "tp7.salutations";

    private Config() {}
}
