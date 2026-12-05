package com.newrelic.agent.android.ndk;

import android.content.Context;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.agentdata.AgentDataController;
import com.newrelic.agent.android.agentdata.AgentDataReporter;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.crash.CrashReporter;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestAdapter;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessioncontext.SessionContextStore;
import com.newrelic.agent.android.sessioncontext.SessionManifest;
import com.newrelic.agent.android.stats.StatsEngine;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NativeReporting extends HarvestAdapter {
    protected final NativeReportListener nativeReportListener;
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    protected static AtomicReference<NativeReporting> instance = new AtomicReference<>(null);
    protected static AtomicReference<AgentNDK> agentNdk = new AtomicReference<>(null);

    public static class ANRException extends NativeException {
        public ANRException(String str) {
            super(str);
        }
    }

    public static class NativeCrashException extends NativeException {
        public NativeCrashException(String str) {
            super(str);
        }
    }

    public static class NativeReportListener implements AgentNDKListener {
        /* JADX WARN: Code duplicated, block: B:14:0x002f A[PHI: r8
  0x002f: PHI (r8v4 long) = (r8v3 long), (r8v6 long) binds: [B:13:0x002d, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        private void addCrashSessionDuration(Set<AnalyticsAttribute> set, String str, boolean z, SessionManifest sessionManifest) {
            long sessionStartMs;
            float f2 = -1.0f;
            if (!z) {
                sessionStartMs = Harvest.getMillisSinceStart();
                if (sessionStartMs != 0) {
                    f2 = sessionStartMs / 1000.0f;
                }
            } else if (sessionManifest != null && sessionManifest.getSessionStartMs() > 0) {
                long jExtractNativeTimestampSec = extractNativeTimestampSec(str);
                if (jExtractNativeTimestampSec > 0) {
                    sessionStartMs = (jExtractNativeTimestampSec * 1000) - sessionManifest.getSessionStartMs();
                    if (sessionStartMs >= 0) {
                        f2 = sessionStartMs / 1000.0f;
                    }
                }
            }
            if (f2 >= b.DEFAULT_ASPECT_RATIO) {
                set.add(new AnalyticsAttribute(AnalyticsAttribute.SESSION_DURATION_ATTRIBUTE, f2));
            }
        }

        private String extractNativeSessionId(String str) {
            try {
                String strOptString = new JSONObject(str).getJSONObject("backtrace").optString("sessionid", null);
                if (strOptString == null || strOptString.isEmpty()) {
                    return null;
                }
                return strOptString;
            } catch (Exception e2) {
                NativeReporting.log.warn("NativeReporting: could not read sessionid from native report: " + e2);
                return null;
            }
        }

        private long extractNativeTimestampSec(String str) {
            try {
                return new JSONObject(str).getJSONObject("backtrace").optLong("timestamp", 0L);
            } catch (Exception unused) {
                return 0L;
            }
        }

        private SessionManifest lookupSessionManifest(String str) {
            SessionContextStore sessionContextStore = AgentConfiguration.getInstance().getSessionContextStore();
            SessionManifest sessionManifest = sessionContextStore != null ? sessionContextStore.get(str) : null;
            if (sessionManifest == null) {
                NativeReporting.log.warn("NativeReporting: no session manifest for crash origin [" + str + "]; using current session attributes");
            }
            return sessionManifest;
        }

        public boolean onApplicationNotResponding(String str) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_REPORTS_ANR);
            HashMap<String, Object> map = new HashMap<String, Object>() { // from class: com.newrelic.agent.android.ndk.NativeReporting.NativeReportListener.2
                {
                    put("platform", "native");
                    put(AnalyticsAttribute.ANR, Boolean.TRUE);
                }
            };
            NativeException aNRException = new ANRException(str);
            map.put(AnalyticsAttribute.NATIVE_THREADS_ATTRIBUTE, aNRException.getNativeStackTrace().getThreads());
            map.put(AnalyticsAttribute.NATIVE_EXCEPTION_MESSAGE_ATTRIBUTE, aNRException.getNativeStackTrace().getExceptionMessage());
            if (aNRException.getNativeStackTrace().getCrashedThread() != null) {
                map.put(AnalyticsAttribute.NATIVE_CRASHING_THREAD_ID_ATTRIBUTE, Long.valueOf(aNRException.getNativeStackTrace().getCrashedThread().getThreadId()));
            }
            if (AgentDataReporter.getInstance() != null) {
                return AgentDataController.sendAgentData(aNRException, map);
            }
            NativeReporting.log.error("Could not report native exception: AgentDataReporter is disabled.");
            return false;
        }

        public boolean onNativeCrash(String str) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_REPORTS_CRASH);
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            String strExtractNativeSessionId = extractNativeSessionId(str);
            boolean z = (strExtractNativeSessionId == null || strExtractNativeSessionId.equals(AgentConfiguration.getInstance().getSessionID())) ? false : true;
            SessionManifest sessionManifestLookupSessionManifest = z ? lookupSessionManifest(strExtractNativeSessionId) : null;
            HashSet hashSet = new HashSet(sessionManifestLookupSessionManifest != null ? sessionManifestLookupSessionManifest.getAttributes() : analyticsControllerImpl.getSessionAttributes());
            addCrashSessionDuration(hashSet, str, z, sessionManifestLookupSessionManifest);
            NativeCrashException nativeCrashException = new NativeCrashException(str);
            hashSet.add(new AnalyticsAttribute("platform", "native"));
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.NATIVE_CRASH, true));
            hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.NATIVE_EXCEPTION_MESSAGE_ATTRIBUTE, nativeCrashException.getNativeStackTrace().getExceptionMessage()));
            if (nativeCrashException.getNativeStackTrace().getCrashedThread() != null) {
                hashSet.add(new AnalyticsAttribute(AnalyticsAttribute.NATIVE_CRASHING_THREAD_ID_ATTRIBUTE, nativeCrashException.getNativeStackTrace().getCrashedThread().getThreadId()));
            }
            Crash nativeCrash = new NativeCrash(nativeCrashException, hashSet, analyticsControllerImpl.getEventManager().getQueuedEvents());
            if (CrashReporter.getInstance() != null) {
                CrashReporter.getInstance().storeAndReportCrash(nativeCrash, true);
                return true;
            }
            NativeReporting.log.error("Could not report native crash: CrashReporter is disabled.");
            return false;
        }

        public boolean onNativeException(String str) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_REPORTS_EXCEPTION);
            HashMap<String, Object> map = new HashMap<String, Object>() { // from class: com.newrelic.agent.android.ndk.NativeReporting.NativeReportListener.1
                {
                    put("platform", "native");
                    put(AnalyticsAttribute.UNHANDLED_NATIVE_EXCEPTION, Boolean.TRUE);
                }
            };
            NativeException nativeUnhandledException = new NativeUnhandledException(str);
            map.put(AnalyticsAttribute.NATIVE_THREADS_ATTRIBUTE, nativeUnhandledException.getNativeStackTrace().getThreads());
            map.put(AnalyticsAttribute.NATIVE_EXCEPTION_MESSAGE_ATTRIBUTE, nativeUnhandledException.getNativeStackTrace().getExceptionMessage());
            if (nativeUnhandledException.getNativeStackTrace().getCrashedThread() != null) {
                map.put(AnalyticsAttribute.NATIVE_CRASHING_THREAD_ID_ATTRIBUTE, Long.valueOf(nativeUnhandledException.getNativeStackTrace().getCrashedThread().getThreadId()));
            }
            if (AgentDataReporter.getInstance() != null) {
                return AgentDataController.sendAgentData(nativeUnhandledException, map);
            }
            NativeReporting.log.error("Could not report native exception: AgentDataReporter is disabled.");
            return false;
        }
    }

    public static class NativeUnhandledException extends NativeException {
        public NativeUnhandledException(String str) {
            super(str);
        }
    }

    public NativeReporting(Context context, AgentConfiguration agentConfiguration) {
        NativeReportListener nativeReportListener = new NativeReportListener();
        this.nativeReportListener = nativeReportListener;
        AtomicReference<AgentNDK> atomicReference = agentNdk;
        AgentNDK agentNDKBuild = new AgentNDK.Builder(context).withBuildId(Agent.getBuildId()).withANRMonitor(!agentConfiguration.getApplicationExitConfiguration().isEnabled()).withSessionId(agentConfiguration.getSessionID()).withReportListener(nativeReportListener).withLogger(AgentLogManager.getAgentLog()).build();
        while (!atomicReference.compareAndSet(null, agentNDKBuild) && atomicReference.get() == null) {
        }
    }

    public static void crashNow(String str) {
        if (isInitialized()) {
            agentNdk.get().crashNow(str);
        }
    }

    public static NativeReporting getInstance() {
        return instance.get();
    }

    public static NativeReporting initialize(Context context, AgentConfiguration agentConfiguration) {
        AtomicReference<NativeReporting> atomicReference = instance;
        NativeReporting nativeReporting = new NativeReporting(context, agentConfiguration);
        while (!atomicReference.compareAndSet(null, nativeReporting) && atomicReference.get() == null) {
        }
        Harvest.addHarvestListener(instance.get());
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_INIT);
        return instance.get();
    }

    public static boolean isInitialized() {
        if (instance.get() == null || agentNdk.get() == null) {
            return false;
        }
        AgentNDK.getInstance();
        return true;
    }

    public static boolean isRooted() {
        if (!isInitialized()) {
            return false;
        }
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_ROOTED_DEVICE);
        return AgentNDK.getInstance().isRooted();
    }

    public static void shutdown() {
        if (isInitialized()) {
            Harvest.removeHarvestListener(instance.get());
            instance.get().stop();
        }
        instance.set(null);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
        agentNdk.get().flushPendingReports();
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_REPORTS_FLUSH);
    }

    public void start() {
        if (!isInitialized()) {
            log.error("CrashReporter: Must first initialize native module.");
            return;
        }
        try {
            agentNdk.get().start();
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_START);
        } catch (Exception e2) {
            log.error(e2.toString());
        }
        boolean zIsRooted = isRooted();
        if (zIsRooted) {
            NewRelic.setAttribute(AnalyticsAttribute.NATIVE_ROOTED_DEVICE_ATTRIBUTE, zIsRooted);
        }
    }

    public void stop() {
        if (isInitialized()) {
            try {
                agentNdk.get().stop();
            } catch (Exception | LinkageError e2) {
                log.error(e2.toString());
            }
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_NDK_STOP);
            agentNdk.set(null);
        }
    }
}
