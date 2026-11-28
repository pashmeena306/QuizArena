
package com.quizarena.concurrent;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class QuizMessageQueue {

    private final BlockingQueue<QuizAttemptMessage> queue =
            new LinkedBlockingQueue<>();

    private final Thread worker;

    private volatile boolean running = true;

    public QuizMessageQueue() {

        worker = new Thread(
                this::processMessages,
                "QuizArena-Message-Worker"
        );

        worker.start();
    }

    // Add a quiz attempt message to the queue
    public void submitMessage(
            int studentId,
            String subject,
            int score
    ) {

        if (studentId <= 0 || subject == null
                || subject.isBlank() || score < 0) {
            throw new IllegalArgumentException(
                    "Invalid quiz message."
            );
        }

        if (!running) {
            throw new IllegalStateException(
                    "Message queue is closed."
            );
        }

        queue.add(
                new QuizAttemptMessage(
                        studentId, subject, score
                )
        );
    }

    // Background worker processes messages
    private void processMessages() {

        while (true) {

            try {

                QuizAttemptMessage message = queue.take();

                if (message.isStopMessage()) {
                    break;
                }

                System.out.println(
                        "Processing Quiz Attempt:"
                );

                System.out.println(
                        "Student ID: " + message.getStudentId()
                );

                System.out.println(
                        "Subject: " + message.getSubject()
                );

                System.out.println(
                        "Score: " + message.getScore()
                );

                System.out.println(
                        "Message processed successfully."
                );

                System.out.println("-------------------------");

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // Stop the worker safely
    public void shutdown() throws InterruptedException {

        running = false;

        queue.put(QuizAttemptMessage.stopMessage());

        worker.join();
    }

    // Immutable message class
    private static class QuizAttemptMessage {

        private final int studentId;
        private final String subject;
        private final int score;
        private final boolean stop;

        public QuizAttemptMessage(
                int studentId,
                String subject,
                int score
        ) {

            this.studentId = studentId;
            this.subject = subject;
            this.score = score;
            this.stop = false;
        }

        private QuizAttemptMessage() {

            this.studentId = 0;
            this.subject = "";
            this.score = 0;
            this.stop = true;
        }

        public static QuizAttemptMessage stopMessage() {
            return new QuizAttemptMessage();
        }

        public int getStudentId() {
            return studentId;
        }

        public String getSubject() {
            return subject;
        }

        public int getScore() {
            return score;
        }

        public boolean isStopMessage() {
            return stop;
        }
    }
}
