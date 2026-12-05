package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.util.Constants;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.r f18385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.r f18386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f18387l;

    public p(j jVar, long j2, long j3, long j4, long j5, long j6, List list, long j7, com.google.android.exoplayer2.util.r rVar, com.google.android.exoplayer2.util.r rVar2, long j8, long j9) {
        super(jVar, j2, j3, j4, j6, list, j7, j8, j9);
        this.f18385j = rVar;
        this.f18386k = rVar2;
        this.f18387l = j5;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.s
    public final j a(m mVar) {
        com.google.android.exoplayer2.util.r rVar = this.f18385j;
        if (rVar == null) {
            return this.f18391a;
        }
        o0 o0Var = mVar.f18372a;
        return new j(rVar.c(o0Var.f18085h, o0Var.f18079a, 0L, 0L), 0L, -1L);
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.n
    public final long d(long j2) {
        List list = this.f18380f;
        if (list != null) {
            return list.size();
        }
        long j3 = this.f18387l;
        if (j3 != -1) {
            return (j3 - this.f18378d) + 1;
        }
        if (j2 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j2).multiply(BigInteger.valueOf(this.b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.f18379e).multiply(BigInteger.valueOf(Constants.Network.MAX_PAYLOAD_SIZE));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i2 = com.google.common.math.a.f23109a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.n
    public final j h(k kVar, long j2) {
        List list = this.f18380f;
        long j3 = this.f18378d;
        long j4 = list != null ? ((q) list.get((int) (j2 - j3))).f18388a : (j2 - j3) * this.f18379e;
        o0 o0Var = kVar.f18372a;
        return new j(this.f18386k.c(o0Var.f18085h, o0Var.f18079a, j2, j4), 0L, -1L);
    }
}
