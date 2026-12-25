package utils;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class DebugWindow {

    private static final JFrame frame = new JFrame("Debug Console");
    private static final JTextArea console = new JTextArea();
    private static final JTextField input = new JTextField();

    private static final int MAX_LOGS = 1000;
    private static final String[] logs = new String[MAX_LOGS];

    private static int nextLog = 0;
    private static int logCount = 0;

    private static final BlockingQueue<String> inputQueue = new LinkedBlockingQueue<>();

    private static final ArrayList<InputListener> listeners = new ArrayList<>();

    static {
        clearLogFile();

        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        console.setEditable(false);
        console.setFont(new Font("Monospaced", Font.PLAIN, 14));

        input.setFont(new Font("Monospaced", Font.PLAIN, 14));

        input.addActionListener(e -> {
            String value = input.getText();

            input.setText("");

            addLog("> " + value);

            inputQueue.offer(value);

            updateListeners(value);
        });

        frame.add(new JScrollPane(console), BorderLayout.CENTER);
        frame.add(input, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    /**
     * Adds an InputListener to listen to the console.
     * 
     * @param listener - the InputListener to listen.
     * @since v0.1
     */
    public static void addInputListener(InputListener listener) {
        listeners.add(listener);
    }

    /**
     * Print a message to the log and console.
     * 
     * @param message - the message to print.
     * @since v0.1
     */
    public static void addLog(String message) {

        saveLogToFile(message);

        logs[nextLog] = message;
        nextLog = (nextLog + 1) % MAX_LOGS;

        if (logCount < MAX_LOGS) {
            logCount++;
        }

        SwingUtilities.invokeLater(() -> {
            console.append(message + "\n");

            if (logCount == MAX_LOGS) {
                try {
                    int end = console.getLineEndOffset(0);
                    console.getDocument().remove(0, end);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            console.setCaretPosition(
                    console.getDocument().getLength());
        });
    }

    /**
     * Removes all the InputListeners from listening.
     * 
     * @since v0.1
     */
    public static void clearInputs() {
        inputQueue.clear();
    }

    /**
     * Get the first input entered by the user (removes it after).
     * 
     * @return the first input.
     * @since v0.1
     */
    public static String getInput() {
        return inputQueue.poll();
    }

    /**
     * Get the first input entered by the user (removes it after). 
     * Prints a message and then gets the first input in the queue.
     * @param prompt - the prompt to send the user.
     * @return The last input in the inputs backlog.
     * @since v0.1
     */
    public static String getInput(String prompt) {
        addLog(prompt);
        return getInput();
    }

    /**
     * Clear the inputs backlog and waiting for an input.
     * @return The prompt the user wrote.
     * @since v0.1
     */
    public static String waitForInput() {
        clearInputs();
        try {
            return inputQueue.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    /**
     * Clear the inputs backlog and waiting for an input.
     * Prints a message and then gets the first input in the queue.
     * @param prompt - the prompt to send the user.
     * @return The prompt the user wrote
     * @since v0.1
     */
    public static String waitForInput(String prompt) {
        addLog(prompt);
        clearInputs();
        try {
            return inputQueue.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    /**
     * Updating all the liseners.
     * @param input - the value each lisener gets.
     * @since v0.1
     */
    private static void updateListeners(String input) {
        for (InputListener listener : listeners) {
            listener.onInput(input);
        }
    }

    /**
     * Adding to the log file.
     * @param message - the message to add to the log file.
     * @since v0.1
     */
    private static void saveLogToFile(String message) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("debug.log", true))) {

            writer.println(message);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Clears the log file.
     * @since v0.1
     */
    private static void clearLogFile() {
        try (@SuppressWarnings("unused")
        PrintWriter writer = new PrintWriter("debug.log")) {

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}