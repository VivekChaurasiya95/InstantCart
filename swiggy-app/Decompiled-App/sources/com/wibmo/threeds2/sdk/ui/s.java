package com.wibmo.threeds2.sdk.ui;

import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Looper.prepare();
            t.f27274a = new Handler();
            Looper.loop();
        } catch (Throwable th) {
            LogInstrumentation.e("wibmo.3dssdk.UIUtil", "Error: " + th, th);
        }
    }
}
