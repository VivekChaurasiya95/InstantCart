package com.newrelic.agent.android;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.compose.runtime.j0;
import com.google.gson.internal.c;
import com.newrelic.agent.android.aei.ApplicationExitMonitor;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.EventManager;
import com.newrelic.agent.android.api.common.TransactionData;
import com.newrelic.agent.android.api.v1.ConnectionEvent;
import com.newrelic.agent.android.api.v1.ConnectionListener;
import com.newrelic.agent.android.api.v1.DeviceForm;
import com.newrelic.agent.android.api.v2.TraceMachineInterface;
import com.newrelic.agent.android.background.ApplicationStateEvent;
import com.newrelic.agent.android.background.ApplicationStateListener;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.distributedtracing.UserActionFacade;
import com.newrelic.agent.android.distributedtracing.UserActionType;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.harvest.ApplicationInformation;
import com.newrelic.agent.android.harvest.ConnectInformation;
import com.newrelic.agent.android.harvest.DeviceInformation;
import com.newrelic.agent.android.harvest.EnvironmentInformation;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestData;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.harvest.MachineMeasurements;
import com.newrelic.agent.android.hybrid.FileJSErrorStore;
import com.newrelic.agent.android.instrumentation.MetricCategory;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.logging.AndroidAgentLog;
import com.newrelic.agent.android.logging.ForwardingAgentLog;
import com.newrelic.agent.android.logging.LogLevel;
import com.newrelic.agent.android.logging.LogReporting;
import com.newrelic.agent.android.logging.LogReportingConfiguration;
import com.newrelic.agent.android.measurement.MeasurementEngine;
import com.newrelic.agent.android.metric.Metric;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.metric.MetricUnit;
import com.newrelic.agent.android.ndk.NativeReporting;
import com.newrelic.agent.android.payload.FilePayloadStore;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.sample.MachineMeasurementConsumer;
import com.newrelic.agent.android.sample.Sampler;
import com.newrelic.agent.android.sessionReplay.SessionReplay;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayMode;
import com.newrelic.agent.android.sessionReplay.SessionReplayModeManager;
import com.newrelic.agent.android.sessioncontext.FileSessionContextStore;
import com.newrelic.agent.android.sessioncontext.SessionContextManager;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.stores.FileCrashStore;
import com.newrelic.agent.android.stores.FileEventStore;
import com.newrelic.agent.android.stores.FileOfflineSessionReplayStore;
import com.newrelic.agent.android.stores.FileSessionReplayStore;
import com.newrelic.agent.android.stores.SharedPrefsAnalyticsAttributeStore;
import com.newrelic.agent.android.tracing.Sample;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.ActivityLifecycleBackgroundListener;
import com.newrelic.agent.android.util.AndroidDecoder;
import com.newrelic.agent.android.util.AndroidEncoder;
import com.newrelic.agent.android.util.ComposeChecker;
import com.newrelic.agent.android.util.Connectivity;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Decoder;
import com.newrelic.agent.android.util.Encoder;
import com.newrelic.agent.android.util.KmpChecker;
import com.newrelic.agent.android.util.OfflineStorage;
import com.newrelic.agent.android.util.PersistentUUID;
import com.newrelic.agent.android.util.Reachability;
import com.newrelic.agent.android.util.UiBackgroundListener;
import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class AndroidAgentImpl implements AgentImpl, ConnectionListener, ApplicationStateListener, TraceMachineInterface, HarvestLifecycleAware {
    private static final String BUILD_ID_RESOURCE_NAME = "com_newrelic_android_buildId";
    private static Context savedContext;
    private final AgentConfiguration agentConfiguration;
    private ApplicationInformation applicationInformation;
    private final Context context;
    DeviceInformation deviceInformation;
    private MachineMeasurementConsumer machineMeasurementConsumer;
    private OfflineStorage offlineStorageInstance;
    private SavedState savedState;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static final Comparator<TransactionData> cmp = new j0(6);
    private final Lock lock = new ReentrantLock();
    private final Encoder encoder = new AndroidEncoder();
    private final Decoder decoder = new AndroidDecoder();

    /* JADX INFO: renamed from: com.newrelic.agent.android.AndroidAgentImpl$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$sessionReplay$SessionReplayMode;

        static {
            int[] iArr = new int[SessionReplayMode.values().length];
            $SwitchMap$com$newrelic$agent$android$sessionReplay$SessionReplayMode = iArr;
            try {
                iArr[SessionReplayMode.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$sessionReplay$SessionReplayMode[SessionReplayMode.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.newrelic.agent.android.util.UiBackgroundListener] */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.content.ComponentCallbacks] */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.app.Application$ActivityLifecycleCallbacks, com.newrelic.agent.android.util.ActivityLifecycleBackgroundListener] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.newrelic.agent.android.AgentConfiguration] */
    public AndroidAgentImpl(Context context, AgentConfiguration agentConfiguration) throws AgentInitializationException {
        ?? uiBackgroundListener;
        Context contextAppContext = appContext(context);
        this.context = contextAppContext;
        this.agentConfiguration = agentConfiguration;
        resolveBuildId(contextAppContext);
        this.savedState = new SavedState(contextAppContext);
        this.offlineStorageInstance = new OfflineStorage(context);
        if (isDisabled()) {
            throw new AgentInitializationException("This version of the agent has been disabled");
        }
        agentConfiguration.updateConfiguration(this.savedState.getHarvestConfiguration());
        initApplicationInformation();
        TraceMachine.setTraceMachineInterface(this);
        FileCrashStore fileCrashStore = new FileCrashStore(context, agentConfiguration);
        fileCrashStore.migrateFromSharedPrefs(context, FileCrashStore.LEGACY_PREFS_NAME);
        context.deleteSharedPreferences(FileCrashStore.LEGACY_PREFS_NAME);
        agentConfiguration.setCrashStore(fileCrashStore);
        agentConfiguration.setPayloadStore(new FilePayloadStore(context, agentConfiguration));
        context.deleteSharedPreferences("NRPayloadStore");
        agentConfiguration.setAnalyticsAttributeStore(new SharedPrefsAnalyticsAttributeStore(context));
        agentConfiguration.setEventStore(new FileEventStore(context, agentConfiguration));
        context.deleteSharedPreferences("NREventStore");
        agentConfiguration.setSessionReplayStore(new FileSessionReplayStore(context));
        context.deleteSharedPreferences("NRSessionReplayStore");
        agentConfiguration.setOfflineSessionReplayStore(new FileOfflineSessionReplayStore(context));
        agentConfiguration.setJsErrorStore(new FileJSErrorStore(context, agentConfiguration));
        context.deleteSharedPreferences("NRJSErrorStore");
        agentConfiguration.setSessionContextStore(new FileSessionContextStore(context, agentConfiguration));
        ApplicationStateMonitor.getInstance().addApplicationStateListener(this);
        if (Agent.getMonoInstrumentationFlag().equals("YES")) {
            boolean z = agentConfiguration.getApplicationFramework() == ApplicationFramework.Xamarin || agentConfiguration.getApplicationFramework() == ApplicationFramework.MAUI;
            uiBackgroundListener = new ActivityLifecycleBackgroundListener(z);
            try {
                if (context.getApplicationContext() instanceof Application) {
                    ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(uiBackgroundListener);
                    if (z) {
                        ApplicationStateMonitor.getInstance().activityStarted();
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            uiBackgroundListener = new UiBackgroundListener();
        }
        context.registerComponentCallbacks(uiBackgroundListener);
        setupSession();
    }

    public static void activateLoggingForSessionReplay() {
        Context context;
        LogReportingConfiguration logReportingConfiguration = AgentConfiguration.getInstance().getLogReportingConfiguration();
        if (!logReportingConfiguration.getLoggingEnabled() || logReportingConfiguration.getLogLevel() == LogLevel.NONE) {
            return;
        }
        if (!logReportingConfiguration.isSamplingOverridden()) {
            logReportingConfiguration.setSamplingOverride(true);
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_SAMPLING_OVERRIDE);
            log.debug("Sampling coordination: SR API activated, overriding log sampling");
        }
        if (LogReporting.isInitialized() || (context = savedContext) == null) {
            return;
        }
        startLogReporter(context, AgentConfiguration.getInstance());
    }

    private static Context appContext(Context context) {
        return !(context instanceof Application) ? context.getApplicationContext() : context;
    }

    private static void applyLoggingOverrideIfNeeded(SessionReplayMode sessionReplayMode, AgentConfiguration agentConfiguration) {
        if (sessionReplayMode == SessionReplayMode.FULL) {
            LogReportingConfiguration logReportingConfiguration = agentConfiguration.getLogReportingConfiguration();
            if (logReportingConfiguration.getLogLevel() != LogLevel.NONE) {
                logReportingConfiguration.setSamplingOverride(true);
                StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_SAMPLING_OVERRIDE);
                log.debug("Sampling coordination: SR FULL mode active, overriding log sampling");
            }
        }
    }

    private void clearExistingData() {
        try {
            if (Harvest.getInstance() != null && Harvest.getInstance().getHarvestData() != null) {
                Harvest.getInstance().getHarvestData().reset();
            }
            TraceMachine.clearActivityHistory();
            new MeasurementEngine().clear();
        } catch (Exception e2) {
            log.error("There is an error while clean data during shutdown process: " + e2.getLocalizedMessage());
        }
    }

    private static SessionReplayMode determineRecordingMode(SessionReplayConfiguration sessionReplayConfiguration) {
        if (sessionReplayConfiguration.isSampled()) {
            return SessionReplayMode.FULL;
        }
        return sessionReplayConfiguration.isErrorSampled() ? SessionReplayMode.ERROR : SessionReplayMode.OFF;
    }

    private static DeviceForm deviceForm(Context context) {
        int i2 = context.getResources().getConfiguration().screenLayout & 15;
        if (i2 == 1) {
            return DeviceForm.SMALL;
        }
        if (i2 == 2) {
            return DeviceForm.NORMAL;
        }
        if (i2 != 3) {
            return i2 > 3 ? DeviceForm.XLARGE : DeviceForm.UNKNOWN;
        }
        return DeviceForm.LARGE;
    }

    private String getUnhandledExceptionHandlerName() {
        try {
            return Thread.getDefaultUncaughtExceptionHandler().getClass().getName();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    private long getVersionCode(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return 0L;
        }
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    public static void init(Context context, AgentConfiguration agentConfiguration) {
        try {
            Agent.setImpl(new AndroidAgentImpl(context, agentConfiguration));
            Agent.start();
        } catch (AgentInitializationException e2) {
            log.error("Failed to initialize the agent: " + e2);
        }
    }

    private static void initializeFeaturesWithCoordination(Context context, AgentConfiguration agentConfiguration) {
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        SessionReplayConfiguration.reseed();
        SessionReplayMode sessionReplayModeDetermineRecordingMode = sessionReplayConfiguration.isEnabled() ? determineRecordingMode(sessionReplayConfiguration) : SessionReplayMode.OFF;
        if (agentConfiguration.getLogReportingConfiguration().getLoggingEnabled()) {
            applyLoggingOverrideIfNeeded(sessionReplayModeDetermineRecordingMode, agentConfiguration);
            startLogReporter(context, agentConfiguration);
        }
        startSessionReplayRecorderWithMode(context, agentConfiguration, sessionReplayConfiguration, sessionReplayModeDetermineRecordingMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(TransactionData transactionData, TransactionData transactionData2) {
        if (transactionData.getTimestamp() > transactionData2.getTimestamp()) {
            return -1;
        }
        return transactionData.getTimestamp() < transactionData2.getTimestamp() ? 1 : 0;
    }

    public static boolean pauseReplay() {
        if (!SessionReplay.isReplayRecording()) {
            return false;
        }
        SessionReplay.pauseReplay();
        return true;
    }

    private static void reconcileLoggingOverride(SessionReplayMode sessionReplayMode, AgentConfiguration agentConfiguration) {
        LogReportingConfiguration logReportingConfiguration = agentConfiguration.getLogReportingConfiguration();
        if (sessionReplayMode == SessionReplayMode.FULL) {
            applyLoggingOverrideIfNeeded(sessionReplayMode, agentConfiguration);
        } else if (logReportingConfiguration.isSamplingOverridden()) {
            logReportingConfiguration.setSamplingOverride(false);
            log.debug("Sampling coordination: SR no longer FULL after reseed, clearing log sampling override");
        }
    }

    public static boolean recordReplay() {
        SessionReplayMode currentMode = SessionReplay.getCurrentMode();
        if (currentMode != null && currentMode != SessionReplayMode.OFF) {
            int i2 = AnonymousClass2.$SwitchMap$com$newrelic$agent$android$sessionReplay$SessionReplayMode[currentMode.ordinal()];
            if (i2 == 1) {
                log.debug("recordReplay: Already recording in FULL mode");
                activateLoggingForSessionReplay();
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            if (!SessionReplay.switchModeOnError()) {
                log.warn("recordReplay: Failed to transition from ERROR to FULL mode");
                return false;
            }
            AnalyticsControllerImpl.getInstance().setAttribute(AnalyticsAttribute.SESSION_REPLAY_ENABLED, true);
            activateLoggingForSessionReplay();
            log.info("recordReplay: Transitioned from ERROR to FULL mode");
            return true;
        }
        AgentLog agentLog = log;
        agentLog.debug("recordReplay: Initializing SessionReplay in FULL mode");
        try {
            SessionReplayModeManager sessionReplayModeManager = SessionReplayModeManager.getInstance();
            SessionReplayMode sessionReplayMode = SessionReplayMode.FULL;
            sessionReplayModeManager.transitionTo(sessionReplayMode, "APIRecordReplay");
            SessionReplay.initSessionReplay(sessionReplayMode);
            AnalyticsControllerImpl.getInstance().setAttribute(AnalyticsAttribute.SESSION_REPLAY_ENABLED, true);
            activateLoggingForSessionReplay();
            agentLog.info("recordReplay: SessionReplay initialized in FULL mode");
            return true;
        } catch (Exception e2) {
            log.error("recordReplay: Failed to initialize SessionReplay: " + e2.getMessage(), e2);
            return false;
        }
    }

    private static void resolveBuildId(Context context) {
        String string;
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(BUILD_ID_RESOURCE_NAME, "string", context.getPackageName());
            if (identifier == 0 || (string = resources.getString(identifier)) == null || string.isEmpty()) {
                return;
            }
            Agent.setBuildId(string);
        } catch (Exception e2) {
            log.debug("AndroidAgentImpl.resolveBuildId(): unable to resolve build ID resource: " + e2);
        }
    }

    private static void startLogReporter(Context context, AgentConfiguration agentConfiguration) {
        LogReportingConfiguration logReportingConfiguration = agentConfiguration.getLogReportingConfiguration();
        LogReportingConfiguration.reseed();
        if (logReportingConfiguration.isSampled()) {
            try {
                LogReporting.initialize(context.getCacheDir(), agentConfiguration);
            } catch (IOException e2) {
                AgentLogManager.getAgentLog().error("Log reporting failed to initialize: " + e2);
            }
            if (logReportingConfiguration.getLogLevel().ordinal() >= LogLevel.DEBUG.ordinal()) {
                AgentLogManager.setAgentLog(new ForwardingAgentLog(new AndroidAgentLog()));
                log.warn("Agent log data will be forwarded with remote logs.");
            }
        }
    }

    private static void startSessionReplayRecorder(Context context, AgentConfiguration agentConfiguration) {
        SessionReplayConfiguration.reseed();
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        startSessionReplayRecorderWithMode(context, agentConfiguration, sessionReplayConfiguration, sessionReplayConfiguration.isEnabled() ? determineRecordingMode(sessionReplayConfiguration) : SessionReplayMode.OFF);
    }

    private static void startSessionReplayRecorderWithMode(Context context, AgentConfiguration agentConfiguration, SessionReplayConfiguration sessionReplayConfiguration, SessionReplayMode sessionReplayMode) {
        if (!sessionReplayConfiguration.isEnabled()) {
            AnalyticsControllerImpl.getInstance().removeAttribute(AnalyticsAttribute.SESSION_REPLAY_ENABLED);
            return;
        }
        sessionReplayConfiguration.processCustomMaskingRules();
        AnalyticsControllerImpl.getInstance().setAttribute(AnalyticsAttribute.SESSION_REPLAY_ENABLED, true);
        SessionReplay.initialize((Application) context.getApplicationContext(), new Handler(Looper.getMainLooper()), agentConfiguration, sessionReplayMode);
        if (sessionReplayMode != SessionReplayMode.OFF) {
            SessionReplay.initSessionReplay(sessionReplayMode);
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    @Deprecated
    public void addTransactionData(TransactionData transactionData) {
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationBackgrounded(ApplicationStateEvent applicationStateEvent) {
        log.info("AndroidAgentImpl: application backgrounded");
        stop();
        if (FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting)) {
            start();
            if (this.agentConfiguration.getLogReportingConfiguration().getLoggingEnabled()) {
                startLogReporter(this.context, this.agentConfiguration);
            }
            AnalyticsControllerImpl.getInstance().addAttributeUnchecked(new AnalyticsAttribute(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, true), false);
        }
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
        log.info("AndroidAgentImpl: application foregrounded");
        if (FeatureFlag.featureEnabled(FeatureFlag.BackgroundReporting) && NewRelic.isStarted()) {
            stop();
        }
        if (NewRelic.isShutdown) {
            return;
        }
        start();
        AnalyticsControllerImpl.getInstance().removeAttribute(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
    }

    @Override // com.newrelic.agent.android.api.v1.ConnectionListener
    @Deprecated
    public void connected(ConnectionEvent connectionEvent) {
        log.error("AndroidAgentImpl: connected ");
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public void disable() {
        log.warn("PERMANENTLY DISABLING AGENT v" + Agent.getVersion());
        try {
            this.savedState.saveDisabledVersion(Agent.getVersion());
            try {
                stop(false);
            } finally {
                Agent.setImpl(NullAgentImpl.instance);
            }
        } catch (Throwable th) {
            try {
                stop(false);
                throw th;
            } finally {
                Agent.setImpl(NullAgentImpl.instance);
            }
        }
    }

    @Override // com.newrelic.agent.android.api.v1.ConnectionListener
    @Deprecated
    public void disconnected(ConnectionEvent connectionEvent) {
        this.savedState.clear();
    }

    public void finalizeSession() {
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public Map<String, String> getAllOfflineData() {
        return this.offlineStorageInstance.getAllOfflineData();
    }

    @Override // com.newrelic.agent.android.AgentImpl
    @Deprecated
    public List<TransactionData> getAndClearTransactionData() {
        return null;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public ApplicationInformation getApplicationInformation() {
        return this.applicationInformation;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public String getCrossProcessId() {
        this.lock.lock();
        try {
            return this.savedState.getCrossProcessId();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public int getCurrentProcessId() {
        return Process.myPid();
    }

    @Override // com.newrelic.agent.android.api.v2.TraceMachineInterface
    public long getCurrentThreadId() {
        return Thread.currentThread().getId();
    }

    @Override // com.newrelic.agent.android.api.v2.TraceMachineInterface
    public String getCurrentThreadName() {
        return Thread.currentThread().getName();
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public Decoder getDecoder() {
        return this.decoder;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public DeviceInformation getDeviceInformation() {
        if (this.deviceInformation == null) {
            DeviceInformation deviceInformation = new DeviceInformation();
            deviceInformation.setOsName(LoggingConstants.THREE_DS_ANDROID);
            deviceInformation.setOsVersion(Build.VERSION.RELEASE);
            deviceInformation.setOsBuild(Build.VERSION.INCREMENTAL);
            deviceInformation.setModel(Build.MODEL);
            deviceInformation.setAgentName(Constants.INSTRUMENTATION_ANDROID_NAME);
            deviceInformation.setAgentVersion(Agent.getVersion());
            deviceInformation.setManufacturer(Build.MANUFACTURER);
            deviceInformation.setDeviceId(getUUID());
            deviceInformation.setArchitecture(System.getProperty("os.arch"));
            deviceInformation.setRunTime(System.getProperty("java.vm.version"));
            deviceInformation.setSize(deviceForm(this.context).name().toLowerCase(Locale.getDefault()));
            deviceInformation.setApplicationFramework(this.agentConfiguration.getApplicationFramework());
            deviceInformation.setApplicationFrameworkVersion(this.agentConfiguration.getApplicationFrameworkVersion());
            this.deviceInformation = deviceInformation;
        }
        return this.deviceInformation;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public Encoder getEncoder() {
        return this.encoder;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public EnvironmentInformation getEnvironmentInformation() {
        EnvironmentInformation environmentInformation = new EnvironmentInformation();
        final ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        long[] jArr = new long[2];
        try {
            try {
                StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
                StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
                jArr[0] = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                long availableBlocksLong = statFs2.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                jArr[1] = availableBlocksLong;
                if (jArr[0] < 0) {
                    jArr[0] = 0;
                }
                if (availableBlocksLong < 0) {
                    jArr[1] = 0;
                }
            } catch (Exception e2) {
                AgentHealth.noticeException(e2);
                if (jArr[0] < 0) {
                    jArr[0] = 0;
                }
                if (jArr[1] < 0) {
                    jArr[1] = 0;
                }
            }
            environmentInformation.setDiskAvailable(jArr);
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable<Sample>() { // from class: com.newrelic.agent.android.AndroidAgentImpl.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Sample call() throws Exception {
                    return Sampler.sampleMemory(activityManager);
                }
            });
            try {
                try {
                    Sample sample = (Sample) futureSubmit.get(100L, TimeUnit.MILLISECONDS);
                    if (sample == null || sample.getSampleValue() == null) {
                        environmentInformation.setMemoryUsage(0L);
                    } else {
                        environmentInformation.setMemoryUsage(sample.getSampleValue().asLong().longValue());
                    }
                } catch (TimeoutException unused) {
                    log.warn("Timed out while sampling memory, returning 0.");
                    futureSubmit.cancel(true);
                    environmentInformation.setMemoryUsage(0L);
                } catch (Exception e3) {
                    log.error("Exception while sampling memory", e3);
                    AgentHealth.noticeException(e3);
                    environmentInformation.setMemoryUsage(0L);
                }
                executorServiceNewSingleThreadExecutor.shutdownNow();
                environmentInformation.setOrientation(this.context.getResources().getConfiguration().orientation);
                environmentInformation.setNetworkStatus(getNetworkCarrier());
                environmentInformation.setNetworkWanType(getNetworkWanType());
                return environmentInformation;
            } catch (Throwable th) {
                executorServiceNewSingleThreadExecutor.shutdownNow();
                throw th;
            }
        } catch (Throwable th2) {
            if (jArr[0] < 0) {
                jArr[0] = 0;
            }
            if (jArr[1] < 0) {
                jArr[1] = 0;
            }
            environmentInformation.setDiskAvailable(jArr);
            throw th2;
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public String getNetworkCarrier() {
        return Connectivity.carrierNameFromContext(this.context);
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public String getNetworkWanType() {
        return Connectivity.wanType(this.context);
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public int getResponseBodyLimit() {
        this.lock.lock();
        try {
            return this.savedState.getHarvestConfiguration().getResponse_body_limit();
        } finally {
            this.lock.unlock();
        }
    }

    public SavedState getSavedState() {
        return this.savedState;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public long getSessionDurationMillis() {
        return Harvest.getMillisSinceStart();
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public int getStackTraceLimit() {
        this.lock.lock();
        try {
            return this.savedState.getStackTraceLimit();
        } finally {
            this.lock.unlock();
        }
    }

    public String getUUID() {
        String deviceId = this.savedState.getConnectInformation().getDeviceInformation().getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            deviceId = new PersistentUUID(this.context).getPersistentUUID();
            this.savedState.saveDeviceId(deviceId);
            StatsEngine.get().inc(MetricNames.METRIC_UUID_CREATED);
        }
        String deviceID = this.agentConfiguration.getDeviceID();
        if (deviceID == null) {
            return deviceId;
        }
        StatsEngine.get().inc(MetricNames.METRIC_UUID_OVERRIDDEN);
        return deviceID;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public boolean hasReachableNetworkConnection(String str) {
        return Reachability.hasReachableNetworkConnection(this.context, str);
    }

    public void initApplicationInformation() throws AgentInitializationException {
        String string;
        String str;
        if (this.applicationInformation != null) {
            log.debug("attempted to reinitialize ApplicationInformation.");
            return;
        }
        String packageName = this.context.getPackageName();
        PackageManager packageManager = this.context.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            String customApplicationVersion = this.agentConfiguration.getCustomApplicationVersion();
            if (TextUtils.isEmpty(customApplicationVersion)) {
                if (packageInfo == null || (str = packageInfo.versionName) == null || str.isEmpty()) {
                    throw new AgentInitializationException("Your app doesn't appear to have a version defined. Ensure you have defined 'versionName' in your manifest.");
                }
                customApplicationVersion = packageInfo.versionName;
            }
            log.debug("Using application version " + customApplicationVersion);
            try {
                string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            } catch (PackageManager.NameNotFoundException | SecurityException e2) {
                log.warn(e2.toString());
                string = packageName;
            }
            AgentLog agentLog = log;
            agentLog.debug("Using application name " + string);
            String customBuildIdentifier = this.agentConfiguration.getCustomBuildIdentifier();
            if (TextUtils.isEmpty(customBuildIdentifier)) {
                customBuildIdentifier = "";
                if (packageInfo != null) {
                    customBuildIdentifier = w.i(getVersionCode(packageInfo), "", new StringBuilder());
                } else {
                    agentLog.warn("Your app doesn't appear to have a version code defined. Ensure you have defined 'versionCode' in your manifest.");
                }
            }
            agentLog.debug("Using build " + customBuildIdentifier);
            ApplicationInformation applicationInformation = new ApplicationInformation(string, customApplicationVersion, packageName, customBuildIdentifier);
            this.applicationInformation = applicationInformation;
            applicationInformation.setVersionCode((int) getVersionCode(packageInfo));
        } catch (PackageManager.NameNotFoundException e3) {
            throw new AgentInitializationException("Could not determine package version: " + e3.getMessage());
        }
    }

    public void initialize() {
        setupSession();
        AnalyticsControllerImpl.initialize(this.agentConfiguration, this);
        Harvest.addHarvestListener(this.savedState);
        Harvest.initialize(this.agentConfiguration);
        Harvest.setHarvestConfiguration(this.savedState.getHarvestConfiguration());
        Harvest.setHarvestConnectInformation(this.savedState.getConnectInformation());
        Harvest.addHarvestListener(this);
        savedContext = this.context.getApplicationContext();
        initializeFeaturesWithCoordination(this.context, this.agentConfiguration);
        Measurements.initialize();
        AgentLog agentLog = log;
        agentLog.info(MessageFormat.format("New Relic Agent v{0}", Agent.getVersion()));
        agentLog.verbose(MessageFormat.format("Application token: {0}", this.agentConfiguration.getApplicationToken()));
        MachineMeasurementConsumer machineMeasurementConsumer = new MachineMeasurementConsumer();
        this.machineMeasurementConsumer = machineMeasurementConsumer;
        Measurements.addMeasurementConsumer(machineMeasurementConsumer);
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_UNCAUGHT_HANDLER.replace(MetricNames.TAG_NAME, getUnhandledExceptionHandlerName()));
        PayloadController.initialize(this.agentConfiguration);
        SessionContextManager.initialize();
        Sampler.init(this.context);
        Reachability.init(this.context);
        if (isInstantApp()) {
            agentLog.info("This appears to be an Instant App");
            AnalyticsControllerImpl.getInstance().addAttributeUnchecked(new AnalyticsAttribute(AnalyticsAttribute.INSTANT_APP_ATTRIBUTE, true), false);
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.NativeReporting)) {
            try {
                NativeReporting.initialize(this.context, this.agentConfiguration);
            } catch (NoClassDefFoundError unused) {
                AgentLog agentLog2 = log;
                agentLog2.error("NativeReporting feature is enabled, but agent-ndk was not found (probably missing as a dependency).");
                agentLog2.error("Native reporting will not be enabled");
            }
        }
        if (KmpChecker.isKmpUsed()) {
            log.debug("KMP detected.");
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_HYBRID_PLATFORM_KMP);
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public boolean isDisabled() {
        return Agent.getVersion().equals(this.savedState.getDisabledVersion());
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public boolean isInstantApp() {
        return InstantApps.isInstantApp(this.context);
    }

    @Override // com.newrelic.agent.android.api.v2.TraceMachineInterface
    public boolean isUIThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // com.newrelic.agent.android.AgentImpl
    @Deprecated
    public void mergeTransactionData(List<TransactionData> list) {
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConfigurationChanged() {
        this.agentConfiguration.updateConfiguration(this.savedState.getHarvestConfiguration());
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
        if (FeatureFlag.featureEnabled(FeatureFlag.ApplicationExitReporting)) {
            if (this.agentConfiguration.getApplicationExitConfiguration().isEnabled()) {
                new ApplicationExitMonitor(this.context).harvestApplicationExitInfo();
            } else {
                new ApplicationExitMonitor(this.context).resetSessionMap();
                log.debug("ApplicationExitReporting feature is enabled locally, but disabled in remote configuration.");
            }
        }
        if (this.agentConfiguration.getSessionReplayConfiguration().isSessionReplayEnabled()) {
            startSessionReplayRecorder(this.context, this.agentConfiguration);
            SessionReplay.recoverOrphans();
            reconcileLoggingOverride(SessionReplay.getCurrentMode(), this.agentConfiguration);
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.LogReporting) && LogReporting.isRemoteLoggingEnabled() && !LogReporting.isInitialized()) {
            startLogReporter(this.context, this.agentConfiguration);
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_SAMPLED + this.agentConfiguration.getLogReportingConfiguration().isSampled());
        }
        this.agentConfiguration.updateConfiguration(this.savedState.getHarvestConfiguration());
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onSessionRestarted() {
        SessionReplay.deInitialize();
        if (LogReporting.isRemoteLoggingEnabled()) {
            LogReporting.shutdown();
        }
        this.agentConfiguration.getLogReportingConfiguration().setSamplingOverride(false);
        Context context = savedContext;
        if (context != null) {
            initializeFeaturesWithCoordination(context, this.agentConfiguration);
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public void persistHarvestDataToDisk(String str) {
        this.offlineStorageInstance.persistHarvestDataToDisk(str);
    }

    @Deprecated
    public void setLocation(Location location) {
        List<Address> fromLocation;
        Address address;
        if (location == null) {
            c.t("Location must not be null.");
            return;
        }
        try {
            fromLocation = new Geocoder(this.context).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
        } catch (IOException e2) {
            log.error("Unable to geocode location: " + e2);
            fromLocation = null;
        }
        if (fromLocation == null || fromLocation.isEmpty() || (address = fromLocation.get(0)) == null) {
            return;
        }
        String countryCode = address.getCountryCode();
        String adminArea = address.getAdminArea();
        if (countryCode == null || adminArea == null) {
            return;
        }
        setLocation(countryCode, adminArea);
    }

    public void setSavedState(SavedState savedState) {
        this.savedState = savedState;
    }

    public void setupSession() {
        TraceMachine.clearActivityHistory();
        this.agentConfiguration.provideSessionId();
        this.agentConfiguration.getLogReportingConfiguration().setSamplingOverride(false);
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public void start() {
        if (isDisabled()) {
            stop(false);
            return;
        }
        initialize();
        Harvest.start();
        if (FeatureFlag.featureEnabled(FeatureFlag.NativeReporting)) {
            try {
                if (NativeReporting.isInitialized()) {
                    NativeReporting.getInstance().start();
                }
            } catch (NoClassDefFoundError unused) {
                log.error("Native reporting is not enabled");
            }
        }
        UserActionFacade.getInstance().recordUserAction(UserActionType.AppLaunch);
        if (ComposeChecker.isComposeUsed(this.context)) {
            StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_MOBILE_ANDROID_JETPACK_COMPOSE);
        }
    }

    public void stop(boolean z) {
        UserActionFacade.getInstance().recordUserAction(UserActionType.AppBackground);
        finalizeSession();
        Sampler.shutdown();
        TraceMachine.haltTracing();
        EventManager eventManager = AnalyticsControllerImpl.getInstance().getEventManager();
        if (!NewRelic.isShutdown) {
            int eventsRecorded = eventManager.getEventsRecorded();
            int eventsEjected = eventManager.getEventsEjected();
            String strName = MetricCategory.NONE.name();
            double d2 = eventsEjected;
            MetricUnit metricUnit = MetricUnit.OPERATIONS;
            Measurements.addCustomMetric(MetricNames.SUPPORTABILITY_EVENT_RECORDED, strName, eventsRecorded, d2, d2, metricUnit, metricUnit);
        }
        if (z) {
            if (isUIThread()) {
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_HARVEST_ON_MAIN_THREAD);
            }
            try {
                if (NewRelic.isStarted() && NewRelic.isShutdown) {
                    clearExistingData();
                    HarvestData harvestData = Harvest.getInstance().getHarvestData();
                    if (harvestData != null && harvestData.getMetrics() != null) {
                        MachineMeasurements metrics = Harvest.getInstance().getHarvestData().getMetrics();
                        Iterator<Map.Entry<String, Metric>> it = StatsEngine.notice().getStatsMap().entrySet().iterator();
                        while (it.hasNext()) {
                            metrics.addMetric(it.next().getValue());
                        }
                    }
                }
            } catch (Exception e2) {
                log.error("There is an error during shutdown process: " + e2.getLocalizedMessage());
            }
            Harvest.harvestNow(true, true);
            HarvestData harvestData2 = Harvest.getInstance().getHarvestData();
            AgentLog agentLog = log;
            agentLog.debug("EventManager: recorded[" + eventManager.getEventsRecorded() + "] ejected[" + eventManager.getEventsEjected() + "]");
            if (harvestData2 != null && harvestData2.isValid()) {
                Collection<AnalyticsEvent> analyticsEvents = harvestData2.getAnalyticsEvents();
                if (!analyticsEvents.isEmpty()) {
                    agentLog.warn("Agent stopped with " + analyticsEvents.size() + " events dropped from failed harvest.");
                }
                if (eventManager.size() > 0) {
                    agentLog.warn("Agent stopped with " + eventManager.size() + " events left in event pool.");
                }
            }
        }
        if (FeatureFlag.featureEnabled(FeatureFlag.NativeReporting)) {
            try {
                NativeReporting.shutdown();
            } catch (NoClassDefFoundError unused) {
            }
        }
        AnalyticsControllerImpl.shutdown();
        TraceMachine.clearActivityHistory();
        Harvest.shutdown();
        Measurements.shutdown();
        PayloadController.shutdown();
        SessionReplay.deInitialize();
        if (LogReporting.isRemoteLoggingEnabled()) {
            LogReporting.shutdown();
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public boolean updateSavedConnectInformation() {
        ConnectInformation connectInformation = this.savedState.getConnectInformation();
        ConnectInformation connectInformation2 = new ConnectInformation(getApplicationInformation(), getDeviceInformation());
        if (connectInformation2.equals(connectInformation) && this.savedState.hasConnectionToken(this.agentConfiguration.getApplicationToken())) {
            return false;
        }
        if (connectInformation2.getApplicationInformation().isAppUpgrade(connectInformation.getApplicationInformation())) {
            StatsEngine.get().inc(MetricNames.MOBILE_APP_UPGRADE);
            AnalyticsControllerImpl.getInstance().addAttributeUnchecked(new AnalyticsAttribute(AnalyticsAttribute.APP_UPGRADE_ATTRIBUTE, connectInformation.getApplicationInformation().getAppVersion()), false);
        }
        this.savedState.clear();
        this.savedState.saveConnectInformation(connectInformation2);
        this.savedState.saveConnectionToken(this.agentConfiguration.getApplicationToken());
        return true;
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public void setLocation(String str, String str2) {
        if (str == null || str2 == null) {
            c.t("Country code and administrative region are required.");
        }
    }

    @Override // com.newrelic.agent.android.AgentImpl
    public void stop() {
        stop(true);
    }
}
