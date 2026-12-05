package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.g0;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.x0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DashMediaSource$Factory implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f18254a;
    public final com.google.android.exoplayer2.upstream.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f18255c = new com.bumptech.glide.load.data.h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f18257e = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18258f = 30000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18256d = new com.moengage.core.internal.utils.a(26);

    public DashMediaSource$Factory(com.google.android.exoplayer2.upstream.i iVar) {
        this.f18254a = new h(iVar);
        this.b = iVar;
    }

    @Override // com.google.android.exoplayer2.source.g0
    public final j0 a(x0 x0Var) {
        x0Var.b.getClass();
        com.google.android.exoplayer2.source.dash.manifest.e eVar = new com.google.android.exoplayer2.source.dash.manifest.e();
        List list = x0Var.b.f19773c;
        return new f(x0Var, this.b, !list.isEmpty() ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(eVar, list, false, 7) : eVar, this.f18254a, this.f18256d, this.f18255c.b(x0Var), this.f18257e, this.f18258f);
    }
}
