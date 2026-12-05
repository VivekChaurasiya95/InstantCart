package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzbqe implements c {
    final /* synthetic */ zzbpr zza;
    final /* synthetic */ com.google.android.gms.ads.mediation.a zzb;
    final /* synthetic */ zzbqm zzc;

    public zzbqe(zzbqm zzbqmVar, zzbpr zzbprVar, com.google.android.gms.ads.mediation.a aVar) {
        this.zza = zzbprVar;
        this.zzb = aVar;
        this.zzc = zzbqmVar;
    }

    @Override // com.google.android.gms.ads.mediation.c
    public final void onFailure(@NonNull com.google.android.gms.ads.a aVar) {
        try {
            String canonicalName = this.zzb.getClass().getCanonicalName();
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
            this.zzc.getClass();
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        return new zzbqc(this.zza);
    }

    public final void onFailure(String str) {
        onFailure(new com.google.android.gms.ads.a(0, str, "undefined", null));
    }
}
