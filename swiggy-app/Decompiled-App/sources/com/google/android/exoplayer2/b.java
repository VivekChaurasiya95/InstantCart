package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f17082a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.camera2.internal.u1 f17083c;

    public b(androidx.camera.camera2.internal.u1 u1Var, Handler handler, b0 b0Var) {
        this.f17083c = u1Var;
        this.b = handler;
        this.f17082a = b0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f17083c.b) {
            this.f17082a.f17084a.V0(-1, 3, false);
        }
    }
}
