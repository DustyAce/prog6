package communication;

import com.fasterxml.jackson.core.JsonProcessingException;
import commands.meta.Invoker;
import handlers.CollectionHandler;
import handlers.OutputHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shared.Response;
import shared.commands.CommandRequest;
import shared.elements.Route;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.channels.Selector;
import java.util.ArrayList;

public class CommunicationHandler {
    private static final Logger logger = LogManager.getLogger("com.github.dustyace.lab6");
    static int port = 1430;
    static DatagramSocket ds;
    static DatagramPacket dp;

    public static void recieve() {
        try {
            byte[] arr = new byte[2048];
            ds = new DatagramSocket(port);
            dp = new DatagramPacket(arr, arr.length);
            ds.receive(dp);
            logger.info("Recieved a request...");
            logger.debug("from {}:{}", dp.getAddress(), dp.getPort());
            CommandRequest req = SerializationHandler.deserialize_request(arr);
            logger.info("Request successfuly deserialized");
//todo:
// to allow the server to read commands from System.in, I HAVE to use a DatagramChannel
// in non-blocking mode. replase DatagramSocket with one
// god help you, future me

            processRequest(req);
        } catch (JsonProcessingException jpe) {
            logger.error("Request couldn't be deserialized");
            logger.error(jpe);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            ds.close();
        }
    }

    private static void processRequest(CommandRequest req) throws IOException {
        Invoker.executeCommand(req);
        Response r = createResponse();
        byte[] message = SerializationHandler.serialize_response(r);
        DatagramPacket dpr = new DatagramPacket(message, message.length, dp.getAddress(), dp.getPort());
        ds.send(dpr);
        logger.info("Sent response.");
    }

    private static Response createResponse() {
        ArrayList<Route> routes = OutputHandler.getRoutes();
        return new Response(routes, OutputHandler.getMessage());
    }
}
