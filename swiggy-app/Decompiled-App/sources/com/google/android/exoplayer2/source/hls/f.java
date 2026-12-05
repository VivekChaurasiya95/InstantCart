package com.google.android.exoplayer2.source.hls;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.google.android.exoplayer2.source.chunk.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18447e;

    public f(long j2, List list) {
        super(0L, list.size() - 1);
        this.f18447e = j2;
        this.f18446d = list;
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public final long j() {
        a();
        return this.f18447e + ((com.google.android.exoplayer2.source.hls.playlist.h) this.f18446d.get((int) this.f18194c)).f18527e;
    }

    @Override // com.google.android.exoplayer2.source.chunk.l
    public final long l() {
        a();
        com.google.android.exoplayer2.source.hls.playlist.h hVar = (com.google.android.exoplayer2.source.hls.playlist.h) this.f18446d.get((int) this.f18194c);
        return this.f18447e + hVar.f18527e + hVar.f18525c;
    }
}
