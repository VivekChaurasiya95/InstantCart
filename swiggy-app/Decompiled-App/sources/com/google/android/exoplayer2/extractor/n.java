package com.google.android.exoplayer2.extractor;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17472a = 1;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17473c;

    public n(long j2, long j3) {
        this.b = j2;
        t tVar = j3 == 0 ? t.f17534c : new t(0L, j3);
        this.f17473c = new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        int i2 = this.f17472a;
        Object obj = this.f17473c;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                com.google.android.exoplayer2.util.c.j(oVar.f17483k);
                com.airbnb.lottie.network.f fVar = oVar.f17483k;
                long[] jArr = (long[]) fVar.b;
                long[] jArr2 = (long[]) fVar.f14457c;
                int iE = com.google.android.exoplayer2.util.x.e(jArr, com.google.android.exoplayer2.util.x.j((((long) oVar.f17477e) * j2) / Constants.Network.MAX_PAYLOAD_SIZE, 0L, oVar.f17482j - 1), false);
                long j3 = iE == -1 ? 0L : jArr[iE];
                long j4 = iE != -1 ? jArr2[iE] : 0L;
                long j5 = j3 * Constants.Network.MAX_PAYLOAD_SIZE;
                int i3 = oVar.f17477e;
                long j6 = j5 / ((long) i3);
                long j7 = this.b;
                t tVar = new t(j6, j4 + j7);
                if (j6 == j2 || iE == jArr.length - 1) {
                    return new r(tVar, tVar);
                }
                int i4 = iE + 1;
                return new r(tVar, new t((jArr[i4] * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) i3), j7 + jArr2[i4]));
            default:
                return (r) obj;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        switch (this.f17472a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        switch (this.f17472a) {
            case 0:
                return ((o) this.f17473c).b();
            default:
                return this.b;
        }
    }

    public n(long j2) {
        this(j2, 0L);
    }

    public n(o oVar, long j2) {
        this.f17473c = oVar;
        this.b = j2;
    }
}
