
package com.awtlaw.student_wellness_app.model;

public class Session {

        private static int currentUserId = -1;
        private static String currentUsername;

        public static void setUser(int user_id, String username) {
                currentUserId = user_id;
                currentUsername = username;
        }

        public static int getUserId() {
                return currentUserId;
        }

        public static String getUsername() {
                return currentUsername;
        }

        public static boolean isLoggedIn() {
                return currentUserId != -1;
        }

        public static void clear() {
                currentUserId = -1;
                currentUsername = null;
        }
}