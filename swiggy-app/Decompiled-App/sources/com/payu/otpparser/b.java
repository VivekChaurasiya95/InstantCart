package com.payu.otpparser;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f25146a = Log.isLoggable("PAYU-OTP", 2);

    public static void a(String str) {
        if (f25146a) {
            LogInstrumentation.v("PAYU-OTP", str);
        }
    }
}
