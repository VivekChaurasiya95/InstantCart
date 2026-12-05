package com.android.volley;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Locale;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14920a = Log.isLoggable("Volley", 2);
    public static final String b = p.class.getName();

    public static String a(String str, Object... objArr) {
        String string;
        String str2 = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i2 = 2; i2 < stackTrace.length; i2++) {
            if (!stackTrace[i2].getClassName().equals(b)) {
                String className = stackTrace[i2].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder sbZ = androidx.camera.camera2.internal.l.z(strSubstring.substring(strSubstring.lastIndexOf(36) + 1), CLConstants.DOT_SALT_DELIMETER);
                sbZ.append(stackTrace[i2].getMethodName());
                string = sbZ.toString();
                Locale locale = Locale.US;
                long id = Thread.currentThread().getId();
                StringBuilder sb = new StringBuilder("[");
                sb.append(id);
                sb.append("] ");
                sb.append(string);
                return androidx.camera.camera2.internal.l.v(sb, ComposeSessionReplayConstants.Formats.COLON_SPACE, str2);
            }
        }
        string = "<unknown>";
        Locale locale2 = Locale.US;
        long id2 = Thread.currentThread().getId();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(id2);
        sb2.append("] ");
        sb2.append(string);
        return androidx.camera.camera2.internal.l.v(sb2, ComposeSessionReplayConstants.Formats.COLON_SPACE, str2);
    }

    public static void b(String str, Object... objArr) {
        LogInstrumentation.d("Volley", a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        LogInstrumentation.e("Volley", a(str, objArr));
    }

    public static void d(String str, Object... objArr) {
        if (f14920a) {
            LogInstrumentation.v("Volley", a(str, objArr));
        }
    }
}
