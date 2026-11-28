
package com.quizarena.concurrent;

import com.quizarena.database.QuizAttemptDAO;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class QuizStatisticsService {

    private final ReadWriteLock lock =
            new ReentrantReadWriteLock();

    private List<Object[]> leaderboardCache;

    public List<Object[]> getLeaderboard() throws SQLException {

        lock.readLock().lock();

        try {
            if (leaderboardCache != null) {
                return leaderboardCache;
            }
        } finally {
            lock.readLock().unlock();
        }

        lock.writeLock().lock();

        try {
            if (leaderboardCache == null) {

                QuizAttemptDAO dao = new QuizAttemptDAO();

                leaderboardCache = List.copyOf(
                        dao.getLeaderboard()
                );
            }

            return leaderboardCache;

        } finally {
            lock.writeLock().unlock();
        }
    }

    public void refreshLeaderboard() {

        lock.writeLock().lock();

        try {
            leaderboardCache = null;
        } finally {
            lock.writeLock().unlock();
        }
    }
}
