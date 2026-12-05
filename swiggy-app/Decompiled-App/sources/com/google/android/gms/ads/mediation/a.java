package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.v;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    @NonNull
    public abstract v getSDKVersionInfo();

    @NonNull
    public abstract v getVersionInfo();

    public abstract void initialize(@NonNull Context context, @NonNull b bVar, @NonNull List<com.google.android.gms.ads.internal.client.o> list);

    public void loadAppOpenAd(@NonNull g gVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support app open ads."), "com.google.android.gms.ads", null));
    }

    public void loadBannerAd(@NonNull h hVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support banner ads."), "com.google.android.gms.ads", null));
    }

    public void loadInterstitialAd(@NonNull l lVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support interstitial ads."), "com.google.android.gms.ads", null));
    }

    @Deprecated
    public void loadNativeAd(@NonNull n nVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support native ads."), "com.google.android.gms.ads", null));
    }

    public void loadNativeAdMapper(@NonNull n nVar, @NonNull c cVar) throws RemoteException {
        throw new RemoteException("Method is not found");
    }

    public void loadRewardedAd(@NonNull q qVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support rewarded ads."), "com.google.android.gms.ads", null));
    }

    public void loadRewardedInterstitialAd(@NonNull q qVar, @NonNull c cVar) {
        cVar.onFailure(new com.google.android.gms.ads.a(7, getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), "com.google.android.gms.ads", null));
    }
}
