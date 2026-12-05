package com.newrelic.agent.android;

import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.aei.ApplicationExitConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttributeStore;
import com.newrelic.agent.android.analytics.AnalyticsEventStore;
import com.newrelic.agent.android.crash.CrashStore;
import com.newrelic.agent.android.harvest.HarvestConfigurable;
import com.newrelic.agent.android.harvest.HarvestConfiguration;
import com.newrelic.agent.android.hybrid.JSErrorStore;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.logging.LogLevel;
import com.newrelic.agent.android.logging.LogReportingConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.NullPayloadStore;
import com.newrelic.agent.android.payload.Payload;
import com.newrelic.agent.android.payload.PayloadStore;
import com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayLocalConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayStore;
import com.newrelic.agent.android.sessioncontext.SessionContextStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class AgentConfiguration implements HarvestConfigurable {
    private static final String DEFAULT_COLLECTOR_HOST = "mobile-collector.newrelic.com";
    private static final String DEFAULT_CRASH_COLLECTOR_HOST = "mobile-crash.newrelic.com";
    static final String DEFAULT_DEVICE_UUID = "0";
    public static final String DEFAULT_FED_RAMP_COLLECTOR_HOST = "gov-mobile-collector.newrelic.com";
    private static final String DEFAULT_FED_RAMP_CRASH_COLLECTOR_HOST = "gov-mobile-crash.newrelic.com";
    public static final int DEFAULT_MAX_CACHED_CRASH_COUNT = Integer.MAX_VALUE;
    public static final int DEFAULT_MAX_CACHED_EVENT_COUNT = 1000;
    public static final int DEFAULT_MAX_CACHED_JS_ERROR_COUNT = Integer.MAX_VALUE;
    public static final int DEFAULT_MAX_CACHED_PAYLOAD_COUNT = Integer.MAX_VALUE;
    public static final int DEFAULT_MAX_CACHED_SESSION_CONTEXT_COUNT = 32;
    public static final String DEFAULT_REGION_COLLECTOR_HOST = "mobile-collector.%s.nr-data.net";
    private static final String DEFAULT_REGION_CRASH_COLLECTOR_HOST = "mobile-crash.%s.nr-data.net";
    static final int DEVICE_UUID_MAX_LEN = 40;
    private static final String ERROR_COLLECTOR_PATH = "/mobile/errors";
    private static final int ERROR_COLLECTOR_TIMEOUT = 5000;
    private static final String HEX_COLLECTOR_PATH = "/mobile/f";
    private static final int HEX_COLLECTOR_TIMEOUT = 5000;
    private static final int NUM_IO_THREADS = 3;
    private static final int PAYLOAD_TTL = 172800000;
    private AnalyticsAttributeStore analyticsAttributeStore;
    private String applicationToken;
    private CrashStore crashStore;
    private String deviceID;
    private String entityGuid;
    private AnalyticsEventStore eventStore;
    private JSErrorStore jsErrorStore;
    private OfflineSessionReplayStore offlineSessionReplayStore;
    private SessionContextStore sessionContextStore;
    private SessionReplayStore sessionReplayStore;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    protected static AtomicReference<AgentConfiguration> instance = new AtomicReference<>(new AgentConfiguration());
    private String collectorHost = DEFAULT_COLLECTOR_HOST;
    private String crashCollectorHost = DEFAULT_CRASH_COLLECTOR_HOST;
    private boolean useSsl = true;
    private boolean reportCrashes = false;
    private boolean reportHandledExceptions = true;
    private boolean enableAnalyticsEvents = true;
    private String sessionID = null;
    private String customApplicationVersion = null;
    private String customBuildId = null;
    private String region = null;
    private String launchActivityClassName = null;
    private PayloadStore<Payload> payloadStore = new NullPayloadStore();
    private int maxCachedPayloadCount = Integer.MAX_VALUE;
    private int maxCachedJsErrorCount = Integer.MAX_VALUE;
    private int maxCachedSessionContextCount = 32;
    private int maxCachedCrashCount = Integer.MAX_VALUE;
    private int maxCachedEventCount = 1000;
    private ApplicationFramework applicationFramework = ApplicationFramework.Native;
    private String applicationFrameworkVersion = Agent.getVersion();
    private LogReportingConfiguration logReportingConfiguration = new LogReportingConfiguration(false, LogLevel.INFO);
    private ApplicationExitConfiguration applicationExitConfiguration = new ApplicationExitConfiguration(true);
    private SessionReplayConfiguration mobileSessionReplayConfiguration = new SessionReplayConfiguration();
    private SessionReplayLocalConfiguration sessionReplayLocalConfiguration = new SessionReplayLocalConfiguration();

    public static AgentConfiguration getInstance() {
        AtomicReference<AgentConfiguration> atomicReference = instance;
        AgentConfiguration agentConfiguration = new AgentConfiguration();
        while (!atomicReference.compareAndSet(null, agentConfiguration) && atomicReference.get() == null) {
        }
        return instance.get();
    }

    public AnalyticsAttributeStore getAnalyticsAttributeStore() {
        return this.analyticsAttributeStore;
    }

    public String getAppTokenHeader() {
        return Constants.Network.APPLICATION_LICENSE_HEADER;
    }

    public String getAppVersionHeader() {
        return Constants.Network.APP_VERSION_HEADER;
    }

    public ApplicationExitConfiguration getApplicationExitConfiguration() {
        return this.applicationExitConfiguration;
    }

    public ApplicationFramework getApplicationFramework() {
        return this.applicationFramework;
    }

    public String getApplicationFrameworkVersion() {
        return this.applicationFrameworkVersion;
    }

    public String getApplicationToken() {
        return this.applicationToken;
    }

    public String getCollectorHost() {
        return this.collectorHost;
    }

    public String getCrashCollectorHost() {
        return this.crashCollectorHost;
    }

    public CrashStore getCrashStore() {
        return this.crashStore;
    }

    public String getCustomApplicationVersion() {
        return this.customApplicationVersion;
    }

    public String getCustomBuildIdentifier() {
        return this.customBuildId;
    }

    public String getDefaultCollectorHost() {
        return DEFAULT_COLLECTOR_HOST;
    }

    public String getDefaultCrashCollectorHost() {
        return DEFAULT_CRASH_COLLECTOR_HOST;
    }

    public String getDeviceID() {
        return this.deviceID;
    }

    public String getDeviceOsNameHeader() {
        return Constants.Network.DEVICE_OS_NAME_HEADER;
    }

    public boolean getEnableAnalyticsEvents() {
        return this.enableAnalyticsEvents;
    }

    public String getEntityGuid() {
        return this.entityGuid;
    }

    public String getErrorCollectorHost() {
        return getCollectorHost();
    }

    public String getErrorCollectorPath() {
        return ERROR_COLLECTOR_PATH;
    }

    public int getErrorCollectorTimeout() {
        return 5000;
    }

    public AnalyticsEventStore getEventStore() {
        return this.eventStore;
    }

    public String getFedRampCollectorHost() {
        return DEFAULT_FED_RAMP_COLLECTOR_HOST;
    }

    public String getFedRampCrashCollectorHost() {
        return DEFAULT_FED_RAMP_CRASH_COLLECTOR_HOST;
    }

    public String getHexCollectorHost() {
        return getCollectorHost();
    }

    public String getHexCollectorPath() {
        return HEX_COLLECTOR_PATH;
    }

    public int getHexCollectorTimeout() {
        return 5000;
    }

    public int getIOThreadSize() {
        return 3;
    }

    public JSErrorStore getJsErrorStore() {
        return this.jsErrorStore;
    }

    public String getLaunchActivityClassName() {
        return this.launchActivityClassName;
    }

    public LogReportingConfiguration getLogReportingConfiguration() {
        return this.logReportingConfiguration;
    }

    public int getMaxCachedCrashCount() {
        return this.maxCachedCrashCount;
    }

    public int getMaxCachedEventCount() {
        return this.maxCachedEventCount;
    }

    public int getMaxCachedJsErrorCount() {
        return this.maxCachedJsErrorCount;
    }

    public int getMaxCachedPayloadCount() {
        return this.maxCachedPayloadCount;
    }

    public int getMaxCachedSessionContextCount() {
        return this.maxCachedSessionContextCount;
    }

    public OfflineSessionReplayStore getOfflineSessionReplayStore() {
        return this.offlineSessionReplayStore;
    }

    public PayloadStore<Payload> getPayloadStore() {
        return this.payloadStore;
    }

    public int getPayloadTTL() {
        return PAYLOAD_TTL;
    }

    public String getRegionalCollectorFromLicenseKey(String str) {
        String regionFromApplicationToken = parseRegionFromApplicationToken(str);
        return (regionFromApplicationToken == null || "".equals(str)) ? DEFAULT_COLLECTOR_HOST : w.D("mobile-collector.", regionFromApplicationToken, ".nr-data.net");
    }

    public boolean getReportCrashes() {
        return this.reportCrashes;
    }

    public boolean getReportHandledExceptions() {
        return this.reportHandledExceptions;
    }

    public SessionContextStore getSessionContextStore() {
        return this.sessionContextStore;
    }

    public String getSessionID() {
        if (this.sessionID == null) {
            synchronized (this) {
                try {
                    if (this.sessionID == null) {
                        this.sessionID = UUID.randomUUID().toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.sessionID;
    }

    public SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.mobileSessionReplayConfiguration;
    }

    public SessionReplayLocalConfiguration getSessionReplayLocalConfiguration() {
        return this.sessionReplayLocalConfiguration;
    }

    public SessionReplayStore getSessionReplayStore() {
        return this.sessionReplayStore;
    }

    public String parseRegionFromApplicationToken(String str) {
        if (str != null && !"".equals(str)) {
            Matcher matcher = Pattern.compile("^(.+?)x{1,2}.*").matcher(str);
            if (matcher.matches()) {
                try {
                    String strGroup = matcher.group(1);
                    if (strGroup != null && !"".equals(strGroup)) {
                        return strGroup;
                    }
                    log.warn("Region prefix empty");
                } catch (Exception e2) {
                    a.x(e2, "getRegionalCollectorFromLicenseKey: ", log);
                }
            }
        }
        return null;
    }

    public synchronized String provideSessionId() {
        String string;
        string = UUID.randomUUID().toString();
        this.sessionID = string;
        return string;
    }

    public void setAnalyticsAttributeStore(AnalyticsAttributeStore analyticsAttributeStore) {
        this.analyticsAttributeStore = analyticsAttributeStore;
    }

    public void setApplicationFramework(ApplicationFramework applicationFramework) {
        this.applicationFramework = applicationFramework;
    }

    public void setApplicationFrameworkVersion(String str) {
        this.applicationFrameworkVersion = str;
    }

    public void setApplicationToken(String str) {
        this.applicationToken = str;
        this.region = parseRegionFromApplicationToken(str);
        if (FeatureFlag.featureEnabled(FeatureFlag.FedRampEnabled)) {
            this.collectorHost = DEFAULT_FED_RAMP_COLLECTOR_HOST;
            this.crashCollectorHost = DEFAULT_FED_RAMP_CRASH_COLLECTOR_HOST;
            return;
        }
        String str2 = this.region;
        if (str2 != null) {
            this.collectorHost = w.D("mobile-collector.", str2, ".nr-data.net");
            this.crashCollectorHost = w.D("mobile-crash.", this.region, ".nr-data.net");
        } else {
            this.collectorHost = DEFAULT_COLLECTOR_HOST;
            this.crashCollectorHost = DEFAULT_CRASH_COLLECTOR_HOST;
        }
    }

    public void setCollectorHost(String str) {
        this.collectorHost = str;
    }

    public void setCrashCollectorHost(String str) {
        this.crashCollectorHost = str;
    }

    public void setCrashStore(CrashStore crashStore) {
        this.crashStore = crashStore;
    }

    public void setCustomApplicationVersion(String str) {
        this.customApplicationVersion = str;
    }

    public void setCustomBuildIdentifier(String str) {
        this.customBuildId = str;
    }

    public void setDeviceID(String str) {
        if (str == null) {
            this.deviceID = DEFAULT_DEVICE_UUID;
            return;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            this.deviceID = DEFAULT_DEVICE_UUID;
            return;
        }
        if (strTrim.length() > 40) {
            StatsEngine.get().inc(MetricNames.METRIC_UUID_TRUNCATED);
        }
        this.deviceID = strTrim.substring(0, Math.min(40, strTrim.length()));
    }

    public void setEnableAnalyticsEvents(boolean z) {
        this.enableAnalyticsEvents = z;
    }

    public void setEntityGuid(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.entityGuid = com.google.android.gms.internal.ads.a.f(str.trim());
    }

    public void setEventStore(AnalyticsEventStore analyticsEventStore) {
        this.eventStore = analyticsEventStore;
    }

    public void setJsErrorStore(JSErrorStore jSErrorStore) {
        this.jsErrorStore = jSErrorStore;
    }

    public void setLaunchActivityClassName(String str) {
        this.launchActivityClassName = str;
    }

    public void setMaxCachedCrashCount(int i2) {
        if (i2 <= 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.maxCachedCrashCount = i2;
    }

    public void setMaxCachedEventCount(int i2) {
        if (i2 <= 0) {
            i2 = 1000;
        }
        this.maxCachedEventCount = i2;
    }

    public void setMaxCachedJsErrorCount(int i2) {
        if (i2 <= 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.maxCachedJsErrorCount = i2;
    }

    public void setMaxCachedPayloadCount(int i2) {
        if (i2 <= 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.maxCachedPayloadCount = i2;
    }

    public void setMaxCachedSessionContextCount(int i2) {
        if (i2 <= 0) {
            i2 = 32;
        }
        this.maxCachedSessionContextCount = i2;
    }

    public void setOfflineSessionReplayStore(OfflineSessionReplayStore offlineSessionReplayStore) {
        this.offlineSessionReplayStore = offlineSessionReplayStore;
    }

    public void setPayloadStore(PayloadStore<Payload> payloadStore) {
        this.payloadStore = payloadStore;
    }

    public void setReportCrashes(boolean z) {
        this.reportCrashes = z;
    }

    public void setReportHandledExceptions(boolean z) {
        this.reportHandledExceptions = z;
    }

    public void setSessionContextStore(SessionContextStore sessionContextStore) {
        this.sessionContextStore = sessionContextStore;
    }

    public void setSessionReplayConfiguration(SessionReplayConfiguration sessionReplayConfiguration) {
        this.mobileSessionReplayConfiguration = sessionReplayConfiguration;
    }

    public void setSessionReplayLocalConfiguration(SessionReplayLocalConfiguration sessionReplayLocalConfiguration) {
        this.mobileSessionReplayConfiguration = this.mobileSessionReplayConfiguration;
    }

    public void setSessionReplayStore(SessionReplayStore sessionReplayStore) {
        this.sessionReplayStore = sessionReplayStore;
    }

    public void setUseSsl(boolean z) {
        if (!z) {
            log.error("Unencrypted http requests are no longer supported");
        }
        this.useSsl = true;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestConfigurable
    public void updateConfiguration(HarvestConfiguration harvestConfiguration) {
        AgentConfiguration agentConfiguration;
        this.applicationExitConfiguration.setConfiguration(harvestConfiguration.getRemote_configuration().applicationExitConfiguration);
        this.logReportingConfiguration.setConfiguration(harvestConfiguration.getRemote_configuration().logReportingConfiguration);
        this.mobileSessionReplayConfiguration.setConfiguration(harvestConfiguration.getRemote_configuration().sessionReplayConfiguration);
        this.entityGuid = harvestConfiguration.getEntity_guid();
        if (instance.get() == null || (agentConfiguration = instance.get()) == null || agentConfiguration == this) {
            return;
        }
        agentConfiguration.updateConfiguration(harvestConfiguration);
    }

    public boolean useSsl() {
        return this.useSsl;
    }
}
