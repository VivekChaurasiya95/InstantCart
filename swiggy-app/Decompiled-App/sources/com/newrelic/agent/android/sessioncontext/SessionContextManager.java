package com.newrelic.agent.android.sessioncontext;

import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SessionContextManager implements HarvestLifecycleAware {
    private static SessionContextManager instance;
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public static synchronized SessionContextManager initialize() {
        try {
            if (instance == null) {
                instance = new SessionContextManager();
            }
            Harvest.addHarvestListener(instance);
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static synchronized void shutdown() {
        SessionContextManager sessionContextManager = instance;
        if (sessionContextManager != null) {
            Harvest.removeHarvestListener(sessionContextManager);
            instance = null;
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        snapshotCurrentSessionContext();
    }

    public void snapshotCurrentSessionContext() {
        SessionContextStore sessionContextStore = AgentConfiguration.getInstance().getSessionContextStore();
        if (sessionContextStore == null) {
            return;
        }
        try {
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            Set<AnalyticsAttribute> sessionAttributes = analyticsControllerImpl == null ? Collections.EMPTY_SET : analyticsControllerImpl.getSessionAttributes();
            Harvest harvest = Harvest.getInstance();
            sessionContextStore.upsert(new SessionManifest(AgentConfiguration.getInstance().getSessionID(), Harvest.getHarvestConfiguration().getDataToken().getAgentId(), (harvest == null || harvest.getHarvestTimer() == null) ? 0L : harvest.getHarvestTimer().getSessionStartTimeMs(), System.currentTimeMillis(), sessionAttributes));
        } catch (Exception e2) {
            a.x(e2, "SessionContextManager: failed to snapshot session context: ", log);
        }
    }
}
