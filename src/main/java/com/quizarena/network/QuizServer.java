
package com.quizarena.network;

import java.io.*;
import java.net.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QuizServer {

    private static final int PORT = 5000;

    private static final ExecutorService threadPool =
            Executors.newFixedThreadPool(5);

    public static void main(String[] args) {

        try (ServerSocket serverSocket =
                     new ServerSocket(PORT)) {

            System.out.println(
                    "QuizArena Server started on port " + PORT
            );

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "Client connected: "
                                + clientSocket.getInetAddress()
                );

                threadPool.execute(
                        () -> handleClient(clientSocket)
                );
            }

        } catch (IOException e) {

            System.err.println(
                    "Server error: " + e.getMessage()
            );

        } finally {
            threadPool.shutdown();
        }
    }

    private static void handleClient(Socket socket) {

        try (
                Socket client = socket;

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(
                                client.getInputStream()
                        )
                );

                PrintWriter output = new PrintWriter(
                        client.getOutputStream(), true
                )
        ) {

            String message = input.readLine();

            System.out.println(
                    "Received: " + message
            );

            output.println(
                    "QuizArena Server: Message received successfully!"
            );

        } catch (IOException e) {

            System.err.println(
                    "Client communication error: "
                            + e.getMessage()
            );
        }
    }
}
