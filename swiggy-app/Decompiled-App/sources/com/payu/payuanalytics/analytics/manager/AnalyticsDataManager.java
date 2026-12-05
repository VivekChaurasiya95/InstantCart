package com.payu.payuanalytics.analytics.manager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.payuanalytics.analytics.model.BaseAnalytics;
import com.payu.payuanalytics.analytics.network.UploadTask;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsUtil;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.Charsets;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.payu.payuanalytics.analytics.manager.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u0015J \u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010#\u001a\u00020$J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0002J\b\u0010'\u001a\u00020\u0015H\u0002J\b\u0010(\u001a\u00020\u0015H\u0002J\b\u0010)\u001a\u00020\u0015H\u0002J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/payu/payuanalytics/analytics/manager/AnalyticsDataManager;", "", LogCategory.CONTEXT, "Landroid/content/Context;", "baseAnalytics", "Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", "(Landroid/content/Context;Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;)V", "TAG", "", "getBaseAnalytics", "()Lcom/payu/payuanalytics/analytics/model/BaseAnalytics;", HexAttribute.HEX_ATTR_FILENAME, "isTimerCancelled", "", "mBufferLock", "mTimer", "Ljava/util/Timer;", "mainFileLocked", "mcontext", "sharedPrefKey", "cancelTimer", "", "copyBufferToFile", "Lorg/json/JSONArray;", "fileJsonArray", "bufferJsonArray", "log", APIConstants.BIN_INFO_ERROR_MESSAGE, "onEventsLoggedFailed", "onEventsLoggedSuccessful", "response", "Lokhttp3/Response;", "pushAllPendingEvents", "readFileInputStream", "mContext", "contextMode", "", "releaseFileLockAndResetTimer", "releaseLock", "resetTimer", "sendEventsToAnalyticsPortal", "setLock", "storeInBuffer", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AnalyticsDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BaseAnalytics f25204a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f25205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f25206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f25207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f25208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Timer f25209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f25210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25211i;

    /* JADX INFO: renamed from: com.payu.payuanalytics.analytics.manager.a$a */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/payu/payuanalytics/analytics/manager/AnalyticsDataManager$resetTimer$1", "Ljava/util/TimerTask;", "run", "", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AnalyticsDataManager.this.d();
        }
    }

    public AnalyticsDataManager(@NotNull final Context context, @NotNull BaseAnalytics baseAnalytics) {
        context.getClass();
        baseAnalytics.getClass();
        this.f25204a = baseAnalytics;
        this.b = q.a(AnalyticsDataManager.class).f();
        this.f25205c = context;
        this.f25206d = Intrinsics.i(baseAnalytics.getF25224c().getF25219d(), baseAnalytics.getF25226e());
        this.f25207e = Intrinsics.i(baseAnalytics.getF25224c().getF25219d(), PayUAnalyticsConstant.PA_ANALYTICS_BUFFER_KEY);
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.payu.payuanalytics.analytics.manager.c
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                AnalyticsDataManager.a(this.f25215a, context, defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    public static final void b(AnalyticsDataManager analyticsDataManager, String str) {
        analyticsDataManager.getClass();
        str.getClass();
        synchronized (analyticsDataManager) {
            try {
                try {
                    LogInstrumentation.d("a", Intrinsics.i(str, "if locked - "));
                    while (analyticsDataManager.f25210h) {
                    }
                    analyticsDataManager.f25210h = true;
                    PayUAnalyticsUtil payUAnalyticsUtil = PayUAnalyticsUtil.f25236a;
                    String strB = payUAnalyticsUtil.b(analyticsDataManager.f25205c, analyticsDataManager.f25206d, analyticsDataManager.f25207e);
                    JSONArray jSONArray = (strB == null || strB.equalsIgnoreCase("")) ? new JSONArray() : new JSONArray(strB);
                    jSONArray.put(new JSONObject(str));
                    LogInstrumentation.d("a", Intrinsics.i(jSONArray, "saving in buffer - "));
                    payUAnalyticsUtil.a(analyticsDataManager.f25205c, analyticsDataManager.f25206d, analyticsDataManager.f25207e, JSONArrayInstrumentation.toString(jSONArray));
                } catch (Exception e2) {
                    LogInstrumentation.d("a", Intrinsics.i(e2.getLocalizedMessage(), "storeinbuffer:Exception"));
                }
                analyticsDataManager.f25210h = false;
            } catch (Throwable th) {
                analyticsDataManager.f25210h = false;
                throw th;
            }
        }
    }

    public final JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                JSONArray jSONArray3 = new JSONArray(jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray));
                int length = jSONArray2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    jSONArray3.put(jSONArray2.getJSONObject(i2));
                }
                Context context = this.f25205c;
                if (context != null) {
                    fileOutputStreamOpenFileOutput = context.openFileOutput(this.f25206d, 0);
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    String string = JSONArrayInstrumentation.toString(jSONArray3);
                    string.getClass();
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    fileOutputStreamOpenFileOutput.write(bytes);
                    Context context2 = this.f25205c;
                    if (context2 != null) {
                        PayUAnalyticsUtil.f25236a.a(context2, this.f25206d, this.f25207e);
                    }
                }
                return jSONArray3;
            } catch (Exception e2) {
                LogInstrumentation.d("a", Intrinsics.i(e2.getLocalizedMessage(), "copyBufferToFile:Exception"));
                return jSONArray;
            }
        } finally {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e3) {
                    LogInstrumentation.d("a", Intrinsics.i(e3.getLocalizedMessage(), "copyBufferToFile:IOException"));
                }
            }
            this.f25210h = false;
        }
    }

    public final void c() {
        a();
        Timer timer = new Timer();
        this.f25209g = timer;
        this.f25211i = false;
        try {
            timer.schedule(new a(), this.f25204a.getF25227f());
        } catch (Exception e2) {
            LogInstrumentation.d(this.b, String.valueOf(e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[Catch: Exception -> 0x0057, TryCatch #2 {Exception -> 0x0057, blocks: (B:25:0x004b, B:27:0x0051, B:31:0x005e, B:36:0x0072, B:40:0x0084, B:41:0x008b, B:43:0x0091, B:45:0x00ac, B:47:0x00b3, B:48:0x00b6, B:34:0x006c, B:30:0x0059), top: B:80:0x004b }] */
    public final void d() {
        NetworkInfo activeNetworkInfo;
        Context context;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        String str = "";
        LogInstrumentation.d("a", "send events");
        while (this.f25208f) {
        }
        e();
        PayUAnalyticsUtil payUAnalyticsUtil = PayUAnalyticsUtil.f25236a;
        Context context2 = this.f25205c;
        Object systemService = context2 == null ? null : context2.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting() || (context = this.f25205c) == null) {
            this.f25208f = false;
            return;
        }
        try {
            String strA = a(context, this.f25206d, 0);
            if (strA != null) {
                try {
                    if (strA.equalsIgnoreCase("")) {
                        jSONArray2 = new JSONArray();
                    } else {
                        jSONArray2 = new JSONArray(strA);
                    }
                } catch (Exception e2) {
                    return;
                }
            } else {
                jSONArray2 = new JSONArray();
            }
            String strB = payUAnalyticsUtil.b(this.f25205c, this.f25206d, this.f25207e);
            if ((strB == null ? 0 : strB.length()) > 1) {
                this.f25210h = true;
                String strB2 = payUAnalyticsUtil.b(this.f25205c, this.f25206d, this.f25207e);
                if (strB2 != null) {
                    str = strB2;
                }
                jSONArray2 = a(jSONArray2, new JSONArray(str));
            }
            if (jSONArray.length() > 0) {
            }
        } finally {
            try {
                jSONArray = new JSONArray();
                PayUAnalyticsUtil payUAnalyticsUtil2 = PayUAnalyticsUtil.f25236a;
                String strB3 = payUAnalyticsUtil2.b(this.f25205c, this.f25206d, this.f25207e);
                if ((strB3 == null ? 0 : strB3.length()) > 1) {
                    this.f25210h = true;
                    String strB4 = payUAnalyticsUtil2.b(this.f25205c, this.f25206d, this.f25207e);
                    if (strB4 != null) {
                        str = strB4;
                    }
                    jSONArray = a(jSONArray, new JSONArray(str));
                }
                if (jSONArray.length() <= 0) {
                    LogInstrumentation.d("a", "cancel timer");
                    Timer timer = this.f25209g;
                    if (timer != null) {
                        timer.cancel();
                    }
                    this.f25208f = false;
                } else {
                    LogInstrumentation.d("a", Intrinsics.i(jSONArray, "uploading - "));
                    BaseAnalytics baseAnalytics = this.f25204a;
                    String string = JSONArrayInstrumentation.toString(jSONArray);
                    string.getClass();
                    new UploadTask(baseAnalytics, string, this.f25204a).a();
                }
            } catch (Exception e3) {
                LogInstrumentation.d("a", Intrinsics.i(e3.getLocalizedMessage(), "sendEventsToAnalyticsPortal:Exception"));
                b();
            }
        }
    }

    public final synchronized void e() {
        do {
        } while (this.f25208f);
        this.f25208f = true;
    }

    public final void b(String str) {
        new Thread(new b(this, str, 0)).start();
    }

    public final void b() {
        this.f25208f = false;
        String strB = PayUAnalyticsUtil.f25236a.b(this.f25205c, this.f25206d, this.f25207e);
        if ((strB != null ? strB.length() : 0) > 1) {
            c();
        }
    }

    public static final void a(AnalyticsDataManager analyticsDataManager, String str) {
        analyticsDataManager.getClass();
        str.getClass();
        while (analyticsDataManager.f25208f) {
        }
        analyticsDataManager.e();
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strA = analyticsDataManager.a(analyticsDataManager.f25205c, analyticsDataManager.f25206d, 0);
                JSONArray jSONArray = x.q(strA, "", true) ? new JSONArray() : new JSONArray(strA);
                Context context = analyticsDataManager.f25205c;
                FileOutputStream fileOutputStreamOpenFileOutput = context == null ? null : context.openFileOutput(analyticsDataManager.f25206d, 0);
                jSONArray.put(jSONArray.length(), jSONObject);
                if (fileOutputStreamOpenFileOutput != null) {
                    String string = JSONArrayInstrumentation.toString(jSONArray);
                    string.getClass();
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    fileOutputStreamOpenFileOutput.write(bytes);
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
                analyticsDataManager.f25208f = false;
            } catch (IOException e2) {
                LogInstrumentation.d("a", Intrinsics.i(e2.getLocalizedMessage(), "log:IOException"));
                analyticsDataManager.b(str);
                analyticsDataManager.f25208f = false;
            } catch (JSONException e3) {
                LogInstrumentation.d("a", Intrinsics.i(e3.getLocalizedMessage(), "log:JSONException"));
                analyticsDataManager.f25208f = false;
            } catch (Exception e4) {
                LogInstrumentation.d("a", Intrinsics.i(e4.getLocalizedMessage(), "log:Exception"));
                analyticsDataManager.f25208f = false;
            }
            analyticsDataManager.c();
        } catch (Throwable th) {
            analyticsDataManager.f25208f = false;
            analyticsDataManager.c();
            throw th;
        }
    }

    public final void a() {
        Timer timer = this.f25209g;
        if (timer == null || this.f25211i) {
            return;
        }
        timer.cancel();
        Timer timer2 = this.f25209g;
        if (timer2 != null) {
            timer2.purge();
        }
        this.f25211i = true;
    }

    @NotNull
    public final String a(Context context, @NotNull String str, int i2) {
        str.getClass();
        String strI = "";
        try {
            FileInputStream fileInputStreamOpenFileInput = null;
            if (!new File(context == null ? null : context.getFilesDir(), str).exists() && context != null) {
                context.openFileOutput(str, i2);
            }
            if (context != null) {
                fileInputStreamOpenFileInput = context.openFileInput(str);
            }
            if (fileInputStreamOpenFileInput == null) {
                return "";
            }
            while (true) {
                int i3 = fileInputStreamOpenFileInput.read();
                if (i3 != -1) {
                    strI = Intrinsics.i(Character.valueOf((char) i3), strI);
                } else {
                    fileInputStreamOpenFileInput.close();
                    return strI;
                }
            }
        } catch (FileNotFoundException e2) {
            LogInstrumentation.d("a", Intrinsics.i(e2.getLocalizedMessage(), "readFileInputStream:FileNotFoundException"));
            return strI;
        } catch (IOException e3) {
            LogInstrumentation.d("a", Intrinsics.i(e3.getLocalizedMessage(), "readFileInputStream:IOException"));
            return strI;
        } catch (Exception e4) {
            LogInstrumentation.d("a", Intrinsics.i(e4.getLocalizedMessage(), "readFileInputStream:Exception"));
            return strI;
        }
    }

    public final void a(@NotNull String str) {
        str.getClass();
        if (this.f25208f) {
            b(str);
        } else {
            Executors.newSingleThreadExecutor().submit(new b(this, str, 1));
        }
    }

    public static final void a(AnalyticsDataManager analyticsDataManager, Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        analyticsDataManager.getClass();
        context.getClass();
        while (analyticsDataManager.f25208f) {
        }
        analyticsDataManager.e();
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = analyticsDataManager.f25205c.openFileOutput(analyticsDataManager.f25206d, 0);
            PayUAnalyticsUtil payUAnalyticsUtil = PayUAnalyticsUtil.f25236a;
            String strB = payUAnalyticsUtil.b(analyticsDataManager.f25205c, analyticsDataManager.f25206d, analyticsDataManager.f25207e);
            if ((strB == null ? 0 : strB.length()) > 0) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray(String.valueOf(payUAnalyticsUtil.b(analyticsDataManager.f25205c, analyticsDataManager.f25206d, analyticsDataManager.f25207e)));
                int length = jSONArray2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    jSONArray.put(jSONArray.length(), jSONArray2.getJSONObject(i2));
                }
                String string = JSONArrayInstrumentation.toString(jSONArray);
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                bytes.getClass();
                fileOutputStreamOpenFileOutput.write(bytes);
                PayUAnalyticsUtil.f25236a.a(context, analyticsDataManager.f25206d, analyticsDataManager.f25207e);
            }
            fileOutputStreamOpenFileOutput.close();
        } catch (IOException e2) {
            LogInstrumentation.d("a", Intrinsics.i(e2.getLocalizedMessage(), "init:IOException"));
        } catch (Exception e3) {
            LogInstrumentation.d("a", Intrinsics.i(e3.getLocalizedMessage(), "init:Exception"));
        }
        analyticsDataManager.f25208f = false;
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
