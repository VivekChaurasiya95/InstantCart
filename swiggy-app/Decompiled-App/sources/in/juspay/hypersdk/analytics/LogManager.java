package in.juspay.hypersdk.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import androidx.work.impl.model.p;
import com.appsflyer.AppsFlyerProperties;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.airborne.services.Workspace;
import in.juspay.hyper.core.ExecutorManager;
import in.juspay.hypersdk.services.SdkConfigService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u0000 =2\u00020\u0001:\u0002=>B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u001a\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\nJ\u001a\u0010(\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\nJ\u001a\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010-\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010.\u001a\u00020*H\u0007J\u0006\u0010/\u001a\u00020*J\u000e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0010J\u001a\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u00052\b\u00104\u001a\u0004\u0018\u00010\nJ\u0010\u00105\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u00010\u0005J\b\u00107\u001a\u00020*H\u0002J\u0006\u00108\u001a\u00020*J\u000e\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020\u0010J\b\u0010;\u001a\u00020*H\u0002J\u0006\u0010<\u001a\u00020*R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012 \u001b*\b\u0018\u00010\u0019R\u00020\u001a0\u0019R\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lin/juspay/hypersdk/analytics/LogManager;", "", "workspace", "Lin/juspay/airborne/services/Workspace;", "sdkConfig", "Lorg/json/JSONObject;", "tenantLogsEndpoints", "(Lin/juspay/airborne/services/Workspace;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "channelNames", "", "", "getChannelNames", "()[Ljava/lang/String;", "channelNamesExp", "getChannelNamesExp", "classicEnabled", "", "experimentalEnabled", "logConfig", "Lin/juspay/hypersdk/analytics/LogConfig;", "logMode", "Lin/juspay/hypersdk/analytics/LogManager$LogMode;", "logPushTimer", "Ljava/util/Timer;", "logPushTimerTask", "Lin/juspay/hypersdk/analytics/LogPusher$LogPushTimerTask;", "Lin/juspay/hypersdk/analytics/LogPusher;", "kotlin.jvm.PlatformType", "logPusher", "logPusherExp", "Lin/juspay/hypersdk/analytics/LogPusherExp;", "logPusherNumCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "logSessioniser", "Lin/juspay/hypersdk/analytics/LogSessioniser;", "logSessioniserExp", "Lin/juspay/hypersdk/analytics/LogSessioniserExp;", "addChannel", "jsonObj", AppsFlyerProperties.CHANNEL, "addChannelExp", "addLogLine", "", "sessionId", "log", "addLogsToPersistedQueue", "flushLogPush", APIConstants.INITIAILIZE, "setEndPointSandbox", "b", "setHeaders", "headers", "channelName", "setLogHeaderValues", "logHeaderValues", "startLogPusherTimer", "startPushExp", "startPushTasks", "canPushExp", "stopLogPusherOnTerminate", "stopPushTasks", "Companion", "LogMode", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ConcurrentHashMap<String, LogManager> GLOBAL_LOG_MANAGER_MAP = new ConcurrentHashMap<>();

    @NotNull
    private static final AtomicBoolean INIT_STATE = new AtomicBoolean(false);
    private final boolean classicEnabled;
    private final boolean experimentalEnabled;

    @NotNull
    public final LogConfig logConfig;

    @NotNull
    private final LogMode logMode;
    private Timer logPushTimer;
    private LogPusher.LogPushTimerTask logPushTimerTask;

    @NotNull
    public final LogPusher logPusher;

    @NotNull
    private final LogPusherExp logPusherExp;

    @NotNull
    private final AtomicInteger logPusherNumCounter;

    @NotNull
    public final LogSessioniser logSessioniser;

    @NotNull
    private final LogSessioniserExp logSessioniserExp;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/juspay/hypersdk/analytics/LogManager$LogMode;", "", "(Ljava/lang/String;I)V", "JSON_ARRAY", "BYTE_D_JSON", "BOTH", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum LogMode {
        JSON_ARRAY,
        BYTE_D_JSON,
        BOTH
    }

    private LogManager(Workspace workspace, JSONObject jSONObject, JSONObject jSONObject2) {
        LogConfig logConfig = new LogConfig(jSONObject, jSONObject2);
        this.logConfig = logConfig;
        LogPusher logPusher = new LogPusher(workspace, logConfig);
        this.logPusher = logPusher;
        this.logSessioniser = new LogSessioniser(workspace, logConfig, logPusher);
        LogPusherExp logPusherExp = new LogPusherExp(workspace, logConfig);
        this.logPusherExp = logPusherExp;
        this.logSessioniserExp = new LogSessioniserExp(workspace, logConfig, logPusherExp);
        this.logPusherNumCounter = new AtomicInteger(0);
        this.logPushTimerTask = logPusher.createPusherTask();
        LogMode logMode = INSTANCE.getLogMode(jSONObject);
        this.logMode = logMode;
        this.classicEnabled = logMode == LogMode.JSON_ARRAY || logMode == LogMode.BOTH;
        this.experimentalEnabled = logMode == LogMode.BYTE_D_JSON || logMode == LogMode.BOTH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(LogManager logManager) {
        logManager.getClass();
        logManager.logSessioniser.clearBacklog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1(LogManager logManager) {
        logManager.getClass();
        logManager.logPusherExp.clearBacklog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2(LogManager logManager) {
        logManager.getClass();
        logManager.logPusher.loadSavedChannels();
    }

    @NotNull
    public static final LogManager registerWorkspace(@NotNull Context context, @NotNull Workspace workspace, @NotNull JSONObject jSONObject, JSONObject jSONObject2, @NotNull SdkConfigService sdkConfigService) {
        return INSTANCE.registerWorkspace(context, workspace, jSONObject, jSONObject2, sdkConfigService);
    }

    private final void startLogPusherTimer() {
        ExecutorManager.runOnLogsPool(new a(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLogPusherTimer$lambda$4(LogManager logManager) {
        logManager.getClass();
        if (logManager.logConfig.shouldPush) {
            try {
                logManager.logPusher.setPushState(true);
                logManager.logSessioniser.startLogSessioniser();
                Timer timer = new Timer();
                logManager.logPushTimer = timer;
                LogPusher.LogPushTimerTask logPushTimerTask = logManager.logPushTimerTask;
                long j2 = logManager.logConfig.logPostInterval;
                timer.scheduleAtFixedRate(logPushTimerTask, j2, j2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPushTasks$lambda$3(LogManager logManager, boolean z) {
        logManager.getClass();
        logManager.logSessioniserExp.startLogSessioniser();
        if (z) {
            logManager.logSessioniserExp.startPushing();
        }
    }

    private final void stopLogPusherOnTerminate() {
        ExecutorManager.runOnLogsPool(new a(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopLogPusherOnTerminate$lambda$5(LogManager logManager) {
        logManager.getClass();
        if (logManager.logConfig.shouldPush) {
            try {
                logManager.logSessioniser.stopLogSessioniserOnTerminate();
                Timer timer = logManager.logPushTimer;
                if (timer != null) {
                    timer.cancel();
                }
                LogPusher.LogPushTimerTask logPushTimerTaskCreatePusherTask = logManager.logPusher.createPusherTask();
                logManager.logPushTimerTask = logPushTimerTaskCreatePusherTask;
                logPushTimerTaskCreatePusherTask.run();
                logManager.logPusher.setPushState(false);
            } catch (Exception unused) {
            }
        }
    }

    public final boolean addChannel(String jsonObj, String channel) {
        if (this.classicEnabled) {
            return this.logPusher.addChannelFromJS(jsonObj, channel);
        }
        return false;
    }

    public final boolean addChannelExp(String jsonObj, String channel) {
        if (this.experimentalEnabled) {
            return this.logPusherExp.addChannelFromJS(jsonObj, channel);
        }
        return false;
    }

    public final void addLogLine(String sessionId, JSONObject log) {
        if (this.classicEnabled) {
            this.logSessioniser.addLogLine(sessionId, log);
        }
        if (this.experimentalEnabled) {
            this.logSessioniserExp.addLogLine(log);
        }
    }

    public final void addLogsToPersistedQueue(JSONObject log) {
        if (this.classicEnabled) {
            this.logPusher.addLogsToPersistedQueue(log);
        }
        if (this.experimentalEnabled) {
            this.logPusherExp.addLogsToPersistedQueue(log);
        }
    }

    /* JADX INFO: renamed from: experimentalEnabled, reason: from getter */
    public final boolean getExperimentalEnabled() {
        return this.experimentalEnabled;
    }

    @Keep
    public final void flushLogPush() {
        if (this.classicEnabled) {
            this.logSessioniser.pushLogsToPusher();
            LogPusher.LogPushTimerTask logPushTimerTask = this.logPushTimerTask;
            if (logPushTimerTask != null) {
                logPushTimerTask.pushAllLogs();
            }
        }
        if (this.experimentalEnabled) {
            this.logPusherExp.pushAllLogs();
        }
    }

    @NotNull
    public final String[] getChannelNames() {
        if (!this.classicEnabled) {
            return new String[0];
        }
        String[] channelNames = this.logPusher.getChannelNames();
        channelNames.getClass();
        return channelNames;
    }

    @NotNull
    public final String[] getChannelNamesExp() {
        if (!this.experimentalEnabled) {
            return new String[0];
        }
        Set<String> channelNames = this.logPusherExp.getChannelNames();
        channelNames.getClass();
        return (String[]) channelNames.toArray(new String[0]);
    }

    public final void initialize() {
        ExecutorManager.runOnLogsPool(new a(this, 0));
        ExecutorManager.runOnLogSessioniserThread(new a(this, 1));
        ExecutorManager.runOnLogsPool(new a(this, 2));
    }

    public final void setEndPointSandbox(boolean b) {
        if (this.classicEnabled) {
            this.logPusher.setEndPointSandbox(Boolean.valueOf(b));
        }
        if (this.experimentalEnabled) {
            this.logPusherExp.setEndPointSandbox(Boolean.valueOf(b));
        }
    }

    public final void setHeaders(JSONObject headers, String channelName) {
        if (this.classicEnabled) {
            this.logPusher.setHeaders(headers, channelName);
        }
        if (this.experimentalEnabled) {
            this.logPusherExp.setHeaders(headers, channelName);
        }
    }

    public final void setLogHeaderValues(JSONObject logHeaderValues) {
        if (this.classicEnabled) {
            this.logPusher.setLogHeaderValuesForChannels(logHeaderValues);
        }
        if (this.experimentalEnabled) {
            this.logPusherExp.setLogHeaderValuesForChannels(logHeaderValues);
        }
    }

    public final void startPushExp() {
        if (this.experimentalEnabled) {
            this.logSessioniserExp.startPushing();
        }
    }

    public final void startPushTasks(boolean canPushExp) {
        if (this.logPusherNumCounter.getAndIncrement() == 0) {
            if (this.classicEnabled) {
                startLogPusherTimer();
            }
            if (this.experimentalEnabled) {
                ExecutorManager.runOnLogSessioniserThread(new androidx.camera.camera2.interop.a(this, canPushExp, 3));
            }
        }
    }

    public final void stopPushTasks() {
        if (this.logPusherNumCounter.decrementAndGet() <= 0) {
            this.logPusherNumCounter.set(0);
            if (this.classicEnabled) {
                stopLogPusherOnTerminate();
            }
            if (this.experimentalEnabled) {
                this.logSessioniserExp.stopLogSessioniserOnTerminate();
            }
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0002J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0002J2\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0002J2\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lin/juspay/hypersdk/analytics/LogManager$Companion;", "", "()V", "GLOBAL_LOG_MANAGER_MAP", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lin/juspay/hypersdk/analytics/LogManager;", "INIT_STATE", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getAnalyticsSharedPreferences", "Landroid/content/SharedPreferences;", "ctx", "Landroid/content/Context;", "getLogMode", "Lin/juspay/hypersdk/analytics/LogManager$LogMode;", "sdkConfig", "Lorg/json/JSONObject;", "loadSavedWorkspaces", "", "Lin/juspay/airborne/services/Workspace;", "registerSavedWorkspaces", "", "sdkConfigService", "Lin/juspay/hypersdk/services/SdkConfigService;", "tenantLogsEndpoients", "registerWorkspace", "workspace", "saveWorkspace", "", "tenantLogsEndpoints", "workspacePath", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SharedPreferences getAnalyticsSharedPreferences(Context ctx) {
            SharedPreferences sharedPreferences = ctx.getSharedPreferences(LogConstants.ANALYTICS_SHARED_PREFERENCES, 0);
            sharedPreferences.getClass();
            return sharedPreferences;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LogMode getLogMode(JSONObject sdkConfig) {
            JSONObject jSONObjectOptJSONObject = sdkConfig.optJSONObject("logsConfig");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("workingLogger", "json-array");
                if (Intrinsics.e(strOptString, "byte-d-json")) {
                    return LogMode.BYTE_D_JSON;
                }
                if (Intrinsics.e(strOptString, "both")) {
                    return LogMode.BOTH;
                }
            }
            return LogMode.JSON_ARRAY;
        }

        private final List<Workspace> loadSavedWorkspaces(Context ctx) {
            List listSplit$default;
            ArrayList arrayList = null;
            String string = getAnalyticsSharedPreferences(ctx).getString(LogConstants.SAVED_WORKSPACES, null);
            if (string != null && (listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) != null) {
                arrayList = new ArrayList(b0.q(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Workspace(ctx, (String) it.next(), false, 4, null));
                }
            }
            return arrayList == null ? new ArrayList() : arrayList;
        }

        private final void registerSavedWorkspaces(Context ctx, SdkConfigService sdkConfigService, JSONObject tenantLogsEndpoients) {
            ExecutorManager.runOnLogsPool(new com.moengage.pushbase.activities.d(12, ctx, sdkConfigService, tenantLogsEndpoients));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void registerSavedWorkspaces$lambda$0(Context context, SdkConfigService sdkConfigService, JSONObject jSONObject) {
            context.getClass();
            sdkConfigService.getClass();
            ExecutorManager.setLogsThreadId(Thread.currentThread().getId());
            for (Workspace workspace : LogManager.INSTANCE.loadSavedWorkspaces(context)) {
                Companion companion = LogManager.INSTANCE;
                JSONObject sdkConfig = sdkConfigService.getSdkConfig();
                sdkConfig.getClass();
                companion.registerWorkspace(context, workspace, sdkConfig, false, jSONObject);
            }
        }

        private final LogManager registerWorkspace(Context ctx, Workspace workspace, JSONObject sdkConfig, boolean saveWorkspace, JSONObject tenantLogsEndpoints) {
            String path = workspace.getPath();
            LogManager logManager = (LogManager) LogManager.GLOBAL_LOG_MANAGER_MAP.get(path);
            if (logManager != null) {
                return logManager;
            }
            if (saveWorkspace) {
                ExecutorManager.runOnBackgroundThread(new com.facebook.appevents.ondeviceprocessing.a(ctx, 1, path));
            }
            LogManager logManager2 = new LogManager(workspace, sdkConfig, tenantLogsEndpoints, null);
            LogManager logManager3 = (LogManager) LogManager.GLOBAL_LOG_MANAGER_MAP.putIfAbsent(path, logManager2);
            if (logManager3 != null) {
                return logManager3;
            }
            logManager2.initialize();
            return logManager2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void registerWorkspace$lambda$2(Context context, String str) {
            context.getClass();
            str.getClass();
            LogManager.INSTANCE.saveWorkspace(context, str);
        }

        private final void saveWorkspace(Context ctx, String workspacePath) {
            List listSplit$default;
            SharedPreferences analyticsSharedPreferences = getAnalyticsSharedPreferences(ctx);
            String string = analyticsSharedPreferences.getString(LogConstants.SAVED_WORKSPACES, null);
            Boolean boolValueOf = (string == null || (listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) == null) ? null : Boolean.valueOf(listSplit$default.contains(workspacePath));
            if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                workspacePath = null;
            } else if (Intrinsics.e(boolValueOf, Boolean.FALSE)) {
                workspacePath = string + ',' + workspacePath;
            } else if (boolValueOf != null) {
                p.j();
                return;
            }
            if (workspacePath != null) {
                analyticsSharedPreferences.edit().putString(LogConstants.SAVED_WORKSPACES, workspacePath).apply();
            }
        }

        private Companion() {
        }

        @NotNull
        public final LogManager registerWorkspace(@NotNull Context ctx, @NotNull Workspace workspace, @NotNull JSONObject sdkConfig, JSONObject tenantLogsEndpoints, @NotNull SdkConfigService sdkConfigService) {
            ctx.getClass();
            workspace.getClass();
            sdkConfig.getClass();
            sdkConfigService.getClass();
            LogManager logManagerRegisterWorkspace = registerWorkspace(ctx, workspace, sdkConfig, true, tenantLogsEndpoints);
            if (!LogManager.INIT_STATE.getAndSet(true)) {
                registerSavedWorkspaces(ctx, sdkConfigService, tenantLogsEndpoints);
            }
            return logManagerRegisterWorkspace;
        }
    }

    public /* synthetic */ LogManager(Workspace workspace, JSONObject jSONObject, JSONObject jSONObject2, DefaultConstructorMarker defaultConstructorMarker) {
        this(workspace, jSONObject, jSONObject2);
    }
}
