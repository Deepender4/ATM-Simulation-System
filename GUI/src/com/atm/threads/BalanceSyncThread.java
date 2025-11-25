package com.atm.threads;
import com.atm.dao.AccountDAO;
import com.atm.model.Account;
import java.util.Map;
public class BalanceSyncThread extends Thread {
    private final Map<Integer, Account> cache;
    private final AccountDAO dao;
    private volatile boolean running = true;
    public BalanceSyncThread(Map<Integer, Account> cache) { this.cache = cache; this.dao = new AccountDAO(); setDaemon(true); }
    @Override public void run() {
        while (running) {
            try {
                Thread.sleep(10000);
                for (Account a : cache.values()) {
                    try { dao.update(a); } catch (Exception e) { e.printStackTrace(); }
                }
            } catch (InterruptedException ie) { running = false; }
        }
    }
    public void stopThread() { running = false; this.interrupt(); }
}
