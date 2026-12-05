package com.google.ads.mediation;

import com.google.android.gms.ads.formats.f;
import com.google.android.gms.ads.formats.g;
import com.google.android.gms.ads.formats.h;
import com.google.android.gms.ads.l;
import com.google.android.gms.ads.mediation.o;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.google.android.gms.ads.b implements h, g, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractAdViewAdapter f16605a;
    public final o b;

    public e(AbstractAdViewAdapter abstractAdViewAdapter, o oVar) {
        this.f16605a = abstractAdViewAdapter;
        this.b = oVar;
    }

    @Override // com.google.android.gms.ads.b
    public final void a() {
        this.b.onAdClicked(this.f16605a);
    }

    @Override // com.google.android.gms.ads.b
    public final void b() {
        this.b.onAdClosed(this.f16605a);
    }

    @Override // com.google.android.gms.ads.b
    public final void c(l lVar) {
        this.b.onAdFailedToLoad(this.f16605a, lVar);
    }

    @Override // com.google.android.gms.ads.b
    public final void d() {
        this.b.onAdImpression(this.f16605a);
    }

    @Override // com.google.android.gms.ads.b
    public final void e() {
    }

    @Override // com.google.android.gms.ads.b
    public final void f() {
        this.b.onAdOpened(this.f16605a);
    }
}
