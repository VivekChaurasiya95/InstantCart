package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzbru implements c {
    final /* synthetic */ zzbqv zza;
    final /* synthetic */ zzbpr zzb;
    final /* synthetic */ zzbrx zzc;

    public zzbru(zzbrx zzbrxVar, zzbqv zzbqvVar, zzbpr zzbprVar) {
        this.zza = zzbqvVar;
        this.zzb = zzbprVar;
        this.zzc = zzbrxVar;
    }

    @Override // com.google.android.gms.ads.mediation.c
    public final void onFailure(com.google.android.gms.ads.a aVar) {
        try {
            this.zza.zzf(aVar.a());
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final /* synthetic */ Object onSuccess(Object obj) {
        if (obj != null) {
            defpackage.e.c();
            return null;
        }
        e.e("Adapter incorrectly returned a null ad. The onFailure() callback should be called if an adapter fails to load an ad.");
        try {
            this.zza.zze("Adapter returned null.");
            return null;
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final void onFailure(String str) {
        onFailure(new com.google.android.gms.ads.a(0, str, "undefined", null));
    }
}
