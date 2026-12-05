package com.newrelic.agent.android.harvest;

import com.appsflyer.internal.i;
import com.moengage.pushbase.activities.d;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.stats.TicToc;
import com.newrelic.agent.android.util.NamedThreadFactory;
import defpackage.w;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class HarvestTimer implements Runnable {
    private static final long NEVER_TICKED = -1;
    protected final Harvester harvester;
    protected long lastTickTime;
    public static final long DEFAULT_HARVEST_PERIOD = 60000;
    private static final long HARVEST_PERIOD_LEEWAY = 1000;
    static final long DEFAULT_SESSION_DURATION_PERIOD = 14400000;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(new NamedThreadFactory("Harvester"));
    private final AgentLog log = AgentLogManager.getAgentLog();
    private ScheduledFuture tickFuture = null;
    protected long period = DEFAULT_HARVEST_PERIOD;
    private final Lock lock = new ReentrantLock();
    private long startTimeMs = 0;
    private long sessionStartTimeMs = 0;

    public HarvestTimer(Harvester harvester) {
        this.harvester = harvester;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tickNow$1(HarvestTimer harvestTimer, Runnable runnable) {
        harvestTimer.tick();
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Exception e2) {
                this.log.error("Exception in tickNow onComplete callback: " + e2.getMessage());
                AgentHealth.noticeException(e2);
            }
        }
    }

    private long now() {
        return System.currentTimeMillis();
    }

    private void tickIfReady() {
        long jTimeSinceLastTick = timeSinceLastTick();
        if (HARVEST_PERIOD_LEEWAY + jTimeSinceLastTick < this.period && jTimeSinceLastTick != -1) {
            AgentLog agentLog = this.log;
            long j2 = this.lastTickTime;
            StringBuilder sbS = w.s(jTimeSinceLastTick, "HarvestTimer: Tick is too soon (", " delta) Last tick time: ");
            sbS.append(j2);
            sbS.append(" . Skipping.");
            agentLog.debug(sbS.toString());
            return;
        }
        this.log.debug("HarvestTimer: time since last tick: " + jTimeSinceLastTick);
        try {
            tick();
        } catch (Exception e2) {
            this.log.error("HarvestTimer: Exception in timer tick: " + e2.getMessage());
            AgentHealth.noticeException(e2);
        }
        this.log.debug("Set last tick time to: " + this.lastTickTime);
    }

    public void cancelPendingTasks() {
        try {
            this.lock.lock();
            ScheduledFuture scheduledFuture = this.tickFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.tickFuture = null;
            }
        } finally {
            this.lock.unlock();
        }
    }

    public long getSessionStartTimeMs() {
        return this.sessionStartTimeMs;
    }

    public boolean isRunning() {
        return this.tickFuture != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.locks.Lock] */
    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                this.lock.lock();
                tickIfReady();
            } catch (Exception e2) {
                this.log.error("HarvestTimer: Exception in timer tick: " + e2.getMessage());
                AgentHealth.noticeException(e2);
            }
        } finally {
            this.lock.unlock();
        }
    }

    public long sessionTimeSinceStart() {
        if (this.sessionStartTimeMs == 0) {
            return 0L;
        }
        return now() - this.sessionStartTimeMs;
    }

    public void setPeriod(long j2) {
        this.period = j2;
    }

    public void setSessionStartTimeMs(long j2) {
        this.sessionStartTimeMs = j2;
    }

    public void setTimeSinceStart(long j2) {
        this.startTimeMs = j2;
    }

    public void shutdown() {
        cancelPendingTasks();
        this.scheduler.shutdownNow();
    }

    public void start() {
        if (!FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting) && ApplicationStateMonitor.isAppInBackground()) {
            this.log.warn("HarvestTimer: Attempting to start while app is in background");
            return;
        }
        if (isRunning()) {
            this.log.warn("HarvestTimer: Attempting to start while already running");
            return;
        }
        long j2 = this.period;
        AgentLog agentLog = this.log;
        if (j2 <= 0) {
            agentLog.error("HarvestTimer: Refusing to start with a period of 0 ms");
            return;
        }
        agentLog.debug("HarvestTimer: Starting with a period of " + j2 + "ms");
        this.startTimeMs = now();
        this.sessionStartTimeMs = now();
        this.tickFuture = this.scheduler.scheduleWithFixedDelay(this, 0L, this.period, TimeUnit.MILLISECONDS);
        this.harvester.start();
    }

    public void stop() {
        if (!isRunning()) {
            this.log.warn("HarvestTimer: Attempting to stop when not running");
            return;
        }
        cancelPendingTasks();
        this.log.debug("HarvestTimer: Stopped");
        this.startTimeMs = 0L;
        this.sessionStartTimeMs = 0L;
        this.harvester.stop();
    }

    public void tick() {
        this.log.debug("Harvest: tick");
        TicToc ticTocTic = new TicToc().tic();
        try {
            if (FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting)) {
                this.harvester.execute();
                this.log.debug("Harvest: executed");
                this.log.debug("Harvest: executed in the background");
            } else if (ApplicationStateMonitor.isAppInBackground()) {
                this.log.error("HarvestTimer: Attempting to harvest while app is in background");
            } else {
                this.harvester.execute();
                this.log.debug("Harvest: executed");
            }
            this.lastTickTime = now();
        } catch (Exception e2) {
            this.log.error("HarvestTimer: Exception in harvest execute: " + e2.getMessage());
            AgentHealth.noticeException(e2);
        }
        if (this.harvester.isDisabled()) {
            stop();
        }
        this.log.debug("HarvestTimer tick took " + ticTocTic.toc() + "ms");
    }

    public void tickNow(boolean z) {
        try {
            ScheduledFuture<?> scheduledFutureSchedule = this.scheduler.schedule(new i(this, 21), 0L, TimeUnit.MILLISECONDS);
            if (!z || scheduledFutureSchedule.isCancelled()) {
                return;
            }
            scheduledFutureSchedule.get();
            this.startTimeMs = now();
        } catch (Exception e2) {
            this.log.error("Exception waiting for tickNow to finish: " + e2.getMessage());
            AgentHealth.noticeException(e2);
        }
    }

    public long timeSinceLastTick() {
        if (this.lastTickTime == 0) {
            return -1L;
        }
        return now() - this.lastTickTime;
    }

    public long timeSinceStart() {
        if (this.startTimeMs == 0) {
            return 0L;
        }
        return now() - this.startTimeMs;
    }

    public void updateConfiguration(HarvestConfiguration harvestConfiguration) {
    }

    public void tickNow(Runnable runnable) {
        try {
            this.scheduler.schedule(new d(7, this, this, runnable), 0L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            this.log.error("Exception in tickNow: " + e2.getMessage());
            AgentHealth.noticeException(e2);
        }
    }
}
