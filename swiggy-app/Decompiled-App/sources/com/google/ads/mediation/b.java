package com.google.ads.mediation;

import com.google.android.gms.ads.l;
import com.google.android.gms.ads.mediation.i;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.google.android.gms.ads.b implements com.google.android.gms.ads.admanager.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractAdViewAdapter f16602a;
    public final i b;

    public b(AbstractAdViewAdapter abstractAdViewAdapter, i iVar) {
        this.f16602a = abstractAdViewAdapter;
        this.b = iVar;
    }

    @Override // com.google.android.gms.ads.b
    public final void a() {
        this.b.onAdClicked(this.f16602a);
    }

    @Override // com.google.android.gms.ads.b
    public final void b() {
        this.b.onAdClosed(this.f16602a);
    }

    @Override // com.google.android.gms.ads.b
    public final void c(l lVar) {
        this.b.onAdFailedToLoad(this.f16602a, lVar);
    }

    @Override // com.google.android.gms.ads.b
    public final void e() {
        this.b.onAdLoaded(this.f16602a);
    }

    @Override // com.google.android.gms.ads.b
    public final void f() {
        this.b.onAdOpened(this.f16602a);
    }
}
