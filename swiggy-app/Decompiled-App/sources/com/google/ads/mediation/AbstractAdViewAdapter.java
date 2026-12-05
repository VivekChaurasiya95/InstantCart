package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.futures.j;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.f;
import com.google.android.gms.ads.g;
import com.google.android.gms.ads.h;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.g0;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.o2;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.y1;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.i;
import com.google.android.gms.ads.mediation.m;
import com.google.android.gms.ads.mediation.o;
import com.google.android.gms.ads.mediation.s;
import com.google.android.gms.ads.w;
import com.google.android.gms.ads.x;
import com.google.android.gms.ads.z;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;
import com.google.android.gms.internal.ads.zzbfv;
import com.google.android.gms.internal.ads.zzbih;
import com.google.android.gms.internal.ads.zzbik;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {

    @NonNull
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private com.google.android.gms.ads.e adLoader;

    @NonNull
    protected h mAdView;

    @NonNull
    protected com.google.android.gms.ads.interstitial.a mInterstitialAd;

    public f buildAdRequest(Context context, com.google.android.gms.ads.mediation.d dVar, Bundle bundle, Bundle bundle2) {
        f.b bVar = new f.b(28);
        y1 y1Var = (y1) bVar.f27420a;
        Set keywords = dVar.getKeywords();
        if (keywords != null) {
            Iterator it = keywords.iterator();
            while (it.hasNext()) {
                y1Var.f20140a.add((String) it.next());
            }
        }
        if (dVar.isTesting()) {
            com.google.android.gms.ads.internal.util.client.c cVar = u.f20132e.f20133a;
            y1Var.f20142d.add(com.google.android.gms.ads.internal.util.client.c.k(context));
        }
        if (dVar.taggedForChildDirectedTreatment() != -1) {
            y1Var.f20146h = dVar.taggedForChildDirectedTreatment() != 1 ? 0 : 1;
        }
        y1Var.f20147i = dVar.isDesignedForFamilies();
        Bundle bundleBuildExtrasBundle = buildExtrasBundle(bundle, bundle2);
        y1Var.b.putBundle(AdMobAdapter.class.getName(), bundleBuildExtrasBundle);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundleBuildExtrasBundle.getBoolean("_emulatorLiveAds")) {
            y1Var.f20142d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return new f(bVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    @NonNull
    public String getAdUnitId(@NonNull Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.mAdView;
    }

    public com.google.android.gms.ads.interstitial.a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public v1 getVideoController() {
        v1 v1Var;
        h hVar = this.mAdView;
        if (hVar == null) {
            return null;
        }
        w wVar = (w) hVar.f20226a.f20063e;
        synchronized (wVar.f20269a) {
            v1Var = wVar.b;
        }
        return v1Var;
    }

    public com.google.android.gms.ads.d newAdLoader(Context context, String str) {
        return new com.google.android.gms.ads.d(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043 A[Catch: RemoteException -> 0x0047, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0047, blocks: (B:10:0x003d, B:12:0x0043), top: B:24:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        j0 j0Var;
        h hVar = this.mAdView;
        if (hVar != null) {
            zzbcv.zza(hVar.getContext());
            if (((Boolean) zzbet.zze.zze()).booleanValue()) {
                if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlt)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.client.b.b.execute(new z(hVar, 1));
                } else {
                    b2 b2Var = hVar.f20226a;
                    b2Var.getClass();
                    try {
                        j0Var = (j0) b2Var.f20069k;
                        if (j0Var != null) {
                            j0Var.zzx();
                        }
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
                    }
                }
            } else {
                b2 b2Var2 = hVar.f20226a;
                b2Var2.getClass();
                j0Var = (j0) b2Var2.f20069k;
                if (j0Var != null) {
                    j0Var.zzx();
                }
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z) {
        com.google.android.gms.ads.interstitial.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.setImmersiveMode(z);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        h hVar = this.mAdView;
        if (hVar != null) {
            zzbcv.zza(hVar.getContext());
            if (((Boolean) zzbet.zzg.zze()).booleanValue()) {
                if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlu)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.client.b.b.execute(new z(hVar, 2));
                    return;
                }
            }
            b2 b2Var = hVar.f20226a;
            b2Var.getClass();
            try {
                j0 j0Var = (j0) b2Var.f20069k;
                if (j0Var != null) {
                    j0Var.zzz();
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        h hVar = this.mAdView;
        if (hVar != null) {
            zzbcv.zza(hVar.getContext());
            if (((Boolean) zzbet.zzh.zze()).booleanValue()) {
                if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzls)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.client.b.b.execute(new z(hVar, 0));
                    return;
                }
            }
            b2 b2Var = hVar.f20226a;
            b2Var.getClass();
            try {
                j0 j0Var = (j0) b2Var.f20069k;
                if (j0Var != null) {
                    j0Var.zzB();
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull Context context, @NonNull i iVar, @NonNull Bundle bundle, @NonNull g gVar, @NonNull com.google.android.gms.ads.mediation.d dVar, @NonNull Bundle bundle2) {
        h hVar = new h(context);
        c0.j(context, "Context cannot be null");
        this.mAdView = hVar;
        hVar.setAdSize(new g(gVar.f20036a, gVar.b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new b(this, iVar));
        h hVar2 = this.mAdView;
        f fVarBuildAdRequest = buildAdRequest(context, dVar, bundle2, bundle);
        hVar2.getClass();
        c0.e("#008 Must be called on the main UI thread.");
        zzbcv.zza(hVar2.getContext());
        if (((Boolean) zzbet.zzf.zze()).booleanValue()) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.b.b.execute(new j(8, hVar2, fVarBuildAdRequest));
                return;
            }
        }
        hVar2.f20226a.f(fVarBuildAdRequest.f20023a);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@NonNull Context context, @NonNull m mVar, @NonNull Bundle bundle, @NonNull com.google.android.gms.ads.mediation.d dVar, @NonNull Bundle bundle2) {
        com.google.android.gms.ads.interstitial.a.load(context, getAdUnitId(bundle), buildAdRequest(context, dVar, bundle2, bundle), new c(this, mVar));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(@NonNull Context context, @NonNull o oVar, @NonNull Bundle bundle, @NonNull s sVar, @NonNull Bundle bundle2) {
        com.google.android.gms.ads.d dVar;
        e eVar = new e(this, oVar);
        com.google.android.gms.ads.d dVarNewAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        dVarNewAdLoader.getClass();
        g0 g0Var = dVarNewAdLoader.b;
        try {
            g0Var.Y(new o2(eVar));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to set AdListener.", e2);
        }
        try {
            g0Var.m(new zzbfv(sVar.getNativeAdOptions()));
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.e.f("Failed to specify native ad options", e3);
        }
        com.google.android.gms.ads.nativead.g nativeAdRequestOptions = sVar.getNativeAdRequestOptions();
        try {
            g0 g0Var2 = dVarNewAdLoader.b;
            boolean z = nativeAdRequestOptions.f20257a;
            boolean z2 = nativeAdRequestOptions.f20258c;
            int i2 = nativeAdRequestOptions.f20259d;
            x xVar = nativeAdRequestOptions.f20260e;
            dVar = dVarNewAdLoader;
            try {
                g0Var2.m(new zzbfv(4, z, -1, z2, i2, xVar != null ? new zzfw(xVar) : null, nativeAdRequestOptions.f20261f, nativeAdRequestOptions.b, nativeAdRequestOptions.f20263h, nativeAdRequestOptions.f20262g, nativeAdRequestOptions.f20264i - 1));
            } catch (RemoteException e4) {
                e = e4;
                com.google.android.gms.ads.internal.util.client.e.f("Failed to specify native ad options", e);
            }
        } catch (RemoteException e5) {
            e = e5;
            dVar = dVarNewAdLoader;
        }
        if (sVar.isUnifiedNativeAdRequested()) {
            try {
                g0Var.y0(new zzbik(eVar));
            } catch (RemoteException e6) {
                com.google.android.gms.ads.internal.util.client.e.f("Failed to add google native ad listener", e6);
            }
        }
        if (sVar.zzb()) {
            for (String str : sVar.zza().keySet()) {
                zzbih zzbihVar = new zzbih(eVar, true != ((Boolean) sVar.zza().get(str)).booleanValue() ? null : eVar);
                try {
                    g0Var.x(str, zzbihVar.zzd(), zzbihVar.zzc());
                } catch (RemoteException e7) {
                    com.google.android.gms.ads.internal.util.client.e.f("Failed to add custom template ad listener", e7);
                }
            }
        }
        com.google.android.gms.ads.e eVarA = dVar.a();
        this.adLoader = eVarA;
        z1 z1Var = buildAdRequest(context, sVar, bundle2, bundle).f20023a;
        Context context2 = eVarA.f20022a;
        zzbcv.zza(context2);
        if (((Boolean) zzbet.zzc.zze()).booleanValue()) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.b.b.execute(new com.google.common.util.concurrent.h(7, eVarA, z1Var));
                return;
            }
        }
        try {
            eVarA.b.L(r2.a(context2, z1Var));
        } catch (RemoteException e8) {
            com.google.android.gms.ads.internal.util.client.e.d("Failed to load ad.", e8);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        com.google.android.gms.ads.interstitial.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.show(null);
        }
    }
}
