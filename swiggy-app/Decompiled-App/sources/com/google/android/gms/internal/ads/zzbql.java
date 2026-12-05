package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzbql implements c {
    final /* synthetic */ zzbpr zza;
    final /* synthetic */ zzbqm zzb;

    public zzbql(zzbqm zzbqmVar, zzbpr zzbprVar) {
        this.zza = zzbprVar;
        this.zzb = zzbqmVar;
    }

    @Override // com.google.android.gms.ads.mediation.c
    public final void onFailure(com.google.android.gms.ads.a aVar) {
        try {
            String canonicalName = this.zzb.zza.getClass().getCanonicalName();
            int i2 = aVar.f20018a;
            int i3 = aVar.f20018a;
            String str = aVar.b;
            e.b(canonicalName + "failed to load mediation ad: ErrorCode = " + i2 + ". ErrorMessage = " + str + ". ErrorDomain = " + aVar.f20019c);
            zzbpr zzbprVar = this.zza;
            zzbprVar.zzh(aVar.a());
            zzbprVar.zzi(i3, str);
            zzbprVar.zzg(i3);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final /* synthetic */ Object onSuccess(Object obj) {
        if (obj != null) {
            defpackage.e.c();
            return null;
        }
        try {
            this.zzb.getClass();
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        return new zzbqc(this.zza);
    }

    public final void onFailure(String str) {
        try {
            e.b(this.zzb.zza.getClass().getCanonicalName() + "failed to loaded mediation ad: " + str);
            zzbpr zzbprVar = this.zza;
            zzbprVar.zzi(0, str);
            zzbprVar.zzg(0);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }
}
