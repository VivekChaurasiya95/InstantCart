package com.google.android.exoplayer2.extractor.jpeg;

import androidx.compose.foundation.gestures.n1;
import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f17309a;
    public final /* synthetic */ n1 b;

    public d(n1 n1Var, s sVar) {
        this.b = n1Var;
        this.f17309a = sVar;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        r rVarE = this.f17309a.e(j2);
        t tVar = rVarE.f17526a;
        long j3 = tVar.f17535a;
        long j4 = tVar.b;
        long j5 = this.b.f3402a;
        t tVar2 = new t(j3, j4 + j5);
        t tVar3 = rVarE.b;
        return new r(tVar2, new t(tVar3.f17535a, tVar3.b + j5));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return this.f17309a.h();
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17309a.i();
    }
}
