package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f17485a;

    public a(b bVar) {
        this.f17485a = bVar;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        b bVar = this.f17485a;
        long j3 = (((long) bVar.f17488d.f17516i) * j2) / Constants.Network.MAX_PAYLOAD_SIZE;
        long j4 = bVar.b;
        long j5 = bVar.f17487c;
        t tVar = new t(j2, x.j(((((j5 - j4) * j3) / bVar.f17490f) + j4) - 30000, j4, j5 - 1));
        return new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        b bVar = this.f17485a;
        return (bVar.f17490f * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) bVar.f17488d.f17516i);
    }
}
