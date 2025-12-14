package main;

import factories.CommandFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import fileio.CommandsLoader;
import fileio.UsersLoader;
import simulation.TicketTrackingSim;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * main.App represents the main application logic that processes input commands,
 * generates outputs, and writes them to a file
 */
public class App {
    private static final String inputUserFile = "input/database/users.json";

    private static final ObjectWriter writer = new ObjectMapper().writer().withDefaultPrettyPrinter();

    /**
     * Runs the application: reads commands from an input file,
     * processes them, generates results, and writes them to an output file
     *
     * @param inputPath path to the input file containing commands
     * @param outputPath path to the file where results should be written
     */
    public static void run(String inputPath, String outputPath) throws IOException {
        // feel free to change this if needed (however keep 'outputs' variable name to be used for writing)
        List<ObjectNode> outputs = new ArrayList<>();

        /*
            TODO 1 :
            Load initial user data and commands. we strongly recommend using jackson library.
            you can use the reading from hw1 as a reference.
            however you can use some of the more advanced features of
            jackson library, available here: https://www.baeldung.com/jackson-annotations
        */

        UsersLoader usersLoader;
        CommandsLoader commandsLoader;

        try {
            usersLoader = new UsersLoader(inputUserFile);
        } catch (IOException e) {
            System.out.println("Users loading failed!");
            return;
        }

        try {
            commandsLoader = new CommandsLoader(inputPath);
        } catch (IOException e) {
            System.out.println("Commands loading failed!");
            return;
        }

        // Create the core
        TicketTrackingSim sim = new TicketTrackingSim(usersLoader.getUsers());

        // Set the starting day of the project flow
        sim.setStartTime(commandsLoader.getCommands().getFirst().getTimestamp());

        // TODO 2: process commands.
        ObjectNode cmdOutput;

        CommandFactory cmdFactory = new CommandFactory();

        String today = commandsLoader.getCommands().getFirst().getTimestamp();
        LocalDate currentTime = LocalDate.parse(today);
        // Process every command
        for (CommandInput cmdInput : commandsLoader.getCommands()) {
            LocalDate commandTime = LocalDate.parse(cmdInput.getTimestamp());
            int daysBetween = (int) ChronoUnit.DAYS.between(currentTime, commandTime) + 1;

            // Simulates the passing of days and executes all automatic updates
            while (daysBetween > 0) {
                sim.doAutomateChangesForThisDay(currentTime.toString());
                currentTime = currentTime.plusDays(1);
                daysBetween--;
            }

            cmdOutput = cmdFactory.create(cmdInput.getCommand()).execute(sim, cmdInput);
            if (cmdOutput != null) {
                outputs.add(cmdOutput);
            }
        }

        // TODO 3: create objectnodes for output, add them to outputs list.

        // DO NOT CHANGE THIS SECTION IN ANY WAY
        try {
            File outputFile = new File(outputPath);
            outputFile.getParentFile().mkdirs();
            writer.withDefaultPrettyPrinter().writeValue(outputFile, outputs);
        } catch (IOException e) {
            System.out.println("error writing to output file: " + e.getMessage());
        }
    }
}
