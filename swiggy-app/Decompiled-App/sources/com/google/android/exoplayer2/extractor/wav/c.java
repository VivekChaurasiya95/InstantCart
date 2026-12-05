package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f17792a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f17793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f17794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17798h;

    public c(l lVar, v vVar, com.google.android.exoplayer2.audio.b bVar, String str, int i2) throws ParserException {
        this.f17792a = lVar;
        this.b = vVar;
        this.f17793c = bVar;
        int i3 = bVar.f16937a;
        int i4 = bVar.b;
        int i5 = (bVar.f16939d * i3) / 8;
        int i6 = bVar.f16938c;
        if (i6 != i5) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i5);
            sb.append("; got: ");
            sb.append(i6);
            throw ParserException.a(sb.toString(), null);
        }
        int i7 = i4 * i5;
        int i8 = i7 * 8;
        int iMax = Math.max(i5, i7 / 10);
        this.f17795e = iMax;
        n0 n0Var = new n0();
        n0Var.f18067k = str;
        n0Var.f18062f = i8;
        n0Var.f18063g = i8;
        n0Var.f18068l = iMax;
        n0Var.x = i3;
        n0Var.y = i4;
        n0Var.z = i2;
        this.f17794d = new o0(n0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final void a(int i2, long j2) {
        this.f17792a.v(new e(this.f17793c, 1, i2, j2));
        this.b.b(this.f17794d);
    }

    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final boolean b(k kVar, long j2) {
        int i2;
        int i3;
        long j3 = j2;
        while (j3 > 0 && (i2 = this.f17797g) < (i3 = this.f17795e)) {
            int iA = this.b.a(kVar, (int) Math.min(i3 - i2, j3), true);
            if (iA == -1) {
                j3 = 0;
            } else {
                this.f17797g += iA;
                j3 -= (long) iA;
            }
        }
        com.google.android.exoplayer2.audio.b bVar = this.f17793c;
        int i4 = bVar.f16938c;
        int i5 = this.f17797g / i4;
        if (i5 > 0) {
            long J = this.f17796f + x.J(this.f17798h, Constants.Network.MAX_PAYLOAD_SIZE, bVar.b);
            int i6 = i5 * i4;
            int i7 = this.f17797g - i6;
            this.b.e(J, 1, i6, i7, null);
            this.f17798h += (long) i5;
            this.f17797g = i7;
        }
        return j3 <= 0;
    }

    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final void c(long j2) {
        this.f17796f = j2;
        this.f17797g = 0;
        this.f17798h = 0L;
    }
}
