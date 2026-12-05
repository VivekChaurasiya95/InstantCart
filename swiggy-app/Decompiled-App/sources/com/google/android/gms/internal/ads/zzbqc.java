package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqc {
    private final zzbpr zza;

    public zzbqc(zzbpr zzbprVar) {
        this.zza = zzbprVar;
    }

    public final void onAdClosed() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdFailedToShow(@NonNull com.google.android.gms.ads.a aVar) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdFailedToShow.");
        int i2 = aVar.f20018a;
        String str = aVar.b;
        String str2 = aVar.f20019c;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "Mediation ad failed to show: Error Code = ", ". Error Message = ", str, " Error Domain = ");
        sbN.append(str2);
        e.e(sbN.toString());
        try {
            this.zza.zzk(aVar.a());
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdLeftApplication() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdOpened() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onVideoComplete() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onVideoComplete.");
        try {
            this.zza.zzv();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onVideoMute() {
    }

    public final void onVideoPause() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onVideoPause.");
        try {
            this.zza.zzx();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onVideoPlay() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onVideoPlay.");
        try {
            this.zza.zzy();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onVideoUnmute() {
    }

    public final void reportAdClicked() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called reportAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void reportAdImpression() {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called reportAdImpression.");
        try {
            this.zza.zzm();
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }

    public final void onAdFailedToShow(String str) {
        c0.e("#008 Must be called on the main UI thread.");
        e.b("Adapter called onAdFailedToShow.");
        e.e("Mediation ad failed to show: ".concat(String.valueOf(str)));
        try {
            this.zza.zzl(str);
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
        }
    }
}
