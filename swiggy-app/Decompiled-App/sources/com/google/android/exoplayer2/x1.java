package com.google.android.exoplayer2;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19917a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f19918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioManager f19919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.i0 f19920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19923h;

    public x1(Context context, Handler handler, b0 b0Var) {
        Context applicationContext = context.getApplicationContext();
        this.f19917a = applicationContext;
        this.b = handler;
        this.f19918c = b0Var;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        com.google.android.exoplayer2.util.c.j(audioManager);
        this.f19919d = audioManager;
        this.f19921f = 3;
        this.f19922g = b(audioManager, 3);
        int i2 = this.f19921f;
        int i3 = 1;
        this.f19923h = com.google.android.exoplayer2.util.x.f19759a >= 23 ? audioManager.isStreamMute(i2) : b(audioManager, i2) == 0;
        androidx.appcompat.app.i0 i0Var = new androidx.appcompat.app.i0(this, i3);
        try {
            applicationContext.registerReceiver(i0Var, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f19920e = i0Var;
        } catch (RuntimeException e2) {
            com.google.android.exoplayer2.util.b.r("StreamVolumeManager", "Error registering stream volume receiver", e2);
        }
    }

    public static int b(AudioManager audioManager, int i2) {
        try {
            return audioManager.getStreamVolume(i2);
        } catch (RuntimeException e2) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i2);
            com.google.android.exoplayer2.util.b.r("StreamVolumeManager", sb.toString(), e2);
            return audioManager.getStreamMaxVolume(i2);
        }
    }

    public final int a() {
        if (com.google.android.exoplayer2.util.x.f19759a >= 28) {
            return this.f19919d.getStreamMinVolume(this.f19921f);
        }
        return 0;
    }

    public final void c(int i2) {
        if (this.f19921f == i2) {
            return;
        }
        this.f19921f = i2;
        d();
        e0 e0Var = this.f19918c.f17084a;
        x1 x1Var = e0Var.B;
        l lVar = new l(0, x1Var.a(), x1Var.f19919d.getStreamMaxVolume(x1Var.f19921f));
        if (lVar.equals(e0Var.i0)) {
            return;
        }
        e0Var.i0 = lVar;
        e0Var.f17199l.f(29, new androidx.camera.core.b0(lVar, 21));
    }

    public final void d() {
        final boolean zIsStreamMute;
        int i2 = this.f19921f;
        AudioManager audioManager = this.f19919d;
        final int iB = b(audioManager, i2);
        int i3 = this.f19921f;
        if (com.google.android.exoplayer2.util.x.f19759a >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i3);
        } else {
            zIsStreamMute = b(audioManager, i3) == 0;
        }
        if (this.f19922g == iB && this.f19923h == zIsStreamMute) {
            return;
        }
        this.f19922g = iB;
        this.f19923h = zIsStreamMute;
        this.f19918c.f17084a.f17199l.f(30, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.a0
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                ((m1) obj).onDeviceVolumeChanged(iB, zIsStreamMute);
            }
        });
    }
}
