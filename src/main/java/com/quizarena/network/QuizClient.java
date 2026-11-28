
package com.quizarena.network;

import java.io.*;
import java.net.Socket;

public class QuizClient {

    public static void main(String[] args) {

        try (
                Socket socket = new Socket(
                        "localhost", 5000
                );

                PrintWriter output = new PrintWriter(
                        socket.getOutputStream(), true
                );

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()
                        )
                )
        ) {

            output.println("Hello QuizArena Server!");

            String response = input.readLine();

            System.out.println(
                    "Server Response: " + response
            );

        } catch (IOException e) {

            System.err.println(
                    "Client connection failed: "
                            + e.getMessage()
            );
        }
    }
}
