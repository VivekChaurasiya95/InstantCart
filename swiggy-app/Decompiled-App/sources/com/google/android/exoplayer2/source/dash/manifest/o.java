package com.google.android.exoplayer2.source.dash.manifest;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f18384j;

    public o(j jVar, long j2, long j3, long j4, long j5, List list, long j6, List list2, long j7, long j8) {
        super(jVar, j2, j3, j4, j5, list, j6, j7, j8);
        this.f18384j = list2;
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.n
    public final long d(long j2) {
        return this.f18384j.size();
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.n
    public final j h(k kVar, long j2) {
        return (j) this.f18384j.get((int) (j2 - this.f18378d));
    }

    @Override // com.google.android.exoplayer2.source.dash.manifest.n
    public final boolean i() {
        return true;
    }
}
