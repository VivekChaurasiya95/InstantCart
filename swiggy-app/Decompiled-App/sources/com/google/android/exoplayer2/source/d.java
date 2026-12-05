package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18241f;

    public d(c2 c2Var, long j2, long j3) throws IOException {
        super(c2Var);
        boolean z = false;
        z = false;
        z = false;
        final int i2 = 1;
        if (c2Var.h() != 1) {
            final int i3 = z ? 1 : 0;
            throw new IOException(i3) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str = i3 != 0 ? i3 != 1 ? i3 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                    super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                }
            };
        }
        b2 b2VarM = c2Var.m(0, new b2(), 0L);
        long jMax = Math.max(0L, j2);
        if (!b2VarM.f17103l && jMax != 0 && !b2VarM.f17099h) {
            throw new IOException(i2) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str = i2 != 0 ? i2 != 1 ? i2 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                    super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                }
            };
        }
        long jMax2 = j3 == Long.MIN_VALUE ? b2VarM.n : Math.max(0L, j3);
        long j4 = b2VarM.n;
        if (j4 != -9223372036854775807L) {
            jMax2 = jMax2 > j4 ? j4 : jMax2;
            if (jMax > jMax2) {
                final int i4 = 2;
                throw new IOException(i4) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        String str = i4 != 0 ? i4 != 1 ? i4 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
                        super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
                    }
                };
            }
        }
        this.f18238c = jMax;
        this.f18239d = jMax2;
        this.f18240e = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (b2VarM.f17100i && (jMax2 == -9223372036854775807L || (j4 != -9223372036854775807L && jMax2 == j4))) {
            z = true;
        }
        this.f18241f = z;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        this.b.f(0, a2Var, z);
        long j2 = a2Var.f16861e - this.f18238c;
        long j3 = this.f18240e;
        a2Var.h(a2Var.f16858a, a2Var.b, 0, j3 != -9223372036854775807L ? j3 - j2 : -9223372036854775807L, j2, com.google.android.exoplayer2.source.ads.b.f18165f, false);
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        this.b.m(0, b2Var, 0L);
        long j3 = b2Var.q;
        long j4 = this.f18238c;
        b2Var.q = j3 + j4;
        b2Var.n = this.f18240e;
        b2Var.f17100i = this.f18241f;
        long j5 = b2Var.f17104m;
        if (j5 != -9223372036854775807L) {
            long jMax = Math.max(j5, j4);
            b2Var.f17104m = jMax;
            long j6 = this.f18239d;
            if (j6 != -9223372036854775807L) {
                jMax = Math.min(jMax, j6);
            }
            b2Var.f17104m = jMax - j4;
        }
        long jO = com.google.android.exoplayer2.util.x.O(j4);
        long j7 = b2Var.f17096e;
        if (j7 != -9223372036854775807L) {
            b2Var.f17096e = j7 + jO;
        }
        long j8 = b2Var.f17097f;
        if (j8 != -9223372036854775807L) {
            b2Var.f17097f = j8 + jO;
        }
        return b2Var;
    }
}
