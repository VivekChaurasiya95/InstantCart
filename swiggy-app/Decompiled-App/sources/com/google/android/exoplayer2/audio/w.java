package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17069a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17070c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(com.google.android.exoplayer2.upstream.cache.p pVar, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f17070c = pVar;
        this.b = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f17069a) {
            case 0:
                ConditionVariable conditionVariable = ((d0) this.f17070c).f16964h;
                AudioTrack audioTrack = (AudioTrack) this.b;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    return;
                } finally {
                    conditionVariable.open();
                }
            default:
                synchronized (((com.google.android.exoplayer2.upstream.cache.p) this.f17070c)) {
                    ((ConditionVariable) this.b).open();
                    com.google.android.exoplayer2.upstream.cache.p.a((com.google.android.exoplayer2.upstream.cache.p) this.f17070c);
                    ((com.google.android.exoplayer2.upstream.cache.p) this.f17070c).b.getClass();
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var, AudioTrack audioTrack) {
        super("ExoPlayer:AudioTrackReleaseThread");
        this.f17070c = d0Var;
        this.b = audioTrack;
    }
}
