package com.oplus.flashbacksdk;

import android.os.IBinder;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f25081a;

    public k(m mVar) {
        this.f25081a = mVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f25081a.f25086e = false;
        LogInstrumentation.i("FlashViews", "onBinderDied.");
        synchronized (this.f25081a.b) {
            this.f25081a.b.notify();
        }
    }
}
