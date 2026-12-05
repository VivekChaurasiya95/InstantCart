package com.google.android.gms.ads.mediation.rtb;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.mediation.c;
import com.google.android.gms.ads.mediation.g;
import com.google.android.gms.ads.mediation.h;
import com.google.android.gms.ads.mediation.l;
import com.google.android.gms.ads.mediation.n;
import com.google.android.gms.ads.mediation.q;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RtbAdapter extends com.google.android.gms.ads.mediation.a {
    public abstract void collectSignals(@NonNull a aVar, @NonNull b bVar);

    public void loadRtbAppOpenAd(@NonNull g gVar, @NonNull c cVar) {
        loadAppOpenAd(gVar, cVar);
    }

    public void loadRtbBannerAd(@NonNull h hVar, @NonNull c cVar) {
        loadBannerAd(hVar, cVar);
    }

    public void loadRtbInterstitialAd(@NonNull l lVar, @NonNull c cVar) {
        loadInterstitialAd(lVar, cVar);
    }

    @Deprecated
    public void loadRtbNativeAd(@NonNull n nVar, @NonNull c cVar) {
        loadNativeAd(nVar, cVar);
    }

    public void loadRtbNativeAdMapper(@NonNull n nVar, @NonNull c cVar) throws RemoteException {
        loadNativeAdMapper(nVar, cVar);
    }

    public void loadRtbRewardedAd(@NonNull q qVar, @NonNull c cVar) {
        loadRewardedAd(qVar, cVar);
    }

    public void loadRtbRewardedInterstitialAd(@NonNull q qVar, @NonNull c cVar) {
        loadRewardedInterstitialAd(qVar, cVar);
    }
}
