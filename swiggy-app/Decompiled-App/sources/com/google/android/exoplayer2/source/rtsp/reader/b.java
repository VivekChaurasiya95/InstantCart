package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.source.rtsp.k;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f18797a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f18798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18799d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18802g;
    public final x b = new x();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18800e = -9223372036854775807L;

    public b(k kVar) {
        this.f18797a = kVar;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void a(long j2, long j3) {
        this.f18800e = j2;
        this.f18802g = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void b(com.bumptech.glide.util.a aVar, long j2, int i2, boolean z) {
        int iQ = aVar.q() & 3;
        int iQ2 = aVar.q() & 255;
        long J = this.f18802g + com.google.android.exoplayer2.util.x.J(j2 - this.f18800e, Constants.Network.MAX_PAYLOAD_SIZE, this.f18797a.b);
        if (iQ != 0) {
            if (iQ == 1 || iQ == 2) {
                int i3 = this.f18799d;
                if (i3 > 0) {
                    this.f18798c.e(this.f18801f, 1, i3, 0, null);
                    this.f18799d = 0;
                }
            } else if (iQ != 3) {
                com.google.gson.internal.c.t(String.valueOf(iQ));
                return;
            }
            int iA = aVar.a();
            v vVar = this.f18798c;
            vVar.getClass();
            vVar.c(iA, aVar);
            int i4 = this.f18799d + iA;
            this.f18799d = i4;
            this.f18801f = J;
            if (z && iQ == 3) {
                this.f18798c.e(J, 1, i4, 0, null);
                this.f18799d = 0;
                return;
            }
            return;
        }
        int i5 = this.f18799d;
        if (i5 > 0) {
            this.f18798c.e(this.f18801f, 1, i5, 0, null);
            this.f18799d = 0;
        }
        if (iQ2 == 1) {
            int iA2 = aVar.a();
            v vVar2 = this.f18798c;
            vVar2.getClass();
            vVar2.c(iA2, aVar);
            this.f18798c.e(J, 1, iA2, 0, null);
            return;
        }
        byte[] bArr = aVar.f15602a;
        x xVar = this.b;
        xVar.getClass();
        xVar.n(bArr.length, bArr);
        xVar.s(2);
        long j3 = J;
        for (int i6 = 0; i6 < iQ2; i6++) {
            com.google.android.exoplayer2.audio.b bVarC = com.google.android.exoplayer2.audio.c.c(xVar);
            int i7 = bVarC.f16938c;
            v vVar3 = this.f18798c;
            vVar3.getClass();
            vVar3.c(i7, aVar);
            v vVar4 = this.f18798c;
            int i8 = com.google.android.exoplayer2.util.x.f19759a;
            vVar4.e(j3, 1, bVarC.f16938c, 0, null);
            j3 += ((long) (bVarC.f16939d / bVarC.f16937a)) * Constants.Network.MAX_PAYLOAD_SIZE;
            xVar.s(i7);
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void c(l lVar, int i2) {
        v vVarY = lVar.y(i2, 1);
        this.f18798c = vVarY;
        vVarY.b(this.f18797a.f18751c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.c
    public final void d(long j2) {
        com.google.android.exoplayer2.util.c.i(this.f18800e == -9223372036854775807L);
        this.f18800e = j2;
    }
}
