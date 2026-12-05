package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends MediaCodec.Callback {
    public final HandlerThread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f17920c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f17925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f17926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f17927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IllegalStateException f17930m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17919a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f17921d = new com.google.android.exoplayer2.audio.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f17922e = new com.google.android.exoplayer2.audio.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f17923f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f17924g = new ArrayDeque();

    public f(HandlerThread handlerThread) {
        this.b = handlerThread;
    }

    public final void a(MediaCodec mediaCodec) {
        synchronized (this.f17919a) {
            this.f17928k++;
            Handler handler = this.f17920c;
            int i2 = x.f19759a;
            handler.post(new androidx.work.impl.utils.c(12, this, mediaCodec));
        }
    }

    public final void b() {
        ArrayDeque arrayDeque = this.f17924g;
        if (!arrayDeque.isEmpty()) {
            this.f17926i = (MediaFormat) arrayDeque.getLast();
        }
        com.google.android.exoplayer2.audio.b bVar = this.f17921d;
        bVar.f16937a = 0;
        bVar.b = -1;
        bVar.f16938c = 0;
        com.google.android.exoplayer2.audio.b bVar2 = this.f17922e;
        bVar2.f16937a = 0;
        bVar2.b = -1;
        bVar2.f16938c = 0;
        this.f17923f.clear();
        arrayDeque.clear();
        this.f17927j = null;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f17919a) {
            this.f17927j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i2) {
        synchronized (this.f17919a) {
            this.f17921d.a(i2);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i2, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f17919a) {
            try {
                MediaFormat mediaFormat = this.f17926i;
                if (mediaFormat != null) {
                    this.f17922e.a(-2);
                    this.f17924g.add(mediaFormat);
                    this.f17926i = null;
                }
                this.f17922e.a(i2);
                this.f17923f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f17919a) {
            this.f17922e.a(-2);
            this.f17924g.add(mediaFormat);
            this.f17926i = null;
        }
    }
}
