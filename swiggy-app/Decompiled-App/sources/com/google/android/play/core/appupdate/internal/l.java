package com.google.android.play.core.appupdate.internal;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22644a;
    public String b;

    public l(String str, int i2) {
        this.f22644a = i2;
        switch (i2) {
            case 1:
                this.b = w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat(str);
                break;
            case 2:
                this.b = str;
                break;
            default:
                this.b = w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat(str);
                break;
        }
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                LogInstrumentation.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = androidx.camera.camera2.internal.l.p(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return w.m(str, " : ", str2);
    }

    public static String g(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                LogInstrumentation.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = androidx.camera.camera2.internal.l.p(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return w.m(str, " : ", str2);
    }

    public void a(String str, Object... objArr) {
        switch (this.f22644a) {
            case 0:
                if (Log.isLoggable("PlayCore", 3)) {
                    LogInstrumentation.d("PlayCore", f(this.b, str, objArr));
                }
                break;
            default:
                if (Log.isLoggable("PlayCore", 3)) {
                    LogInstrumentation.d("PlayCore", g(this.b, str, objArr));
                }
                break;
        }
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            LogInstrumentation.e("PlayCore", g(this.b, str, objArr));
        }
    }

    public void c(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            LogInstrumentation.e("PlayCore", f(this.b, str, objArr), remoteException);
        }
    }

    public void d(String str, Object... objArr) {
        switch (this.f22644a) {
            case 0:
                if (Log.isLoggable("PlayCore", 4)) {
                    LogInstrumentation.i("PlayCore", f(this.b, str, objArr));
                }
                break;
            default:
                if (Log.isLoggable("PlayCore", 4)) {
                    LogInstrumentation.i("PlayCore", g(this.b, str, objArr));
                }
                break;
        }
    }

    public void e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            LogInstrumentation.w("PlayCore", g(this.b, str, objArr));
        }
    }

    public String toString() {
        switch (this.f22644a) {
            case 2:
                return androidx.camera.camera2.internal.l.t(new StringBuilder("<"), this.b, '>');
            default:
                return super.toString();
        }
    }
}
