package in.juspay.airborne.ota;

import android.content.Context;
import android.util.Log;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.airborne.LazyDownloadCallback;
import in.juspay.airborne.TrackerCallback;
import in.juspay.airborne.network.NetUtils;
import in.juspay.airborne.network.OTANetUtils;
import in.juspay.airborne.services.FileProviderService;
import in.juspay.airborne.services.OTAServices;
import in.juspay.airborne.services.Workspace;
import in.juspay.airborne.utils.OTAUtils;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hyperutil.constants.LogSubCategory;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.x;
import kotlin.collections.z0;
import kotlin.io.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.r;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u0000 o2\u00020\u0001:\u0003opqBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001e\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0002J\u0006\u0010*\u001a\u00020\u0005J\u0006\u0010+\u001a\u00020\u0005J\u0006\u0010,\u001a\u00020\u0005J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u001a\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u000102JR\u00103\u001a\u0002H4\"\u0004\b\u0000\u001042\u0006\u00105\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u0001H42\u0006\u00107\u001a\u0002H42\u0018\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H4090\fH\u0002ø\u0001\u0000¢\u0006\u0002\u0010:J\u001c\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0005H\u0002J\u001f\u0010?\u001a\u0004\u0018\u00010\r2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010BJ\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050H2\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0010\u0010I\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0010\u0010J\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005H\u0002J\u0006\u0010K\u001a\u00020\u0005J\u0012\u0010K\u001a\u0004\u0018\u00010\u001b2\u0006\u0010L\u001a\u00020\u0001H\u0002J\u0010\u0010M\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0005H\u0002J\u000e\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005J\u000e\u0010P\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010Q\u001a\u00020R2\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010S\u001a\u00020F2\u0006\u0010.\u001a\u00020\u0005J\u000e\u0010T\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u0005J\u0016\u0010T\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0002J\u0018\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020[H\u0002J\u000e\u0010\\\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010]\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0018\u0010^\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020=H\u0002J*\u0010_\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u00052\u0010\b\u0002\u0010a\u001a\n\u0018\u00010bj\u0004\u0018\u0001`cH\u0002J\u0018\u0010_\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010d\u001a\u00020VH\u0002J \u0010e\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010d\u001a\u00020V2\u0006\u0010f\u001a\u00020\u0005H\u0002J\u0018\u0010g\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010d\u001a\u00020VH\u0002J\u0010\u0010h\u001a\u00020\r2\u0006\u0010a\u001a\u00020iH\u0002J\u0010\u0010j\u001a\u00020\r2\u0006\u0010Z\u001a\u00020[H\u0002J.\u0010k\u001a\u0004\u0018\u00010\u001b2\u0006\u0010l\u001a\u00020\u00052\u0006\u0010m\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020\u00012\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0002R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r"}, d2 = {"Lin/juspay/airborne/ota/ApplicationManager;", "", "ctx", "Landroid/content/Context;", "releaseConfigTemplateUrl", "", "otaServices", "Lin/juspay/airborne/services/OTAServices;", "metricsEndPoint", "rcHeaders", "", "onBootComplete", "Lkotlin/Function1;", "", "fromAirborne", "", "(Landroid/content/Context;Ljava/lang/String;Lin/juspay/airborne/services/OTAServices;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Z)V", "applicationContent", "indexFolderPath", "indexPathWaitTask", "Lin/juspay/airborne/ota/WaitTask;", "loadWaitTask", "netUtils", "Lin/juspay/airborne/network/NetUtils;", "rcCallback", "Lin/juspay/airborne/ota/ReleaseConfigCallback;", "releaseConfig", "Lin/juspay/airborne/ota/ReleaseConfig;", "sessionId", "shouldUpdate", "getShouldUpdate", "()Z", "setShouldUpdate", "(Z)V", "tracker", "Lin/juspay/airborne/TrackerCallback;", "workspace", "Lin/juspay/airborne/services/Workspace;", "cleanUpDir", "dir", "requiredFiles", "", "getApplicationContent", "getBundledIndexPath", "getIndexBundlePath", "getIndexFilePath", HexAttribute.HEX_ATTR_FILENAME, "loadApplication", "unSanitizedClientId", "lazyDownloadCallback", "Lin/juspay/airborne/LazyDownloadCallback;", "loadConfigComponent", "T", FirebaseAnalytics.Param.CONTENT, "bundledValue", "defaultValue", "deserializer", "Lkotlin/Result;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "logTimeTaken", "startTime", "", com.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL, "postMetrics", "updateUUID", "didUpdatePkg", "(Ljava/lang/String;Z)Lkotlin/Unit;", "readFile", "filePath", "readFileAsStream", "Ljava/io/BufferedInputStream;", "readFileAsync", "Ljava/util/concurrent/Future;", "readFromAssets", "readFromInternalStorage", "readReleaseConfig", "lock", "readResourceByFileName", "readResourceByName", "name", "readSplit", "readSplitAsFile", "Ljava/io/File;", "readSplitAsStream", "readSplits", "fileNames", "Lorg/json/JSONObject;", "filePaths", "runCleanUp", "persistentState", "updateResult", "Lin/juspay/airborne/ota/UpdateResult;", "setReleaseConfigCallback", "setSessionId", "trackBoot", "trackError", APIConstants.BIN_INFO_ERROR_MESSAGE, "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "trackGeneric", FirebaseAnalytics.Param.LEVEL, "trackInfo", "trackReadReleaseConfigError", "", "trackUpdateResult", "tryUpdate", "clientId", "initialized", "fileLock", "Companion", "LogLabel", "StateKey", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class ApplicationManager {

    @NotNull
    public static final String TAG = "ApplicationManager";

    @NotNull
    private String applicationContent;

    @NotNull
    private final Context ctx;
    private final boolean fromAirborne;

    @NotNull
    private String indexFolderPath;

    @NotNull
    private final WaitTask indexPathWaitTask;

    @NotNull
    private final WaitTask loadWaitTask;
    private final String metricsEndPoint;
    private NetUtils netUtils;
    private final Function1<String, Unit> onBootComplete;

    @NotNull
    private final OTAServices otaServices;
    private ReleaseConfigCallback rcCallback;
    private final Map<String, String> rcHeaders;
    private ReleaseConfig releaseConfig;

    @NotNull
    private String releaseConfigTemplateUrl;
    private String sessionId;
    private boolean shouldUpdate;

    @NotNull
    private final TrackerCallback tracker;

    @NotNull
    private final Workspace workspace;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ConcurrentMap<String, WeakReference<Context>> CONTEXT_MAP = new ConcurrentHashMap();

    @NotNull
    private static final ConcurrentMap<String, UpdateTask> RUNNING_UPDATE_TASKS = new ConcurrentHashMap();

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J0\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013\"\u0004\b\u0000\u0010\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\r0\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013H\u0002R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lin/juspay/airborne/ota/ApplicationManager$Companion;", "", "()V", "CONTEXT_MAP", "Ljava/util/concurrent/ConcurrentMap;", "", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "RUNNING_UPDATE_TASKS", "Lin/juspay/airborne/ota/UpdateTask;", "TAG", "doAsync", "Ljava/util/concurrent/Future;", "V", "callable", "Ljava/util/concurrent/Callable;", "sanitizeClientId", "clientId", "setDifference", "", "a", "b", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <V> Future<V> doAsync(Callable<V> callable) {
            return OTAUtils.INSTANCE.doAsync(callable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String sanitizeClientId(String clientId) {
            String lowerCase = ((String) StringsKt.d0(clientId, new char[]{'_'}).get(0)).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return lowerCase;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <V> List<V> setDifference(List<? extends V> a2, List<? extends V> b) {
            return CollectionsKt.E0(z0.h(CollectionsKt.I0(a2), CollectionsKt.I0(b)));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lin/juspay/airborne/ota/ApplicationManager$LogLabel;", "", "()V", "APP_LOAD_EXCEPTION", "", "CLEAN_UP_ERROR", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LogLabel {

        @NotNull
        public static final String APP_LOAD_EXCEPTION = "app_load_exception";

        @NotNull
        public static final String CLEAN_UP_ERROR = "clean_up_error";

        @NotNull
        public static final LogLabel INSTANCE = new LogLabel();

        private LogLabel() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lin/juspay/airborne/ota/ApplicationManager$StateKey;", "", "(Ljava/lang/String;I)V", "SAVED_PACKAGE_UPDATE", "SAVED_RESOURCE_UPDATE", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum StateKey {
        SAVED_PACKAGE_UPDATE,
        SAVED_RESOURCE_UPDATE
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationManager(@NotNull Context context, @NotNull String str, @NotNull OTAServices oTAServices, String str2, Map<String, String> map, Function1<? super String, Unit> function1, boolean z) {
        context.getClass();
        str.getClass();
        oTAServices.getClass();
        this.ctx = context;
        this.releaseConfigTemplateUrl = str;
        this.otaServices = oTAServices;
        this.metricsEndPoint = str2;
        this.rcHeaders = map;
        this.onBootComplete = function1;
        this.fromAirborne = z;
        this.shouldUpdate = true;
        this.applicationContent = "";
        this.loadWaitTask = new WaitTask();
        this.indexPathWaitTask = new WaitTask();
        this.workspace = oTAServices.getWorkspace();
        this.tracker = oTAServices.getTrackerCallback();
        this.indexFolderPath = "";
    }

    private final void cleanUpDir(String dir, List<String> requiredFiles) throws JSONException {
        List listS;
        LogInstrumentation.d(TAG, "requiredFiles for " + dir + SafeJsonPrimitive.NULL_CHAR + requiredFiles);
        String[] strArrListFilesRecursive = this.otaServices.getFileProviderService().listFilesRecursive(dir);
        if (strArrListFilesRecursive == null || (listS = x.S(strArrListFilesRecursive)) == null) {
            listS = EmptyList.f87280a;
        }
        List<String> list = requiredFiles;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.otaServices.getFileProviderService().getHyperFileUtil().encodeFileName((String) it.next()));
        }
        List<String> difference = INSTANCE.setDifference(listS, arrayList);
        if (difference.isEmpty()) {
            LogInstrumentation.d(TAG, "No clean-up required for dir: " + dir);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        for (String str : difference) {
            if (this.otaServices.getFileProviderService().deleteFileFromInternalStorage(dir + IOUtils.DIR_SEPARATOR_UNIX + str)) {
                LogInstrumentation.d(TAG, "Deleted file " + str + " from " + dir);
                str = null;
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        if (!arrayList2.isEmpty()) {
            JSONObject jSONObjectPut = new JSONObject().put("message", "Failed to delete some files during clean up.").put("failures", arrayList2);
            jSONObjectPut.getClass();
            trackError(LogLabel.CLEAN_UP_ERROR, jSONObjectPut);
        }
        logTimeTaken$default(this, jCurrentTimeMillis, null, 2, null);
    }

    private final String getIndexFilePath(String fileName) {
        File fileFromInternalStorage = this.otaServices.getFileProviderService().getFileFromInternalStorage("app/package/" + fileName);
        if (!fileFromInternalStorage.exists()) {
            return "";
        }
        String absolutePath = fileFromInternalStorage.getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    public static /* synthetic */ void loadApplication$default(ApplicationManager applicationManager, String str, LazyDownloadCallback lazyDownloadCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            lazyDownloadCallback = null;
        }
        applicationManager.loadApplication(str, lazyDownloadCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadApplication$lambda$1(ApplicationManager applicationManager, String str, LazyDownloadCallback lazyDownloadCallback) throws JSONException {
        Function1<String, Unit> function1;
        String filePath;
        String filePath2;
        applicationManager.getClass();
        str.getClass();
        applicationManager.otaServices.setClientId(str);
        String strSanitizeClientId = INSTANCE.sanitizeClientId(str);
        JSONObject jSONObjectPut = new JSONObject().put(PaymentConstants.CLIENT_ID, strSanitizeClientId);
        jSONObjectPut.getClass();
        applicationManager.trackInfo("init", jSONObjectPut);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (applicationManager.releaseConfig == null) {
                    WeakReference<Context> weakReference = new WeakReference<>(applicationManager.ctx);
                    ConcurrentMap<String, WeakReference<Context>> concurrentMap = CONTEXT_MAP;
                    WeakReference<Context> weakReference2 = concurrentMap.get(strSanitizeClientId);
                    boolean z = false;
                    if (weakReference2 != null ? weakReference2.get() != null || !concurrentMap.replace(strSanitizeClientId, weakReference2, weakReference) : concurrentMap.putIfAbsent(strSanitizeClientId, weakReference) != null) {
                        z = true;
                    }
                    WeakReference<Context> weakReference3 = concurrentMap.get(strSanitizeClientId);
                    if (weakReference3 != null) {
                        weakReference = weakReference3;
                    }
                    applicationManager.releaseConfig = applicationManager.readReleaseConfig(weakReference);
                    if (applicationManager.shouldUpdate) {
                        applicationManager.releaseConfig = applicationManager.tryUpdate(strSanitizeClientId, z, weakReference, lazyDownloadCallback);
                    } else {
                        LogInstrumentation.d(TAG, "Updates disabled, running w/o updating.");
                    }
                }
                ReleaseConfig releaseConfig = applicationManager.releaseConfig;
                releaseConfig.getClass();
                ReleaseConfig.Split index = releaseConfig.getPkg().getIndex();
                String str2 = "";
                if (index == null || (filePath = index.getFilePath()) == null) {
                    filePath = "";
                }
                applicationManager.indexFolderPath = applicationManager.getIndexFilePath(filePath);
                applicationManager.indexPathWaitTask.complete();
                ReleaseConfig.Split index2 = releaseConfig.getPkg().getIndex();
                if (index2 != null && (filePath2 = index2.getFilePath()) != null) {
                    str2 = filePath2;
                }
                String split = applicationManager.readSplit(str2);
                if (split.length() == 0) {
                    throw new IllegalStateException("index split is empty.");
                }
                applicationManager.trackBoot(releaseConfig, jCurrentTimeMillis);
                LogInstrumentation.d(TAG, "Loading package version: " + releaseConfig.getPkg().getVersion());
                String strC = r.c("\n                window.document.title=\"" + releaseConfig.getPkg().getName() + "\";\n                window.RELEASE_CONFIG=" + releaseConfig.serialize() + ";\n                window.AIRBORNE_USE_LOCAL_ASSETS=" + applicationManager.otaServices.getUseBundledAssets() + ";\n                window.AIRBORNE_OTA_BASE_PATH=\"" + applicationManager.workspace.getRoot().getPath() + "/app/package\";\n                window.AIRBORNE_OTA_LOCAL_BASE_PATH=\"" + applicationManager.workspace.getPath() + "/app/package\";\n                ");
                StringBuilder sb = new StringBuilder();
                sb.append(strC);
                sb.append(split);
                applicationManager.applicationContent = sb.toString();
                applicationManager.loadWaitTask.complete();
                applicationManager.indexPathWaitTask.complete();
                applicationManager.loadWaitTask.complete();
                function1 = applicationManager.onBootComplete;
                if (function1 != null) {
                    function1.invoke(applicationManager.indexFolderPath);
                }
                applicationManager.logTimeTaken(jCurrentTimeMillis, "loadApplication");
                return Unit.f87273a;
            } catch (Exception e2) {
                LogInstrumentation.e(TAG, "Critical exception while loading app! " + e2);
                applicationManager.trackError(LogLabel.APP_LOAD_EXCEPTION, "Exception raised while loading application.", e2);
                applicationManager.indexPathWaitTask.complete();
                applicationManager.loadWaitTask.complete();
                function1 = applicationManager.onBootComplete;
                if (function1 != null) {
                }
            }
        } catch (Throwable th) {
            applicationManager.indexPathWaitTask.complete();
            applicationManager.loadWaitTask.complete();
            Function1<String, Unit> function2 = applicationManager.onBootComplete;
            if (function2 != null) {
                function2.invoke(applicationManager.indexFolderPath);
            }
            applicationManager.logTimeTaken(jCurrentTimeMillis, "loadApplication");
            throw th;
        }
    }

    private final <T> T loadConfigComponent(String content, String fileName, T bundledValue, T defaultValue, Function1<? super String, ? extends Result<? extends T>> deserializer) throws JSONException {
        if (content.length() > 0) {
            T t = (T) ((Result) deserializer.invoke(content)).f87264a;
            if (!(t instanceof Result.Failure)) {
                return t;
            }
            Throwable thA = Result.a(t);
            if (thA != null) {
                trackReadReleaseConfigError(thA);
            }
        }
        if (bundledValue != null) {
            return bundledValue;
        }
        T t2 = (T) ((Result) deserializer.invoke(readFromAssets(fileName))).f87264a;
        return Result.a(t2) == null ? t2 : defaultValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTimeTaken(long startTime, String label) {
        String strH = w.h(System.currentTimeMillis() - startTime, "Time ", "ms");
        if (label == null) {
            LogInstrumentation.d(TAG, strH);
            return;
        }
        LogInstrumentation.d(TAG, label + SafeJsonPrimitive.NULL_CHAR + strH);
    }

    public static /* synthetic */ void logTimeTaken$default(ApplicationManager applicationManager, long j2, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        applicationManager.logTimeTaken(j2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit postMetrics(String updateUUID, boolean didUpdatePkg) throws IOException {
        String str = this.metricsEndPoint;
        if (str == null) {
            return null;
        }
        NetUtils netUtils = this.netUtils;
        if (netUtils == null) {
            Intrinsics.l("netUtils");
            throw null;
        }
        String str2 = this.sessionId;
        if (str2 == null) {
            str2 = "";
        }
        netUtils.postMetrics(str, str2, updateUUID, didUpdatePkg);
        return Unit.f87273a;
    }

    private final String readFile(String filePath) throws IOException {
        BufferedInputStream fileAsStream = readFileAsStream(filePath);
        try {
            String str = new String(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(fileAsStream), Charsets.UTF_8);
            fileAsStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(fileAsStream, th);
                throw th2;
            }
        }
    }

    private final BufferedInputStream readFileAsStream(String filePath) {
        BufferedInputStream fromFileAsStream = this.otaServices.getFileProviderService().readFromFileAsStream("app/" + filePath);
        fromFileAsStream.getClass();
        return fromFileAsStream;
    }

    private final Future<String> readFileAsync(String filePath) {
        return INSTANCE.doAsync(new a(this, filePath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readFileAsync$lambda$20(ApplicationManager applicationManager, String str) {
        applicationManager.getClass();
        str.getClass();
        return applicationManager.readFile(str);
    }

    private final String readFromAssets(String filePath) {
        String fromAssets = this.otaServices.getFileProviderService().readFromAssets("app/" + filePath);
        return fromAssets == null ? "" : fromAssets;
    }

    private final String readFromInternalStorage(String filePath) {
        String fromInternalStorage = this.otaServices.getFileProviderService().readFromInternalStorage("app/" + filePath);
        return fromInternalStorage == null ? "" : fromInternalStorage;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c1 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:4:0x0002, B:5:0x0027, B:7:0x002d, B:12:0x0041, B:14:0x0066, B:32:0x00b1, B:35:0x00b9, B:38:0x00c1, B:40:0x00c7, B:42:0x00e0, B:44:0x00e7, B:46:0x00fd, B:48:0x0104, B:17:0x0070, B:18:0x0074, B:20:0x007a, B:22:0x0086, B:24:0x008a, B:28:0x00a1, B:31:0x00ae, B:25:0x0097), top: B:56:0x0002, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:4:0x0002, B:5:0x0027, B:7:0x002d, B:12:0x0041, B:14:0x0066, B:32:0x00b1, B:35:0x00b9, B:38:0x00c1, B:40:0x00c7, B:42:0x00e0, B:44:0x00e7, B:46:0x00fd, B:48:0x0104, B:17:0x0070, B:18:0x0074, B:20:0x007a, B:22:0x0086, B:24:0x008a, B:28:0x00a1, B:31:0x00ae, B:25:0x0097), top: B:56:0x0002, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:4:0x0002, B:5:0x0027, B:7:0x002d, B:12:0x0041, B:14:0x0066, B:32:0x00b1, B:35:0x00b9, B:38:0x00c1, B:40:0x00c7, B:42:0x00e0, B:44:0x00e7, B:46:0x00fd, B:48:0x0104, B:17:0x0070, B:18:0x0074, B:20:0x007a, B:22:0x0086, B:24:0x008a, B:28:0x00a1, B:31:0x00ae, B:25:0x0097), top: B:56:0x0002, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    private final ReleaseConfig readReleaseConfig(Object lock) {
        ReleaseConfig releaseConfig;
        ReleaseConfig.Config config;
        ReleaseConfig.PackageManifest pkg;
        ReleaseConfig.ResourceManifest resources;
        ReleaseConfig releaseConfig2;
        synchronized (lock) {
            try {
                try {
                    String fromInternalStorage = readFromInternalStorage(Constants.RC_VERSION_FILE_NAME);
                    List listJ = a0.j(Constants.CONFIG_FILE_NAME, Constants.PACKAGE_MANIFEST_FILE_NAME, Constants.RESOURCES_FILE_NAME);
                    ArrayList arrayList = new ArrayList(b0.q(listJ, 10));
                    Iterator it = listJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(readFromInternalStorage((String) it.next()));
                    }
                    String str = (String) arrayList.get(0);
                    String str2 = (String) arrayList.get(1);
                    String str3 = (String) arrayList.get(2);
                    List listJ2 = a0.j(str, str2, str3);
                    if (!(listJ2 instanceof Collection) || !listJ2.isEmpty()) {
                        Iterator it2 = listJ2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((String) it2.next()).length() == 0) {
                                    String fromAssets = this.fromAirborne ? this.otaServices.getFileProviderService().readFromAssets("release_config.json") : readFromAssets("release_config.json");
                                    if (fromAssets != null) {
                                        Object objM268deSerializeIoAF18A = ReleaseConfig.INSTANCE.m268deSerializeIoAF18A(fromAssets);
                                        k kVar = Result.b;
                                        if (objM268deSerializeIoAF18A instanceof Result.Failure) {
                                            objM268deSerializeIoAF18A = null;
                                        }
                                        releaseConfig = (ReleaseConfig) objM268deSerializeIoAF18A;
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                        if (fromInternalStorage.length() == 0 && releaseConfig != null) {
                            fromInternalStorage = releaseConfig.getVersion();
                        }
                        if (releaseConfig != null) {
                            config = releaseConfig.getConfig();
                        } else {
                            config = null;
                        }
                        Constants constants = Constants.INSTANCE;
                        ReleaseConfig.Config default_config = constants.getDEFAULT_CONFIG();
                        ReleaseConfig.Companion companion = ReleaseConfig.INSTANCE;
                        ReleaseConfig.Config config2 = (ReleaseConfig.Config) loadConfigComponent(str, Constants.CONFIG_FILE_NAME, config, default_config, new ApplicationManager$readReleaseConfig$1$config$1(companion));
                        if (releaseConfig != null) {
                            pkg = releaseConfig.getPkg();
                        } else {
                            pkg = null;
                        }
                        ReleaseConfig.PackageManifest packageManifest = (ReleaseConfig.PackageManifest) loadConfigComponent(str2, Constants.PACKAGE_MANIFEST_FILE_NAME, pkg, constants.getDEFAULT_PKG(), new ApplicationManager$readReleaseConfig$1$pkg$1(companion));
                        if (releaseConfig != null) {
                            resources = releaseConfig.getResources();
                        } else {
                            resources = null;
                        }
                        ReleaseConfig.ResourceManifest resourceManifest = (ReleaseConfig.ResourceManifest) loadConfigComponent(str3, Constants.RESOURCES_FILE_NAME, resources, constants.getDEFAULT_RESOURCES(), new ApplicationManager$readReleaseConfig$1$resources$1(companion));
                        LogInstrumentation.d(TAG, "Local release config loaded.");
                        releaseConfig2 = new ReleaseConfig(fromInternalStorage, config2, packageManifest, resourceManifest);
                    }
                    releaseConfig = null;
                    if (fromInternalStorage.length() == 0) {
                        fromInternalStorage = releaseConfig.getVersion();
                    }
                    if (releaseConfig != null) {
                        config = releaseConfig.getConfig();
                    } else {
                        config = null;
                    }
                    Constants constants2 = Constants.INSTANCE;
                    ReleaseConfig.Config default_config2 = constants2.getDEFAULT_CONFIG();
                    ReleaseConfig.Companion companion2 = ReleaseConfig.INSTANCE;
                    ReleaseConfig.Config config3 = (ReleaseConfig.Config) loadConfigComponent(str, Constants.CONFIG_FILE_NAME, config, default_config2, new ApplicationManager$readReleaseConfig$1$config$1(companion2));
                    if (releaseConfig != null) {
                        pkg = releaseConfig.getPkg();
                    } else {
                        pkg = null;
                    }
                    ReleaseConfig.PackageManifest packageManifest2 = (ReleaseConfig.PackageManifest) loadConfigComponent(str2, Constants.PACKAGE_MANIFEST_FILE_NAME, pkg, constants2.getDEFAULT_PKG(), new ApplicationManager$readReleaseConfig$1$pkg$1(companion2));
                    if (releaseConfig != null) {
                        resources = releaseConfig.getResources();
                    } else {
                        resources = null;
                    }
                    ReleaseConfig.ResourceManifest resourceManifest2 = (ReleaseConfig.ResourceManifest) loadConfigComponent(str3, Constants.RESOURCES_FILE_NAME, resources, constants2.getDEFAULT_RESOURCES(), new ApplicationManager$readReleaseConfig$1$resources$1(companion2));
                    LogInstrumentation.d(TAG, "Local release config loaded.");
                    releaseConfig2 = new ReleaseConfig(fromInternalStorage, config3, packageManifest2, resourceManifest2);
                } catch (Exception e2) {
                    LogInstrumentation.e(TAG, "Failed to read local release config. " + e2);
                    trackReadReleaseConfigError(e2);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return releaseConfig2;
    }

    private final String readResourceByFileName(String filePath) {
        return readFile(w.k("resources/", filePath));
    }

    private final JSONObject readSplits(List<String> filePaths) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<String> list = filePaths;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.doAsync(new a((String) it.next(), this)));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) ((Future) it2.next()).get();
            jSONObject.put((String) pair.f87263a, (String) pair.b);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair readSplits$lambda$12$lambda$11(String str, ApplicationManager applicationManager) {
        str.getClass();
        applicationManager.getClass();
        return new Pair(str, applicationManager.readSplit(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runCleanUp(JSONObject persistentState, UpdateResult updateResult) throws JSONException {
        List<String> filePaths;
        List<String> filePaths2;
        List<String> filePaths3;
        List<String> filePaths4;
        Iterable arrayList;
        ReleaseConfig.ResourceManifest resources;
        ReleaseConfig.ResourceManifest resources2;
        ReleaseConfig.PackageManifest pkg;
        ReleaseConfig.PackageManifest pkg2;
        LogInstrumentation.d(TAG, "runCleanUp: updateResult: " + updateResult);
        ReleaseConfig releaseConfig = updateResult instanceof UpdateResult.Ok ? ((UpdateResult.Ok) updateResult).getReleaseConfig() : null;
        ReleaseConfig releaseConfig2 = this.releaseConfig;
        if (releaseConfig2 == null || (pkg2 = releaseConfig2.getPkg()) == null || (filePaths = pkg2.getFilePaths()) == null) {
            filePaths = EmptyList.f87280a;
        }
        LogInstrumentation.d(TAG, "runCleanUp: Current splits: " + filePaths);
        if (releaseConfig == null || (pkg = releaseConfig.getPkg()) == null || (filePaths2 = pkg.getFilePaths()) == null) {
            filePaths2 = EmptyList.f87280a;
        }
        LogInstrumentation.d(TAG, "runCleanUp: New splits: " + filePaths2);
        ReleaseConfig releaseConfig3 = this.releaseConfig;
        if (releaseConfig3 == null || (resources2 = releaseConfig3.getResources()) == null || (filePaths3 = resources2.getFilePaths()) == null) {
            filePaths3 = EmptyList.f87280a;
        }
        if (releaseConfig == null || (resources = releaseConfig.getResources()) == null || (filePaths4 = resources.getFilePaths()) == null) {
            filePaths4 = EmptyList.f87280a;
        }
        cleanUpDir("app/package", this.fromAirborne ? CollectionsKt.j0(filePaths4, CollectionsKt.j0(filePaths3, CollectionsKt.j0(filePaths2, filePaths))) : CollectionsKt.j0(filePaths2, filePaths));
        if (!this.fromAirborne) {
            cleanUpDir("app/resources", CollectionsKt.j0(filePaths4, filePaths3));
        }
        JSONObject jSONObjectOptJSONObject = persistentState.optJSONObject("SAVED_PACKAGE_UPDATE");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("dir") : null;
        JSONObject jSONObjectOptJSONObject2 = persistentState.optJSONObject("SAVED_RESOURCE_UPDATE");
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("dir") : null;
        String[] list = this.workspace.getCacheRoot().list();
        if (list == null || (arrayList = x.S(list)) == null) {
            arrayList = new ArrayList();
        }
        Iterable<String> iterable = arrayList;
        ArrayList arrayList2 = new ArrayList(b0.q(iterable, 10));
        for (String str : iterable) {
            Workspace workspace = this.workspace;
            str.getClass();
            arrayList2.add(workspace.openInCache(str));
        }
        Regex regex = new Regex("temp-.*-\\d+");
        ArrayList<File> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            File file = (File) obj;
            if (file.isDirectory() && !Intrinsics.e(file.getName(), strOptString) && !Intrinsics.e(file.getName(), strOptString2)) {
                String name = file.getName();
                name.getClass();
                if (regex.f(name)) {
                    arrayList3.add(obj);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (File file2 : arrayList3) {
            LogInstrumentation.d(TAG, "Deleting temp directory " + file2.getName());
            String name2 = !m.d(file2) ? file2.getName() : null;
            if (name2 != null) {
                arrayList4.add(name2);
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("message", "Failed to delete some temporary directories during clean-up.").put("failures", arrayList4);
        jSONObjectPut.getClass();
        trackError(LogLabel.CLEAN_UP_ERROR, jSONObjectPut);
    }

    private final void trackBoot(ReleaseConfig releaseConfig, long startTime) throws JSONException {
        String version = releaseConfig.getVersion();
        ReleaseConfig.Config config = releaseConfig.getConfig();
        ReleaseConfig.PackageManifest pkg = releaseConfig.getPkg();
        ReleaseConfig.ResourceManifest resources = releaseConfig.getResources();
        JSONArray jSONArray = new JSONArray();
        Iterator<ReleaseConfig.Split> it = resources.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getFileName());
        }
        JSONObject jSONObjectPut = new JSONObject().put("release_config_version", version).put("config_version", config.getVersion()).put("package_version", pkg != null ? pkg.getVersion() : null).put("resource_versions", jSONArray).put("time_taken", System.currentTimeMillis() - startTime);
        jSONObjectPut.getClass();
        trackInfo("boot", jSONObjectPut);
    }

    private final void trackError(String label, String msg, Exception e2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("message", msg);
        if (e2 != null) {
            jSONObjectPut.put("stack_trace", Log.getStackTraceString(e2));
        }
        jSONObjectPut.getClass();
        trackError(label, jSONObjectPut);
    }

    public static /* synthetic */ void trackError$default(ApplicationManager applicationManager, String str, String str2, Exception exc, int i2, Object obj) throws JSONException {
        if ((i2 & 4) != 0) {
            exc = null;
        }
        applicationManager.trackError(str, str2, exc);
    }

    private final void trackGeneric(String label, JSONObject value, String level) {
        this.tracker.track("lifecycle", LogSubCategory.LifeCycle.HYPER_OTA, level, TAG, label, value);
    }

    private final void trackInfo(String label, JSONObject value) {
        trackGeneric(label, value, "info");
    }

    private final void trackReadReleaseConfigError(Throwable e2) throws JSONException {
        if (e2 instanceof Exception) {
            JSONObject jSONObjectPut = new JSONObject().put("error", e2.getMessage()).put("stack_trace", Log.getStackTraceString(e2));
            jSONObjectPut.getClass();
            trackError("read_release_config_error", jSONObjectPut);
        }
    }

    private final void trackUpdateResult(UpdateResult updateResult) throws JSONException {
        String str;
        if (updateResult instanceof UpdateResult.Ok) {
            str = in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE;
        } else if (updateResult instanceof UpdateResult.PackageUpdateTimeout) {
            str = "PACKAGE_TIMEOUT";
        } else if (Intrinsics.e(updateResult, UpdateResult.ReleaseConfigFetchTimeout.INSTANCE)) {
            str = "RELEASE_CONFIG_TIMEOUT";
        } else if (Intrinsics.e(updateResult, UpdateResult.Error.RCFetchError.INSTANCE) || Intrinsics.e(updateResult, UpdateResult.Error.Unknown.INSTANCE)) {
            str = "ERROR";
        } else {
            if (!Intrinsics.e(updateResult, UpdateResult.NA.INSTANCE)) {
                p.j();
                return;
            }
            str = RegionUtil.REGION_STRING_NA;
        }
        JSONObject jSONObjectPut = new JSONObject().put(APIConstants.PAYMENT_API_RESULT, str);
        jSONObjectPut.getClass();
        trackInfo("update_result", jSONObjectPut);
    }

    private final ReleaseConfig tryUpdate(final String clientId, final boolean initialized, Object fileLock, LazyDownloadCallback lazyDownloadCallback) throws ExecutionException, JSONException, InterruptedException {
        String releaseConfig;
        ReleaseConfig releaseConfigTryUpdate;
        ReleaseConfigCallback releaseConfigCallback;
        String releaseConfig2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.e(this.releaseConfigTemplateUrl, "")) {
            ReleaseConfigCallback releaseConfigCallback2 = this.rcCallback;
            releaseConfig = releaseConfigCallback2 != null ? releaseConfigCallback2.getReleaseConfig(false) : null;
        } else {
            releaseConfig = this.releaseConfigTemplateUrl;
        }
        OTANetUtils oTANetUtils = new OTANetUtils(this.ctx, clientId, this.otaServices.getCleanUpValue());
        this.netUtils = oTANetUtils;
        oTANetUtils.setTrackMetrics(this.metricsEndPoint != null);
        if (releaseConfig == null) {
            releaseConfig = this.releaseConfigTemplateUrl;
        }
        String str = releaseConfig;
        FileProviderService fileProviderService = this.otaServices.getFileProviderService();
        ReleaseConfig releaseConfig3 = this.releaseConfig;
        TrackerCallback trackerCallback = this.tracker;
        NetUtils netUtils = this.netUtils;
        if (netUtils == null) {
            Intrinsics.l("netUtils");
            throw null;
        }
        final UpdateTask updateTask = new UpdateTask(str, fileProviderService, releaseConfig3, fileLock, trackerCallback, netUtils, this.rcHeaders, lazyDownloadCallback, this.fromAirborne, this.ctx);
        UpdateTask updateTaskPutIfAbsent = RUNNING_UPDATE_TASKS.putIfAbsent(clientId, updateTask);
        UpdateTask updateTask2 = updateTaskPutIfAbsent == null ? updateTask : updateTaskPutIfAbsent;
        if (updateTask2 != updateTask) {
            LogInstrumentation.d(TAG, "Update task already running for '" + clientId + "'.");
        } else {
            LogInstrumentation.d(TAG, "No running update tasks for '" + clientId + "', starting new task.");
            ReleaseConfig.PackageManifest packageManifestCopyTempPkg = updateTask2.copyTempPkg();
            if (packageManifestCopyTempPkg != null) {
                ReleaseConfig releaseConfig4 = this.releaseConfig;
                ReleaseConfig releaseConfigCopy$default = releaseConfig4 != null ? ReleaseConfig.copy$default(releaseConfig4, null, null, packageManifestCopyTempPkg, null, 11, null) : null;
                this.releaseConfig = releaseConfigCopy$default;
                updateTask2.updateReleaseConfig(releaseConfigCopy$default);
            }
            updateTask.run(new Function2<UpdateResult, JSONObject, Unit>() { // from class: in.juspay.airborne.ota.ApplicationManager.tryUpdate.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(@NotNull UpdateResult updateResult, @NotNull JSONObject jSONObject) throws JSONException, IOException {
                    ReleaseConfig.PackageManifest pkg;
                    updateResult.getClass();
                    jSONObject.getClass();
                    LogInstrumentation.d(ApplicationManager.TAG, "Running onFinish for '" + clientId + '\'');
                    if (!initialized) {
                        this.runCleanUp(jSONObject, updateResult);
                    }
                    boolean z = false;
                    if (updateResult instanceof UpdateResult.Ok) {
                        String version = ((UpdateResult.Ok) updateResult).getReleaseConfig().getPkg().getVersion();
                        ReleaseConfig releaseConfig5 = this.releaseConfig;
                        if (!Intrinsics.e(version, (releaseConfig5 == null || (pkg = releaseConfig5.getPkg()) == null) ? null : pkg.getVersion())) {
                            z = true;
                        }
                    }
                    ApplicationManager.RUNNING_UPDATE_TASKS.remove(clientId);
                    this.logTimeTaken(jCurrentTimeMillis, l.v(new StringBuilder("Update task finished for '"), clientId, "'."));
                    this.postMetrics(updateTask.getUpdateUUID(), z);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException, IOException {
                    invoke((UpdateResult) obj, (JSONObject) obj2);
                    return Unit.f87273a;
                }
            });
        }
        UpdateResult updateResultAwait = updateTask2.await(this.tracker);
        trackUpdateResult(updateResultAwait);
        if (updateResultAwait instanceof UpdateResult.Ok) {
            releaseConfigTryUpdate = ((UpdateResult.Ok) updateResultAwait).getReleaseConfig();
        } else if (updateResultAwait instanceof UpdateResult.PackageUpdateTimeout) {
            releaseConfigTryUpdate = ((UpdateResult.PackageUpdateTimeout) updateResultAwait).getReleaseConfig();
            if (releaseConfigTryUpdate == null) {
                releaseConfigTryUpdate = this.releaseConfig;
            }
        } else if (!Intrinsics.e(updateResultAwait, UpdateResult.Error.RCFetchError.INSTANCE) || (releaseConfigCallback = this.rcCallback) == null || releaseConfigCallback == null || !releaseConfigCallback.shouldRetry()) {
            releaseConfigTryUpdate = this.releaseConfig;
        } else {
            LogInstrumentation.d(TAG, "Failed to fetch release config, re-trying in release mode.");
            updateTask2.awaitOnFinish$airborne_release();
            ReleaseConfigCallback releaseConfigCallback3 = this.rcCallback;
            if (releaseConfigCallback3 == null || (releaseConfig2 = releaseConfigCallback3.getReleaseConfig(true)) == null) {
                releaseConfig2 = this.releaseConfigTemplateUrl;
            }
            this.releaseConfigTemplateUrl = releaseConfig2;
            releaseConfigTryUpdate = tryUpdate(clientId, true, fileLock, lazyDownloadCallback);
        }
        logTimeTaken(jCurrentTimeMillis, "tryUpdate");
        return releaseConfigTryUpdate;
    }

    public static /* synthetic */ ReleaseConfig tryUpdate$default(ApplicationManager applicationManager, String str, boolean z, Object obj, LazyDownloadCallback lazyDownloadCallback, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            lazyDownloadCallback = null;
        }
        return applicationManager.tryUpdate(str, z, obj, lazyDownloadCallback);
    }

    @NotNull
    public final String getApplicationContent() throws ExecutionException, InterruptedException {
        this.loadWaitTask.get();
        return this.applicationContent;
    }

    @NotNull
    public final String getBundledIndexPath() {
        ReleaseConfig.PackageManifest pkg;
        ReleaseConfig.Split index;
        String filePath;
        ReleaseConfig releaseConfig = this.releaseConfig;
        return (releaseConfig == null || (pkg = releaseConfig.getPkg()) == null || (index = pkg.getIndex()) == null || (filePath = index.getFilePath()) == null) ? "" : filePath;
    }

    @NotNull
    public final String getIndexBundlePath() {
        while (!this.indexPathWaitTask.isDone()) {
            try {
                Context context = this.ctx;
                context.getClass();
                context.wait();
            } catch (Exception unused) {
            }
        }
        return this.indexFolderPath;
    }

    public final boolean getShouldUpdate() {
        return this.shouldUpdate;
    }

    public final void loadApplication(@NotNull String unSanitizedClientId, LazyDownloadCallback lazyDownloadCallback) {
        unSanitizedClientId.getClass();
        INSTANCE.doAsync(new d(1, this, unSanitizedClientId, lazyDownloadCallback));
    }

    @NotNull
    public final String readResourceByName(@NotNull String name) {
        String resourceByFileName;
        ReleaseConfig.ResourceManifest resources;
        ReleaseConfig.Split resource;
        name.getClass();
        ReleaseConfig releaseConfig = this.releaseConfig;
        String filePath = (releaseConfig == null || (resources = releaseConfig.getResources()) == null || (resource = resources.getResource(name)) == null) ? null : resource.getFilePath();
        return (filePath == null || (resourceByFileName = readResourceByFileName(filePath)) == null) ? "" : resourceByFileName;
    }

    @NotNull
    public final String readSplit(@NotNull String fileName) throws IOException {
        fileName.getClass();
        BufferedInputStream splitAsStream = readSplitAsStream(fileName);
        try {
            String str = new String(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(splitAsStream), Charsets.UTF_8);
            splitAsStream.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(splitAsStream, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final File readSplitAsFile(@NotNull String fileName) throws IOException {
        fileName.getClass();
        BufferedInputStream splitAsStream = readSplitAsStream(fileName);
        int iV = StringsKt.V(fileName, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        File fileCreateTempFile = File.createTempFile(iV > 0 ? fileName.substring(0, iV) : fileName, iV > 0 ? fileName.substring(iV) : AbstractFileStore.TMP_SUFFIX, this.ctx.getCacheDir());
        try {
            fileCreateTempFile.getClass();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile), 8192);
            try {
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.k(splitAsStream, bufferedOutputStream);
                bufferedOutputStream.close();
                splitAsStream.close();
                return fileCreateTempFile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(bufferedOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(splitAsStream, th3);
                throw th4;
            }
        }
    }

    @NotNull
    public final BufferedInputStream readSplitAsStream(@NotNull String fileName) {
        fileName.getClass();
        return readFileAsStream("package/" + fileName);
    }

    public final void setReleaseConfigCallback(@NotNull ReleaseConfigCallback rcCallback) {
        rcCallback.getClass();
        this.rcCallback = rcCallback;
    }

    public final void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public final void setShouldUpdate(boolean z) {
        this.shouldUpdate = z;
    }

    private final void trackError(String label, JSONObject value) {
        trackGeneric(label, value, "error");
    }

    public /* synthetic */ ApplicationManager(Context context, String str, OTAServices oTAServices, String str2, Map map, Function1 function1, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, oTAServices, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : map, (i2 & 32) != 0 ? null : function1, (i2 & 64) != 0 ? true : z);
    }

    @NotNull
    public final String readSplits(@NotNull String fileNames) throws JSONException {
        fileNames.getClass();
        JSONArray jSONArray = new JSONArray(fileNames);
        IntRange intRangeK = kotlin.ranges.r.k(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(b0.q(intRangeK, 10));
        Iterator it = intRangeK.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getString(((k0) it).nextInt()));
        }
        JSONObject splits = readSplits(arrayList);
        String string = splits == null ? splits.toString() : JSONObjectInstrumentation.toString(splits);
        string.getClass();
        return string;
    }

    @NotNull
    public final String readReleaseConfig() {
        String strSerialize;
        ReleaseConfig releaseConfig = this.releaseConfig;
        return (releaseConfig == null || (strSerialize = releaseConfig.serialize()) == null) ? "" : strSerialize;
    }
}
