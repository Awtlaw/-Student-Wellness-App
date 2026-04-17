package com.awtlaw.student_wellness_app.model;

import java.util.ArrayList;
import java.util.List;

public class AppEventBus {

    private static final List<Runnable> listeners = new ArrayList<>();

    public static void subscribe(Runnable listener) {
        listeners.add(listener);
    }

    public static void notifyUpdate() {
        for (Runnable r : listeners) {
            r.run();
        }
    }
}