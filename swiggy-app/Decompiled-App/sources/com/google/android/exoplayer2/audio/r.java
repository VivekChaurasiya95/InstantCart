package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f17044a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17048f;

    public r(AudioTrack audioTrack) {
        if (com.google.android.exoplayer2.util.x.f19759a >= 19) {
            this.f17044a = new q(audioTrack);
            a();
        } else {
            this.f17044a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.f17044a != null) {
            b(0);
        }
    }

    public final void b(int i2) {
        this.b = i2;
        if (i2 == 0) {
            this.f17047e = 0L;
            this.f17048f = -1L;
            this.f17045c = System.nanoTime() / 1000;
            this.f17046d = 10000L;
            return;
        }
        if (i2 == 1) {
            this.f17046d = 10000L;
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.f17046d = 10000000L;
        } else if (i2 == 4) {
            this.f17046d = 500000L;
        } else {
            kotlinx.io.a.z();
        }
    }
}
