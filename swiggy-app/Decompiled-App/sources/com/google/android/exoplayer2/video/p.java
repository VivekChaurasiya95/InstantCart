package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f19821e = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f19822a = -9223372036854775807L;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Choreographer f19823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19824d;

    public p() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i2 = x.f19759a;
        Handler handler = new Handler(looper, this);
        this.b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f19822a = j2;
        Choreographer choreographer = this.f19823c;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 0) {
            try {
                this.f19823c = Choreographer.getInstance();
                return true;
            } catch (RuntimeException e2) {
                com.google.android.exoplayer2.util.b.r("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e2);
                return true;
            }
        }
        if (i2 == 1) {
            Choreographer choreographer = this.f19823c;
            if (choreographer != null) {
                int i3 = this.f19824d + 1;
                this.f19824d = i3;
                if (i3 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        } else {
            if (i2 != 2) {
                return false;
            }
            Choreographer choreographer2 = this.f19823c;
            if (choreographer2 != null) {
                int i4 = this.f19824d - 1;
                this.f19824d = i4;
                if (i4 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.f19822a = -9223372036854775807L;
                    return true;
                }
            }
        }
        return true;
    }
}
