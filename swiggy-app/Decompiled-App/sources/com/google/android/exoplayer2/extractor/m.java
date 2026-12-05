package com.google.android.exoplayer2.extractor;

import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17312a = 0;

    public boolean a() {
        if (SystemClock.elapsedRealtime() - this.f17312a < 800) {
            LogInstrumentation.w("PDC", "pdc stopped req 1");
            return false;
        }
        this.f17312a = SystemClock.elapsedRealtime();
        return true;
    }
}
