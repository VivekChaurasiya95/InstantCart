package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f16941a;

    public b0(c0 c0Var) {
        this.f16941a = c0Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i2) {
        com.google.android.exoplayer2.f0 f0Var;
        c0 c0Var = this.f16941a;
        com.google.android.exoplayer2.util.c.i(audioTrack == c0Var.f16955c.u);
        d0 d0Var = c0Var.f16955c;
        com.google.android.gms.auth.api.signin.internal.h hVar = d0Var.r;
        if (hVar == null || !d0Var.U || (f0Var = ((g0) hVar.b).w2) == null) {
            return;
        }
        f0Var.f17813a.f17889h.c(2);
    }

    public final void onTearDown(AudioTrack audioTrack) {
        com.google.android.exoplayer2.f0 f0Var;
        c0 c0Var = this.f16941a;
        com.google.android.exoplayer2.util.c.i(audioTrack == c0Var.f16955c.u);
        d0 d0Var = c0Var.f16955c;
        com.google.android.gms.auth.api.signin.internal.h hVar = d0Var.r;
        if (hVar == null || !d0Var.U || (f0Var = ((g0) hVar.b).w2) == null) {
            return;
        }
        f0Var.f17813a.f17889h.c(2);
    }
}
