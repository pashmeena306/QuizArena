
package com.quizarena;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import com.quizarena.gui.WelcomeFrame;
import com.quizarena.database.QuestionSeeder;
import com.quizarena.database.DatabaseInitializer;
import com.quizarena.concurrent.QuizMessageQueue;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println("Unable to set application theme.");
        }
        DatabaseInitializer.initialize();

        QuestionSeeder.seed();

        SwingUtilities.invokeLater(() -> {
            WelcomeFrame welcome = new WelcomeFrame();
            welcome.setVisible(true);
        });
    }
}
