package com.atm.threads;
import java.time.LocalDateTime;
public class ReportGeneratorThread extends Thread {
    private volatile boolean running = true;
    public ReportGeneratorThread() { setDaemon(true); }
    @Override public void run() {
        while (running) {
            try {
                Thread.sleep(30000);
                System.out.println("Report generated at " + LocalDateTime.now());
            } catch (InterruptedException ie) { running = false; }
        }
    }
    public void stopThread() { running = false; this.interrupt(); }
}
