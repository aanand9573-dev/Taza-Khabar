package service;

import java.util.Timer;
import java.util.TimerTask;

public class SchedulerService {

    public void start(Runnable task) {
        Timer timer = new Timer();

        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                task.run();
            }
        }, 0, 120000); // every 2 minutes
    }
}