package com.google.ads.mediation;

import com.google.android.gms.ads.mediation.m;
import com.google.android.gms.internal.ads.zzbmq;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.google.android.gms.ads.interstitial.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractAdViewAdapter f16603a;
    public final m b;

    public c(AbstractAdViewAdapter abstractAdViewAdapter, m mVar) {
        this.f16603a = abstractAdViewAdapter;
        this.b = mVar;
    }

    @Override // com.google.android.gms.ads.c
    public final /* bridge */ /* synthetic */ void a(zzbmq zzbmqVar) {
        AbstractAdViewAdapter abstractAdViewAdapter = this.f16603a;
        abstractAdViewAdapter.mInterstitialAd = zzbmqVar;
        m mVar = this.b;
        zzbmqVar.setFullScreenContentCallback(new d(abstractAdViewAdapter, mVar));
        mVar.onAdLoaded(abstractAdViewAdapter);
    }
}
