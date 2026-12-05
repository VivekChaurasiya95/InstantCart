package com.google.android.exoplayer2.source.smoothstreaming;

import com.airbnb.lottie.network.d;
import com.google.android.exoplayer2.source.dash.h;
import com.google.android.exoplayer2.source.g0;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.x0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SsMediaSource$Factory implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f18837a;
    public final i b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f18839d = new com.bumptech.glide.load.data.h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f18840e = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18841f = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18838c = new com.moengage.core.internal.utils.a(26);

    public SsMediaSource$Factory(i iVar) {
        this.f18837a = new h(iVar);
        this.b = iVar;
    }

    @Override // com.google.android.exoplayer2.source.g0
    public final j0 a(x0 x0Var) {
        x0Var.b.getClass();
        d dVar = new d(25);
        List list = x0Var.b.f19773c;
        return new c(x0Var, this.b, !list.isEmpty() ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(dVar, list, false, 7) : dVar, this.f18837a, this.f18838c, this.f18839d.b(x0Var), this.f18840e, this.f18841f);
    }
}
