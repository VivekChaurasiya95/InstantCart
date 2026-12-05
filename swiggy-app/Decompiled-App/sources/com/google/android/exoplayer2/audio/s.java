package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.newrelic.agent.android.util.Constants;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public long A;
    public long B;
    public long C;
    public boolean D;
    public long E;
    public long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f17049a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AudioTrack f17050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f17053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17060m;
    public Method n;
    public long o;
    public boolean p;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public long u;
    public int v;
    public int w;
    public long x;
    public long y;
    public long z;

    public s(com.airbnb.lottie.network.d dVar) {
        this.f17049a = dVar;
        if (com.google.android.exoplayer2.util.x.f19759a >= 18) {
            try {
                this.n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    public final long a() {
        AudioTrack audioTrack = this.f17050c;
        audioTrack.getClass();
        if (this.x != -9223372036854775807L) {
            return Math.min(this.A, this.z + ((((SystemClock.elapsedRealtime() * 1000) - this.x) * ((long) this.f17054g)) / Constants.Network.MAX_PAYLOAD_SIZE));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f17055h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.u = this.s;
            }
            playbackHeadPosition += this.u;
        }
        if (com.google.android.exoplayer2.util.x.f19759a <= 29) {
            if (playbackHeadPosition == 0 && this.s > 0 && playState == 3) {
                if (this.y == -9223372036854775807L) {
                    this.y = SystemClock.elapsedRealtime();
                }
                return this.s;
            }
            this.y = -9223372036854775807L;
        }
        if (this.s > playbackHeadPosition) {
            this.t++;
        }
        this.s = playbackHeadPosition;
        return playbackHeadPosition + (this.t << 32);
    }

    public final boolean b(long j2) {
        if (j2 > a()) {
            return true;
        }
        if (!this.f17055h) {
            return false;
        }
        AudioTrack audioTrack = this.f17050c;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 2 && a() == 0;
    }
}
