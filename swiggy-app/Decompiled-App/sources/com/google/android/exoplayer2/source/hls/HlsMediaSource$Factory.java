package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.g0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.x0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsMediaSource$Factory implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f18420a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f18424f = new com.bumptech.glide.load.data.h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.fragment.e f18421c = new in.swiggy.android.commonsui.ui.fragment.e(27);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.mp3.d f18422d = com.google.android.exoplayer2.source.hls.playlist.c.o;
    public final c b = j.f18464a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f18425g = new w();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18423e = new com.moengage.core.internal.utils.a(26);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18427i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18428j = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18426h = true;

    public HlsMediaSource$Factory(com.google.android.exoplayer2.upstream.i iVar) {
        this.f18420a = new d(iVar);
    }

    @Override // com.google.android.exoplayer2.source.g0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m a(x0 x0Var) {
        x0Var.b.getClass();
        List list = x0Var.b.f19773c;
        boolean zIsEmpty = list.isEmpty();
        com.google.android.exoplayer2.source.hls.playlist.p bVar = this.f18421c;
        if (!zIsEmpty) {
            bVar = new com.google.net.cronet.okhttptransport.b(bVar, list);
        }
        com.google.android.exoplayer2.drm.g gVarB = this.f18424f.b(x0Var);
        this.f18422d.getClass();
        d dVar = this.f18420a;
        w wVar = this.f18425g;
        return new m(x0Var, dVar, this.b, this.f18423e, gVarB, wVar, new com.google.android.exoplayer2.source.hls.playlist.c(dVar, wVar, bVar), this.f18428j, this.f18426h, this.f18427i);
    }
}
