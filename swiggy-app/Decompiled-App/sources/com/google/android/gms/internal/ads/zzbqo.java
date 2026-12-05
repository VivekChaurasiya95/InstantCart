package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.i;
import com.google.android.gms.ads.mediation.m;
import com.google.android.gms.ads.mediation.o;
import com.google.android.gms.ads.mediation.t;
import com.google.android.gms.common.internal.c0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqo implements i, m, o {
    private final zzbpr zza;
    private t zzb;
    private zzbhb zzc;

    public zzbqo(zzbpr zzbprVar) {
        this.zza = zzbprVar;
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdClicked(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        t tVar = this.zzb;
        if (this.zzc == null) {
            if (tVar == null) {
                e.g("#007 Could not call remote method.", null);
                return;
            } else if (!tVar.n) {
                e.b("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                return;
            }
        }
        e.b("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void onAdClosed(MediationBannerAdapter mediationBannerAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, com.google.android.gms.ads.a aVar) {
        c0.e("#008 Must be called on the main UI thread.");
        int i2 = aVar.f20018a;
        String str = aVar.b;
        String str2 = aVar.f20019c;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbN.append(str2);
        e.b(sbN.toString());
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdImpression(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        t tVar = this.zzb;
        if (this.zzc == null) {
            if (tVar == null) {
                e.g("#007 Could not call remote method.", null);
                return;
            } else if (!tVar.f20242m) {
                e.b("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                return;
            }
        }
        e.b("Adapter called onAdImpression.");
        try {
            this.zza.zzm();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdLeftApplication(MediationBannerAdapter mediationBannerAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdLoaded(MediationNativeAdapter mediationNativeAdapter, t tVar) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLoaded.");
        this.zzb = tVar;
        if (!(mediationNativeAdapter instanceof AdMobAdapter)) {
            Object obj = new Object();
            new zzbqb();
            synchronized (obj) {
            }
        }
        try {
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void onAdOpened(MediationBannerAdapter mediationBannerAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onVideoEnd(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onVideoEnd.");
        try {
            this.zza.zzw();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final t zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void zzb(MediationBannerAdapter mediationBannerAdapter, String str, String str2) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAppEvent.");
        try {
            this.zza.zzq(str, str2);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final zzbhb zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void zzd(MediationNativeAdapter mediationNativeAdapter, zzbhb zzbhbVar) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLoaded with template id ".concat(String.valueOf(zzbhbVar.zzb())));
        this.zzc = zzbhbVar;
        try {
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void zze(MediationNativeAdapter mediationNativeAdapter, zzbhb zzbhbVar, String str) {
        try {
            this.zza.zzr(zzbhbVar.zza(), str);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.m
    public final void onAdClosed(MediationInterstitialAdapter mediationInterstitialAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdLeftApplication(MediationInterstitialAdapter mediationInterstitialAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.m
    public final void onAdOpened(MediationInterstitialAdapter mediationInterstitialAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdClosed(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdLeftApplication(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdOpened(MediationNativeAdapter mediationNativeAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.m
    public final void onAdLoaded(MediationInterstitialAdapter mediationInterstitialAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLoaded.");
        try {
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdClicked(MediationInterstitialAdapter mediationInterstitialAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, int i2) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdFailedToLoad with error. " + i2);
        try {
            this.zza.zzg(i2);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void onAdLoaded(MediationBannerAdapter mediationBannerAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLoaded.");
        try {
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.i
    public final void onAdClicked(MediationBannerAdapter mediationBannerAdapter) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, int i2) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdFailedToLoad with error " + i2 + CLConstants.DOT_SALT_DELIMETER);
        try {
            this.zza.zzg(i2);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.m
    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, com.google.android.gms.ads.a aVar) {
        c0.e("#008 Must be called on the main UI thread.");
        int i2 = aVar.f20018a;
        String str = aVar.b;
        String str2 = aVar.f20019c;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbN.append(str2);
        e.b(sbN.toString());
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, int i2) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdFailedToLoad with error " + i2 + CLConstants.DOT_SALT_DELIMETER);
        try {
            this.zza.zzg(i2);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.o
    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, com.google.android.gms.ads.a aVar) {
        c0.e("#008 Must be called on the main UI thread.");
        int i2 = aVar.f20018a;
        String str = aVar.b;
        String str2 = aVar.f20019c;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "Adapter called onAdFailedToLoad with error. ErrorCode: ", ". ErrorMessage: ", str, ". ErrorDomain: ");
        sbN.append(str2);
        e.b(sbN.toString());
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }
}
