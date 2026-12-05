package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import defpackage.w;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayModeManager {
    private static volatile SessionReplayModeManager instance;
    private final SessionReplayConfiguration configuration;
    private final AtomicReference<SessionReplayMode> currentMode;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static final Object lock = new Object();

    private SessionReplayModeManager(SessionReplayConfiguration sessionReplayConfiguration) {
        this.configuration = sessionReplayConfiguration;
        SessionReplayMode sessionReplayModeFromString = sessionReplayConfiguration.isEnabled() ? SessionReplayMode.fromString(sessionReplayConfiguration.getMode()) : SessionReplayMode.OFF;
        this.currentMode = new AtomicReference<>(sessionReplayModeFromString);
        log.debug("SessionReplayModeManager initialized with mode: ".concat(String.valueOf(sessionReplayModeFromString)));
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_MODE + sessionReplayModeFromString.getValue());
    }

    public static SessionReplayModeManager getInstance(SessionReplayConfiguration sessionReplayConfiguration) {
        if (instance == null) {
            synchronized (lock) {
                try {
                    if (instance == null) {
                        instance = new SessionReplayModeManager(sessionReplayConfiguration);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public static void resetInstance() {
        synchronized (lock) {
            instance = null;
        }
    }

    public SessionReplayConfiguration getConfiguration() {
        return this.configuration;
    }

    public SessionReplayMode getCurrentMode() {
        return this.currentMode.get();
    }

    public boolean isErrorMode() {
        return this.currentMode.get() == SessionReplayMode.ERROR;
    }

    public boolean isFullMode() {
        return this.currentMode.get() == SessionReplayMode.FULL;
    }

    public boolean isRecording() {
        return this.currentMode.get() != SessionReplayMode.OFF;
    }

    public boolean transitionTo(SessionReplayMode sessionReplayMode, String str) {
        SessionReplayMode sessionReplayMode2 = this.currentMode.get();
        if (sessionReplayMode2 == sessionReplayMode) {
            log.debug("SessionReplay: Already in " + String.valueOf(sessionReplayMode) + " mode. Trigger: " + str);
            return false;
        }
        AtomicReference<SessionReplayMode> atomicReference = this.currentMode;
        while (!atomicReference.compareAndSet(sessionReplayMode2, sessionReplayMode)) {
            if (atomicReference.get() != sessionReplayMode2) {
                log.debug("SessionReplay: Mode transition failed due to concurrent modification. Trigger: " + str);
                return false;
            }
        }
        AgentLog agentLog = log;
        StringBuilder sbW = w.w("SessionReplay: Mode transition: ", String.valueOf(sessionReplayMode2), " → ", String.valueOf(sessionReplayMode), ". Trigger: ");
        sbW.append(str);
        agentLog.info(sbW.toString());
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_MODE_TRANSITION + sessionReplayMode2.getValue() + "_to_" + sessionReplayMode.getValue());
        return true;
    }

    public static SessionReplayModeManager getInstance() {
        return instance;
    }
}
