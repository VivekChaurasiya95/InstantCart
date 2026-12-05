package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f17071a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k[] f17078i;

    public y(o0 o0Var, int i2, int i3, int i4, int i5, int i6, int i7, int i8, k[] kVarArr) {
        this.f17071a = o0Var;
        this.b = i2;
        this.f17072c = i3;
        this.f17073d = i4;
        this.f17074e = i5;
        this.f17075f = i6;
        this.f17076g = i7;
        this.f17077h = i8;
        this.f17078i = kVarArr;
    }

    public final AudioTrack a(boolean z, g gVar, int i2) {
        int i3 = this.f17072c;
        try {
            AudioTrack audioTrackB = b(z, gVar, i2);
            int state = audioTrackB.getState();
            if (state == 1) {
                return audioTrackB;
            }
            try {
                audioTrackB.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.f17074e, this.f17075f, this.f17077h, this.f17071a, i3 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new AudioSink$InitializationException(0, this.f17074e, this.f17075f, this.f17077h, this.f17071a, i3 == 1, e2);
        }
    }

    public final AudioTrack b(boolean z, g gVar, int i2) {
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        int i4 = this.f17076g;
        int i5 = this.f17075f;
        int i6 = this.f17074e;
        if (i3 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : gVar.a()).setAudioFormat(d0.e(i6, i5, i4)).setTransferMode(1).setBufferSizeInBytes(this.f17077h).setSessionId(i2).setOffloadedPlayback(this.f17072c == 1).build();
        }
        if (i3 >= 21) {
            return new AudioTrack(z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : gVar.a(), d0.e(i6, i5, i4), this.f17077h, 1, i2);
        }
        int iW = com.google.android.exoplayer2.util.x.w(gVar.f16974c);
        if (i2 == 0) {
            return new AudioTrack(iW, this.f17074e, this.f17075f, this.f17076g, this.f17077h, 1);
        }
        return new AudioTrack(iW, this.f17074e, this.f17075f, this.f17076g, this.f17077h, 1, i2);
    }
}
