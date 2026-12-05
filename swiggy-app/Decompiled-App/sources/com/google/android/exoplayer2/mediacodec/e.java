package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayDeque f17912g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f17913h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f17914a;
    public final HandlerThread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.f f17915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f17916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f17917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17918f;

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        androidx.camera.camera2.internal.compat.workaround.f fVar = new androidx.camera.camera2.internal.compat.workaround.f();
        this.f17914a = mediaCodec;
        this.b = handlerThread;
        this.f17917e = fVar;
        this.f17916d = new AtomicReference();
    }

    public static d b() {
        ArrayDeque arrayDeque = f17912g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new d();
                }
                return (d) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f17918f) {
            try {
                androidx.appcompat.app.f fVar = this.f17915c;
                fVar.getClass();
                fVar.removeCallbacksAndMessages(null);
                androidx.camera.camera2.internal.compat.workaround.f fVar2 = this.f17917e;
                synchronized (fVar2) {
                    fVar2.f1037a = false;
                }
                androidx.appcompat.app.f fVar3 = this.f17915c;
                fVar3.getClass();
                fVar3.obtainMessage(2).sendToTarget();
                synchronized (fVar2) {
                    while (!fVar2.f1037a) {
                        fVar2.wait();
                    }
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                kotlinx.io.a.v(e2);
            }
        }
    }
}
