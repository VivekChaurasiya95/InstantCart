package com.google.android.gms.ads.mediation;

import com.google.android.gms.internal.ads.zzbhb;

/* JADX INFO: loaded from: classes4.dex */
public interface o {
    void onAdClicked(MediationNativeAdapter mediationNativeAdapter);

    void onAdClosed(MediationNativeAdapter mediationNativeAdapter);

    void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, com.google.android.gms.ads.a aVar);

    void onAdImpression(MediationNativeAdapter mediationNativeAdapter);

    void onAdLoaded(MediationNativeAdapter mediationNativeAdapter, t tVar);

    void onAdOpened(MediationNativeAdapter mediationNativeAdapter);

    void zzd(MediationNativeAdapter mediationNativeAdapter, zzbhb zzbhbVar);

    void zze(MediationNativeAdapter mediationNativeAdapter, zzbhb zzbhbVar, String str);
}
