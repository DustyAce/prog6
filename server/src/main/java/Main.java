import commands.meta.Invoker;
import communication.CommunicationHandler;
import handlers.FileHandler;
import handlers.InputHandler;
import handlers.OutputHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    public static void main(String[] args) {
        Runtime.getRuntime().addShutdownHook(new Shutdown());
        FileHandler.load();
        InputHandler ih = new InputHandler();
        CommunicationHandler ch = new CommunicationHandler();
        ch.start();
        ih.start();
    }
}
