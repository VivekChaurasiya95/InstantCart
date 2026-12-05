package com.google.android.play.integrity.internal;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22893a;

    public t(String str) {
        this.f22893a = defpackage.w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat(str);
    }

    public static String d(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                LogInstrumentation.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = androidx.camera.camera2.internal.l.p(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return defpackage.w.m(str, " : ", str2);
    }

    public final void a(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            LogInstrumentation.e("PlayCore", d(this.f22893a, str, objArr), remoteException);
        }
    }

    public final void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            LogInstrumentation.i("PlayCore", d(this.f22893a, str, objArr));
        }
    }

    public final void c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            LogInstrumentation.w("PlayCore", d(this.f22893a, str, objArr));
        }
    }
}
