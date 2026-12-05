package com.newrelic.agent.android.harvest;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.activity.config.ActivityTraceConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.analytics.SessionEvent;
import com.newrelic.agent.android.harvest.type.Harvestable;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.Metric;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.tracing.ActivityTrace;
import com.newrelic.agent.android.tracing.Trace;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Harvest implements HarvestConfigurable {
    private static final boolean DISABLE_ACTIVITY_TRACE_LIMITS_FOR_DEBUGGING = false;
    public static final long INVALID_SESSION_DURATION = 0;
    private AgentConfiguration agentConfig;
    private HarvestConfiguration harvestConfiguration = HarvestConfiguration.getDefaultHarvestConfiguration();
    private HarvestConnection harvestConnection;
    protected HarvestData harvestData;
    private HarvestDataValidator harvestDataValidator;
    private HarvestTimer harvestTimer;
    private Harvester harvester;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    protected static Harvest instance = new Harvest();
    private static final Collection<HarvestLifecycleAware> unregisteredLifecycleListeners = new ArrayList();
    private static final HarvestableCache activityTraceCache = new HarvestableCache();

    public static void addActivityTrace(ActivityTrace activityTrace) {
        if (isDisabled()) {
            return;
        }
        if (!isInitialized()) {
            activityTraceCache.add(activityTrace);
            return;
        }
        Trace trace = activityTrace.rootTrace;
        if (trace == null) {
            log.error("Activity trace is lacking a root trace!");
            return;
        }
        long j2 = trace.childExclusiveTime;
        if (j2 == 0) {
            log.error("Total trace exclusive time is zero. Ignoring trace " + trace.displayName);
            return;
        }
        if (j2 / trace.getDurationAsMilliseconds() < instance.getConfiguration().getActivity_trace_min_utilization()) {
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_TRACES_IGNORED);
            AgentLog agentLog = log;
            Trace trace2 = activityTrace.rootTrace;
            long j3 = trace2.childExclusiveTime;
            long durationAsMilliseconds = trace2.getDurationAsMilliseconds();
            String str = activityTrace.rootTrace.displayName;
            StringBuilder sbS = w.s(j3, "Exclusive trace time is too low (", RemoteSettings.FORWARD_SLASH_STRING);
            sbS.append(durationAsMilliseconds);
            sbS.append("). Ignoring trace ");
            sbS.append(str);
            agentLog.debug(sbS.toString());
            return;
        }
        ActivityTraces activityTraces = instance.getHarvestData().getActivityTraces();
        ActivityTraceConfiguration activityTraceConfiguration = instance.getActivityTraceConfiguration();
        instance.getHarvester().expireActivityTraces();
        if (activityTraces.count() < activityTraceConfiguration.getMaxTotalTraceCount()) {
            log.debug("Adding activity trace: " + activityTrace.toJsonString());
            activityTraces.add(activityTrace);
            return;
        }
        log.debug("Activity trace limit of " + activityTraceConfiguration.getMaxTotalTraceCount() + " exceeded. Ignoring trace: " + activityTrace.toJsonString());
    }

    public static void addAgentHealthException(AgentHealthException agentHealthException) {
        if (isDisabled() || !isInitialized()) {
            return;
        }
        instance.getHarvestData().getAgentHealth().addException(agentHealthException);
    }

    public static void addHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            log.error("Harvest: Argument to addHarvestListener cannot be null.");
        } else if (isInitialized()) {
            instance.getHarvester().addHarvestListener(harvestLifecycleAware);
        } else {
            if (isUnregisteredListener(harvestLifecycleAware)) {
                return;
            }
            addUnregisteredListener(harvestLifecycleAware);
        }
    }

    public static void addHttpTransaction(HttpTransaction httpTransaction) {
        if (isDisabled()) {
            return;
        }
        HttpTransactions httpTransactions = instance.getHarvestData().getHttpTransactions();
        instance.getHarvester().expireHttpTransactions();
        int report_max_transaction_count = instance.getConfiguration().getReport_max_transaction_count();
        if (httpTransactions.count() < report_max_transaction_count) {
            httpTransactions.add(httpTransaction);
            AnalyticsControllerImpl.getInstance().createNetworkRequestEvents(httpTransaction);
            return;
        }
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_TRANS_DROPPED);
        log.debug("Maximum number of transactions (" + report_max_transaction_count + ") reached. HTTP Transaction dropped.");
    }

    public static void addMetric(Metric metric) {
        if (isDisabled() || !isInitialized()) {
            return;
        }
        instance.getHarvestData().getMetrics().addMetric(metric);
    }

    private static void addUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return;
        }
        Collection<HarvestLifecycleAware> collection = unregisteredLifecycleListeners;
        synchronized (collection) {
            collection.add(harvestLifecycleAware);
        }
    }

    private void flushActivityTraceCache() {
        Iterator<Harvestable> it = activityTraceCache.flush().iterator();
        while (it.hasNext()) {
            addActivityTrace((ActivityTrace) it.next());
        }
    }

    private void flushHarvestableCaches() {
        try {
            flushActivityTraceCache();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int getActivityTraceCacheSize() {
        return activityTraceCache.getSize();
    }

    public static HarvestConfiguration getHarvestConfiguration() {
        return !isInitialized() ? HarvestConfiguration.getDefaultHarvestConfiguration() : instance.getConfiguration();
    }

    public static Harvest getInstance() {
        return instance;
    }

    public static long getMillisSinceStart() {
        Harvest harvest = getInstance();
        if (harvest == null || harvest.getHarvestTimer() == null) {
            return 0L;
        }
        long jTimeSinceStart = harvest.getHarvestTimer().timeSinceStart();
        if (jTimeSinceStart < 0) {
            return 0L;
        }
        return jTimeSinceStart;
    }

    public static void harvestNow(boolean z, boolean z2) {
        if (isInitialized()) {
            if (z) {
                instance.finalizeSession();
                AnalyticsControllerImpl.getInstance().getEventManager().setTransmitRequired();
            }
            HarvestTimer harvestTimer = instance.getHarvestTimer();
            if (harvestTimer != null) {
                harvestTimer.tickNow(z2);
            }
        }
    }

    public static void initialize(AgentConfiguration agentConfiguration) {
        instance.initializeHarvester(agentConfiguration);
        registerUnregisteredListeners();
        addHarvestListener(StatsEngine.get());
    }

    public static boolean isDisabled() {
        if (isInitialized()) {
            return instance.getHarvester().isDisabled();
        }
        return false;
    }

    public static boolean isInitialized() {
        Harvest harvest = instance;
        return (harvest == null || harvest.getHarvester() == null) ? false : true;
    }

    private static boolean isUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return false;
        }
        return unregisteredLifecycleListeners.contains(harvestLifecycleAware);
    }

    public static void notifySessionRestarted() {
        if (!isInitialized() || instance.getHarvester() == null) {
            return;
        }
        instance.getHarvester().fireOnSessionRestarted();
    }

    private static void registerUnregisteredListeners() {
        Iterator<HarvestLifecycleAware> it = unregisteredLifecycleListeners.iterator();
        while (it.hasNext()) {
            addHarvestListener(it.next());
        }
        unregisteredLifecycleListeners.clear();
    }

    public static void removeHarvestListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            log.error("Harvest: Argument to removeHarvestListener cannot be null.");
        } else if (isInitialized()) {
            instance.getHarvester().removeHarvestListener(harvestLifecycleAware);
        } else if (isUnregisteredListener(harvestLifecycleAware)) {
            removeUnregisteredListener(harvestLifecycleAware);
        }
    }

    private static void removeUnregisteredListener(HarvestLifecycleAware harvestLifecycleAware) {
        if (harvestLifecycleAware == null) {
            return;
        }
        Collection<HarvestLifecycleAware> collection = unregisteredLifecycleListeners;
        synchronized (collection) {
            collection.remove(harvestLifecycleAware);
        }
    }

    public static void setHarvestConfiguration(HarvestConfiguration harvestConfiguration) {
        if (!isInitialized()) {
            log.error("Cannot configure Harvester before initialization.");
        } else {
            log.debug("Harvest Configuration: ".concat(String.valueOf(harvestConfiguration)));
            instance.setConfiguration(harvestConfiguration);
        }
    }

    public static void setHarvestConnectInformation(ConnectInformation connectInformation) {
        if (!isInitialized()) {
            log.error("Cannot configure Harvester before initialization.");
        } else {
            log.debug("Setting Harvest connect information: ".concat(String.valueOf(connectInformation)));
            instance.setConnectInformation(connectInformation);
        }
    }

    public static void setInstance(Harvest harvest) {
        if (harvest == null) {
            log.error("Attempt to set Harvest instance to null value!");
        } else {
            instance = harvest;
        }
    }

    public static boolean shouldCollectActivityTraces() {
        ActivityTraceConfiguration activityTraceConfiguration;
        if (isDisabled()) {
            return false;
        }
        return !isInitialized() || (activityTraceConfiguration = instance.getActivityTraceConfiguration()) == null || activityTraceConfiguration.getMaxTotalTraceCount() > 0;
    }

    public static void shutdown() {
        if (isInitialized()) {
            stop();
            instance.shutdownHarvester();
        }
    }

    public static void start() {
        if (instance.getHarvestTimer() != null) {
            instance.getHarvestTimer().start();
        } else {
            log.error("Harvest timer is null");
        }
    }

    public static void stop() {
        if (instance.getHarvestTimer() != null) {
            instance.getHarvestTimer().stop();
        } else {
            log.error("Harvest timer is null");
        }
    }

    public void createHarvester() {
        this.harvestConnection = new HarvestConnection();
        this.harvestData = new HarvestData();
        Harvester harvester = new Harvester();
        this.harvester = harvester;
        harvester.setHarvestConnection(this.harvestConnection);
        this.harvester.setHarvestData(this.harvestData);
        this.harvestTimer = new HarvestTimer(this.harvester);
        HarvestDataValidator harvestDataValidator = new HarvestDataValidator();
        this.harvestDataValidator = harvestDataValidator;
        addHarvestListener(harvestDataValidator);
    }

    public void finalizeSession() {
        try {
            long millisSinceStart = getMillisSinceStart();
            if (millisSinceStart == 0) {
                log.error("Session duration is invalid!");
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_INVALID_DURATION);
            }
            float f2 = millisSinceStart / 1000.0f;
            StatsEngine.get().sample(MetricNames.SESSION_DURATION, f2);
            AgentLog agentLog = log;
            agentLog.debug("Harvest: Generating sessionDuration attribute with value " + f2);
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            analyticsControllerImpl.setAttribute(AnalyticsAttribute.SESSION_DURATION_ATTRIBUTE, (double) f2, false);
            agentLog.debug("Harvest: Generating session event.");
            analyticsControllerImpl.addEvent(new SessionEvent());
        } catch (Exception e2) {
            log.debug("Harvest: Finalize session failed with exception: " + e2.getMessage());
        }
    }

    public ActivityTraceConfiguration getActivityTraceConfiguration() {
        return this.harvestConfiguration.getAt_capture();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public HarvestConfiguration getConfiguration() {
        return this.harvestConfiguration;
    }

    public HarvestConnection getHarvestConnection() {
        return this.harvestConnection;
    }

    public HarvestData getHarvestData() {
        return this.harvestData;
    }

    public HarvestTimer getHarvestTimer() {
        return this.harvestTimer;
    }

    public Harvester getHarvester() {
        return this.harvester;
    }

    public void initializeHarvester(AgentConfiguration agentConfiguration) {
        createHarvester();
        this.harvester.setAgentConfiguration(agentConfiguration);
        this.harvester.setHarvestConfiguration(instance.getConfiguration());
        flushHarvestableCaches();
        this.agentConfig = agentConfiguration;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public void setConfiguration(HarvestConfiguration harvestConfiguration) {
        updateConfiguration(harvestConfiguration);
    }

    public void setConnectInformation(ConnectInformation connectInformation) {
        this.harvestConnection.setConnectInformation(connectInformation);
        this.harvestData.setDeviceInformation(connectInformation.getDeviceInformation());
    }

    public void setHarvestConnection(HarvestConnection harvestConnection) {
        this.harvestConnection = harvestConnection;
    }

    public void shutdownHarvester() {
        HarvestTimer harvestTimer = this.harvestTimer;
        if (harvestTimer != null) {
            harvestTimer.shutdown();
        }
        this.harvestTimer = null;
        this.harvester = null;
        this.harvestConnection = null;
        this.harvestData = null;
    }

    public void startSession() {
        try {
            this.harvestTimer.setSessionStartTimeMs(System.currentTimeMillis());
            AgentLog agentLog = log;
            agentLog.debug("Harvest: Session limit reached (4 hours). Resetting session start time.");
            agentLog.debug("Harvest: Session limit reached (4 hours). Creating new session.");
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            if (analyticsControllerImpl == null || this.agentConfig == null) {
                return;
            }
            analyticsControllerImpl.getAttribute("sessionId").setStringValue(this.agentConfig.provideSessionId()).setPersistent(false);
            analyticsControllerImpl.removeAttribute(AnalyticsAttribute.SESSION_DURATION_ATTRIBUTE);
        } catch (Exception e2) {
            log.debug("Harvest: Session limit reached (4 hours). Creating new session failed with exception: " + e2.getMessage());
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public void updateConfiguration(HarvestConfiguration harvestConfiguration) {
        this.harvestConfiguration.updateConfiguration(harvestConfiguration);
        this.harvestTimer.updateConfiguration(harvestConfiguration);
        this.harvestConnection.updateConfiguration(harvestConfiguration);
        this.harvestData.updateConfiguration(harvestConfiguration);
        this.harvester.updateConfiguration(harvestConfiguration);
    }

    public static void harvestNow(boolean z, Runnable runnable) {
        if (isInitialized()) {
            if (z) {
                instance.finalizeSession();
                AnalyticsControllerImpl.getInstance().getEventManager().setTransmitRequired();
            }
            HarvestTimer harvestTimer = instance.getHarvestTimer();
            if (harvestTimer != null) {
                harvestTimer.tickNow(runnable);
            }
        }
    }
}
