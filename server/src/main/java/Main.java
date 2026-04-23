import commands.meta.Invoker;
import communication.CommunicationHandler;
import handlers.FileHandler;
import handlers.OutputHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger("com.github.dustyace.lab6");
    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Shutdown());
        FileHandler.load();
        logger.info("Server is up!");
        while (true) {
            logger.info("Server listening for input.");
            CommunicationHandler.recieve();
        }
    }
}
