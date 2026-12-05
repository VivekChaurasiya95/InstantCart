package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f16954a = new Handler();
    public final b0 b = new b0(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f16955c;

    public c0(d0 d0Var) {
        this.f16955c = d0Var;
    }

    public final void a(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.b);
        this.f16954a.removeCallbacksAndMessages(null);
    }
}
