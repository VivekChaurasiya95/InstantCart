package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f17805a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17808e;

    public e(com.google.android.exoplayer2.audio.b bVar, int i2, long j2, long j3) {
        this.f17805a = bVar;
        this.b = i2;
        this.f17806c = j2;
        long j4 = (j3 - j2) / ((long) bVar.f16938c);
        this.f17807d = j4;
        this.f17808e = x.J(j4 * ((long) i2), Constants.Network.MAX_PAYLOAD_SIZE, bVar.b);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        com.google.android.exoplayer2.audio.b bVar = this.f17805a;
        long j3 = ((long) bVar.b) * j2;
        int i2 = this.b;
        long j4 = j3 / (((long) i2) * Constants.Network.MAX_PAYLOAD_SIZE);
        long j5 = this.f17807d - 1;
        long j6 = x.j(j4, 0L, j5);
        int i3 = bVar.f16938c;
        long j7 = this.f17806c;
        long J = x.J(j6 * ((long) i2), Constants.Network.MAX_PAYLOAD_SIZE, bVar.b);
        t tVar = new t(J, (((long) i3) * j6) + j7);
        if (J >= j2 || j6 == j5) {
            return new r(tVar, tVar);
        }
        long j8 = j6 + 1;
        return new r(tVar, new t(x.J(j8 * ((long) i2), Constants.Network.MAX_PAYLOAD_SIZE, bVar.b), (((long) i3) * j8) + j7));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17808e;
    }
}
