package in.juspay.hypersdk.analytics;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.w1;
import com.appsflyer.AppsFlyerProperties;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.airborne.services.Workspace;
import in.juspay.hyper.core.ExecutorManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class LogSessioniserExp {
    private final LogConfig logConfig;
    private final LogPusherExp logPusherExp;
    private final LogWorkspace logWorkspace;
    private TimerTask moveToPusher;

    @NonNull
    private String rawLogsrequestId = LogUtils.generateUUID().replace("-", "");

    @NonNull
    private Timer moveToPusherTimer = new Timer();

    @NonNull
    private final AtomicInteger batchNumber = new AtomicInteger(0);
    private boolean tempFlipDone = false;

    @NonNull
    private final AtomicBoolean pushFileCreated = new AtomicBoolean(false);

    @NonNull
    private LoggerState loggerState = LoggerState.IDLE;

    @NonNull
    private ConcurrentHashMap<String, FileOutputStream> fosMap = new ConcurrentHashMap<>();

    @NonNull
    private ConcurrentHashMap<String, ArrayList<String>> currentFilesObj = new ConcurrentHashMap<>();

    @NonNull
    private final ConcurrentLinkedQueue<String> filesObj = new ConcurrentLinkedQueue<>();

    @NonNull
    private final ConcurrentHashMap<String, androidx.core.util.b> logsCount = new ConcurrentHashMap<>();

    public class LogSessioniserTimerTask extends TimerTask {
        private LogSessioniserTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (LogSessioniserExp.this.logConfig.shouldPush && LogUtils.isMinMemoryAvailable(LogSessioniserExp.this.logConfig).booleanValue()) {
                ExecutorManager.runOnLogSessioniserThread(new h(LogSessioniserExp.this, 0));
            }
        }
    }

    public LogSessioniserExp(@NonNull Workspace workspace, @NonNull LogConfig logConfig, @NonNull LogPusherExp logPusherExp) {
        this.logWorkspace = new LogWorkspace(workspace);
        this.logConfig = logConfig;
        this.logPusherExp = logPusherExp;
    }

    public static /* synthetic */ void access$200(LogSessioniserExp logSessioniserExp) {
        logSessioniserExp.pushToPusher();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f5 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:29:0x0101 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0107 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0115 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x013c A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0146 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x014a A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0176 A[Catch: Exception -> 0x0212, TRY_ENTER, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0181 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x0186 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0190 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0195 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x019c A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b7 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d7 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e1 A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01fe A[Catch: Exception -> 0x0212, TryCatch #0 {Exception -> 0x0212, blocks: (B:2:0x0000, B:7:0x0013, B:10:0x0022, B:12:0x002c, B:14:0x003f, B:16:0x0049, B:18:0x004d, B:20:0x005c, B:24:0x00ed, B:26:0x00f5, B:29:0x0101, B:31:0x0107, B:33:0x0122, B:35:0x013c, B:37:0x0146, B:39:0x0157, B:41:0x015f, B:43:0x0163, B:38:0x014a, B:32:0x0115, B:45:0x016c, B:48:0x0176, B:50:0x0181, B:54:0x018c, B:56:0x0190, B:59:0x01a0, B:62:0x01d2, B:64:0x01db, B:66:0x01e1, B:67:0x01f2, B:69:0x01fe, B:70:0x020f, B:63:0x01d7, B:57:0x0195, B:53:0x0186, B:58:0x019c, B:60:0x01b7, B:22:0x008d, B:23:0x00bd), top: B:73:0x0000 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01e1, please report this as an issue */
    private void addToLogs(String str, String str2, JSONObject jSONObject) {
        String str3;
        String str4;
        FileOutputStream fileOutputStream;
        String string;
        byte[] bytes;
        androidx.core.util.b bVar;
        int iIntValue;
        int batchNum;
        Object obj;
        Object obj2;
        StringBuilder sb;
        ArrayList<String> arrayList;
        androidx.core.util.b bVar2;
        Object obj3;
        try {
            String str5 = this.logConfig.fileFormat.equals("ndJson") ? ".ndjson" : ".dat";
            int i2 = 1;
            if (this.currentFilesObj.containsKey(str)) {
                ArrayList<String> arrayList2 = this.currentFilesObj.get(str);
                if (arrayList2 != null) {
                    str4 = arrayList2.get(arrayList2.size() - 1);
                    if (this.logsCount.get(str4) != null && (bVar2 = this.logsCount.get(str4)) != null && (obj3 = bVar2.f9858a) != null && ((Integer) obj3).intValue() >= this.logConfig.maxLogsPerPush) {
                        str3 = "logs-" + str + '-' + str2 + '-' + String.format(Locale.US, "%03d", Integer.valueOf(this.batchNumber.incrementAndGet())) + str5;
                    }
                    if (this.fosMap.containsKey(str4)) {
                        fileOutputStream = this.fosMap.get(str4);
                    } else {
                        fileOutputStream = null;
                    }
                    if (fileOutputStream == null) {
                        LogWorkspace logWorkspace = this.logWorkspace;
                        if (this.tempFlipDone) {
                            sb = new StringBuilder();
                            sb.append("original/");
                            sb.append(str4);
                        } else {
                            sb = new StringBuilder();
                            sb.append("temp/");
                            sb.append(str4);
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(logWorkspace.open(sb.toString()), true);
                        this.fosMap.put(str4, fileOutputStream2);
                        if (this.currentFilesObj.containsKey(str)) {
                            arrayList = this.currentFilesObj.get(str);
                            if (arrayList != null) {
                                arrayList.add(str4);
                            }
                        } else {
                            ArrayList<String> arrayList3 = new ArrayList<>();
                            arrayList3.add(str4);
                            this.currentFilesObj.put(str, arrayList3);
                        }
                        if (this.pushFileCreated.get() && !this.tempFlipDone) {
                            ExecutorManager.runOnBackgroundThread(new h(this, i2));
                        }
                        fileOutputStream = fileOutputStream2;
                    }
                    if (this.logsCount.containsKey(str4)) {
                        bVar = this.logsCount.get(str4);
                        iIntValue = 0;
                        if (bVar != null) {
                            obj = bVar.f9858a;
                            if (obj == null) {
                                iIntValue = ((Integer) obj).intValue();
                            }
                            obj2 = bVar.b;
                            if (obj2 == null) {
                                batchNum = LogPusherExp.getBatchNum(str4);
                            } else {
                                batchNum = ((Integer) obj2).intValue();
                            }
                        } else {
                            batchNum = LogPusherExp.getBatchNum(str4);
                        }
                        this.logsCount.put(str4, new androidx.core.util.b(Integer.valueOf(iIntValue + 1), Integer.valueOf(batchNum)));
                        jSONObject.put("batch_number", batchNum);
                    } else {
                        int batchNum2 = LogPusherExp.getBatchNum(str4);
                        this.logsCount.put(str4, new androidx.core.util.b(1, Integer.valueOf(batchNum2)));
                        jSONObject.put("batch_number", batchNum2);
                    }
                    if (jSONObject == null) {
                        string = jSONObject.toString();
                    } else {
                        string = JSONObjectInstrumentation.toString(jSONObject);
                    }
                    if (str4.contains(".ndjson")) {
                        string = string + '\n';
                    }
                    bytes = string.getBytes(StandardCharsets.UTF_8);
                    if (str4.contains(".dat")) {
                        fileOutputStream.write(ByteBuffer.allocate(4).putInt(bytes.length).array());
                    }
                    fileOutputStream.write(bytes);
                }
                str3 = "logs-" + str + '-' + str2 + '-' + String.format(Locale.US, "%03d", Integer.valueOf(this.batchNumber.incrementAndGet())) + str5;
            } else {
                str3 = "logs-" + str + '-' + str2 + '-' + String.format(Locale.US, "%03d", Integer.valueOf(this.batchNumber.incrementAndGet())) + str5;
            }
            str4 = str3;
            if (this.fosMap.containsKey(str4)) {
                fileOutputStream = this.fosMap.get(str4);
            } else {
                fileOutputStream = null;
            }
            if (fileOutputStream == null) {
                LogWorkspace logWorkspace2 = this.logWorkspace;
                if (this.tempFlipDone) {
                    sb = new StringBuilder();
                    sb.append("temp/");
                    sb.append(str4);
                } else {
                    sb = new StringBuilder();
                    sb.append("original/");
                    sb.append(str4);
                }
                FileOutputStream fileOutputStream3 = new FileOutputStream(logWorkspace2.open(sb.toString()), true);
                this.fosMap.put(str4, fileOutputStream3);
                if (this.currentFilesObj.containsKey(str)) {
                    arrayList = this.currentFilesObj.get(str);
                    if (arrayList != null) {
                        arrayList.add(str4);
                    }
                } else {
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    arrayList4.add(str4);
                    this.currentFilesObj.put(str, arrayList4);
                }
                if (this.pushFileCreated.get()) {
                    ExecutorManager.runOnBackgroundThread(new h(this, i2));
                }
                fileOutputStream = fileOutputStream3;
            }
            if (this.logsCount.containsKey(str4)) {
                bVar = this.logsCount.get(str4);
                iIntValue = 0;
                if (bVar != null) {
                    obj = bVar.f9858a;
                    if (obj == null) {
                        iIntValue = ((Integer) obj).intValue();
                    }
                    obj2 = bVar.b;
                    if (obj2 == null) {
                        batchNum = LogPusherExp.getBatchNum(str4);
                    } else {
                        batchNum = ((Integer) obj2).intValue();
                    }
                } else {
                    batchNum = LogPusherExp.getBatchNum(str4);
                }
                this.logsCount.put(str4, new androidx.core.util.b(Integer.valueOf(iIntValue + 1), Integer.valueOf(batchNum)));
                jSONObject.put("batch_number", batchNum);
            } else {
                int batchNum3 = LogPusherExp.getBatchNum(str4);
                this.logsCount.put(str4, new androidx.core.util.b(1, Integer.valueOf(batchNum3)));
                jSONObject.put("batch_number", batchNum3);
            }
            if (jSONObject == null) {
                string = jSONObject.toString();
            } else {
                string = JSONObjectInstrumentation.toString(jSONObject);
            }
            if (str4.contains(".ndjson")) {
                string = string + '\n';
            }
            bytes = string.getBytes(StandardCharsets.UTF_8);
            if (str4.contains(".dat")) {
                fileOutputStream.write(ByteBuffer.allocate(4).putInt(bytes.length).array());
            }
            fileOutputStream.write(bytes);
        } catch (Exception unused) {
        }
    }

    private void getAllTempFiles(JSONObject jSONObject) {
        Iterator<String> it = this.filesObj.iterator();
        while (it.hasNext()) {
            try {
                jSONObject.put(it.next(), "");
            } catch (Exception unused) {
            }
        }
        Iterator<Map.Entry<String, ArrayList<String>>> it2 = this.currentFilesObj.entrySet().iterator();
        while (it2.hasNext()) {
            try {
                Iterator<String> it3 = it2.next().getValue().iterator();
                while (it3.hasNext()) {
                    jSONObject.put(it3.next(), "");
                }
            } catch (Exception unused2) {
            }
        }
    }

    private JSONArray getLogChannels(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) && jSONObject.has(AppsFlyerProperties.CHANNEL)) {
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            jSONArrayOptJSONArray.put(jSONObject.optString(AppsFlyerProperties.CHANNEL, "default"));
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            return jSONArrayOptJSONArray;
        }
        try {
            if (this.logConfig.defaultChannels != null) {
                JSONArray jSONArray2 = this.logConfig.defaultChannels;
                jSONArray = new JSONArray(jSONArray2 == null ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2));
            } else {
                jSONArray = new JSONArray();
            }
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        jSONArray.put("default");
        return jSONArray;
    }

    private int getLogCount(String str) {
        Object obj;
        if (this.logsCount.get(str) == null) {
            File fileOpen = this.logWorkspace.open(str);
            if (fileOpen != null) {
                return this.logPusherExp.traverseTheFile(str, fileOpen);
            }
            return 0;
        }
        androidx.core.util.b bVar = this.logsCount.get(str);
        if (bVar != null && (obj = bVar.f9858a) != null) {
            return ((Integer) obj).intValue();
        }
        File fileOpen2 = this.logWorkspace.open(str);
        if (fileOpen2 != null) {
            return this.logPusherExp.traverseTheFile(str, fileOpen2);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addLogLine$1(JSONObject jSONObject) {
        if (this.logConfig.shouldPush) {
            JSONArray logChannels = getLogChannels(jSONObject);
            Set<String> channelNames = this.logPusherExp.getChannelNames();
            boolean z = LoggerState.BUFFERING.equals(this.loggerState) && shouldAllowLog(jSONObject);
            for (int i2 = 0; i2 < logChannels.length(); i2++) {
                if (z) {
                    try {
                        String string = logChannels.getString(i2);
                        if (channelNames.contains(string)) {
                            String str = "logs-" + string + "-" + this.rawLogsrequestId + String.format(Locale.US, "-%03d", Integer.valueOf(this.batchNumber.incrementAndGet())) + "-0001" + (this.logConfig.fileFormat.equals("ndJson") ? ".ndjson" : ".dat");
                            try {
                                jSONObject.put("batch_number", this.batchNumber.get());
                            } catch (Exception unused) {
                            }
                            File fileOpen = this.logWorkspace.open("original/" + str);
                            LogUtils.writeLogToFileExp(jSONObject, fileOpen);
                            File fileOpen2 = this.logWorkspace.open(str);
                            if (fileOpen != null && fileOpen2 != null) {
                                fileOpen.renameTo(fileOpen2);
                            }
                            this.logPusherExp.addLogLines(string, str);
                        }
                    } catch (Exception unused2) {
                    }
                } else {
                    String string2 = logChannels.getString(i2);
                    if (channelNames.contains(string2)) {
                        addToLogs(string2, this.rawLogsrequestId, jSONObject);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pushToPusher$3(ConcurrentHashMap concurrentHashMap, boolean z) {
        StringBuilder sb;
        File fileOpen;
        if (LoggerState.BUFFERING.equals(this.loggerState)) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ArrayList<String> arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                ArrayList arrayList2 = new ArrayList();
                for (String str : arrayList) {
                    int iLastIndexOf = str.lastIndexOf(46);
                    String str2 = str.substring(0, iLastIndexOf) + String.format(Locale.US, "-%04d", Integer.valueOf(getLogCount(str))) + str.substring(iLastIndexOf);
                    File fileOpen2 = this.logWorkspace.open("temp/".concat(str));
                    File fileOpen3 = this.logWorkspace.open("temp/".concat(str2));
                    if (fileOpen2 != null && fileOpen2.exists()) {
                        if (fileOpen3 != null) {
                            fileOpen2.renameTo(fileOpen3);
                        }
                        arrayList2.add(str2);
                    }
                }
                this.filesObj.addAll(arrayList2);
            }
        }
        if (LoggerState.PUSHING.equals(this.loggerState)) {
            try {
                for (String str3 : this.filesObj) {
                    File fileOpen4 = this.logWorkspace.open("temp/" + str3);
                    if (fileOpen4 != null && fileOpen4.exists() && (fileOpen = this.logWorkspace.open(str3)) != null) {
                        fileOpen4.renameTo(fileOpen);
                    }
                }
            } catch (Exception unused) {
            }
            Iterator it2 = concurrentHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                try {
                    for (String str4 : (ArrayList) ((Map.Entry) it2.next()).getValue()) {
                        LogWorkspace logWorkspace = this.logWorkspace;
                        if (z) {
                            sb = new StringBuilder();
                            sb.append("temp/");
                            sb.append(str4);
                        } else {
                            sb = new StringBuilder();
                            sb.append("original/");
                            sb.append(str4);
                        }
                        File fileOpen5 = logWorkspace.open(sb.toString());
                        if (fileOpen5 != null && fileOpen5.exists()) {
                            int iLastIndexOf2 = str4.lastIndexOf(46);
                            File fileOpen6 = this.logWorkspace.open(str4.substring(0, iLastIndexOf2) + String.format(Locale.US, "-%04d", Integer.valueOf(getLogCount(str4))) + str4.substring(iLastIndexOf2));
                            if (fileOpen6 != null) {
                                fileOpen5.renameTo(fileOpen6);
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPushing$2() {
        LoggerState loggerState = LoggerState.PUSHING;
        if (loggerState.equals(this.loggerState)) {
            return;
        }
        this.pushFileCreated.set(true);
        updatePushFile();
        synchronized (this.loggerState) {
            this.loggerState = loggerState;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopLogSessioniserOnTerminate$0() {
        try {
            TimerTask timerTask = this.moveToPusher;
            if (timerTask != null) {
                timerTask.cancel();
            }
            this.moveToPusherTimer.cancel();
            if (this.logConfig.shouldPush) {
                pushToPusher();
            }
            this.loggerState = LoggerState.TERMINATED;
        } catch (Exception unused) {
        }
        LogPusherExp logPusherExp = this.logPusherExp;
        Objects.requireNonNull(logPusherExp);
        ExecutorManager.runOnLogPusherThread(new e(logPusherExp, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushToPusher() {
        boolean z;
        this.rawLogsrequestId = LogUtils.generateUUID().replace("-", "");
        Iterator<Map.Entry<String, FileOutputStream>> it = this.fosMap.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().close();
            } catch (Exception unused) {
            }
        }
        this.fosMap = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap = this.currentFilesObj;
        this.currentFilesObj = new ConcurrentHashMap<>();
        synchronized (this.loggerState) {
            try {
                if (!LoggerState.PUSHING.equals(this.loggerState) || this.tempFlipDone) {
                    z = false;
                } else {
                    z = true;
                    this.tempFlipDone = true;
                }
                ExecutorManager.runOnBackgroundThread(new w1(this, concurrentHashMap, z, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean shouldAllowLog(JSONObject jSONObject) {
        JSONArray jSONArray = this.logConfig.allowWhileBuffering;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (jSONObject.has(next)) {
                            JSONArray jSONArray2 = jSONObject2.getJSONArray(next);
                            int i3 = 0;
                            while (true) {
                                if (i3 < jSONArray2.length()) {
                                    if (!Objects.equals(jSONArray2.get(i3), jSONObject.get(next))) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
                continue;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePushFile() {
        File fileOpen = this.logWorkspace.open("temp/push.json");
        if (fileOpen != null) {
            JSONObject jSONObject = new JSONObject();
            if (fileOpen.exists()) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileOpen);
                    try {
                        byte[] bArr = new byte[(int) fileOpen.length()];
                        fileInputStream.read(bArr);
                        JSONObject jSONObject2 = new JSONObject(new String(bArr));
                        try {
                            fileInputStream.close();
                        } catch (Exception unused) {
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                }
            }
            getAllTempFiles(jSONObject);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileOpen);
                try {
                    fileOutputStream.write(JSONObjectInstrumentation.toString(jSONObject).getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Exception unused3) {
            }
        }
    }

    public void addLogLine(JSONObject jSONObject) {
        ExecutorManager.runOnLogSessioniserThread(new com.moengage.campaigns.core.internal.ulink.d(15, this, jSONObject));
    }

    public void startLogSessioniser() {
        if (LoggerState.PUSHING.equals(this.loggerState)) {
            return;
        }
        this.loggerState = LoggerState.BUFFERING;
        try {
            this.logPusherExp.startLogPusher();
            this.logWorkspace.open("temp/").mkdirs();
            this.logWorkspace.open("original/").mkdirs();
            this.moveToPusherTimer = new Timer();
            LogSessioniserTimerTask logSessioniserTimerTask = new LogSessioniserTimerTask();
            this.moveToPusher = logSessioniserTimerTask;
            this.moveToPusherTimer.scheduleAtFixedRate(logSessioniserTimerTask, 0L, this.logConfig.logSessioniseInterval);
        } catch (Exception unused) {
        }
    }

    public void startPushing() {
        ExecutorManager.runOnLogSessioniserThread(new h(this, 2));
    }

    public void stopLogSessioniserOnTerminate() {
        ExecutorManager.runOnLogSessioniserThread(new h(this, 3));
    }
}
