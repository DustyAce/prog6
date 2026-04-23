package userIO;

import Communication.CommunicationHandler;
import shared.commands.CommandEnum;
import shared.commands.CommandRequest;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExecuteScript {
    public static void execute(File f) {
        try {
            InputHandler.sc = new Scanner(f);
            while (InputHandler.sc.hasNext()) {
                CommandRequest cr = InputHandler.commandInput();
                if (cr == null) { System.out.println("No such command. Try 'help'"); continue; }
                if (cr.getCommand() == CommandEnum.EXIT) {System.out.println("k bye"); System.exit(0);}
                CommunicationHandler.request(cr);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No such file :(");
        } finally {
            InputHandler.sc = new Scanner(System.in);
        }
    }
}
