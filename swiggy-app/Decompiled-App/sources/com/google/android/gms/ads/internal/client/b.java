package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbti;
import com.google.android.gms.internal.ads.zzbtk;
import com.google.android.gms.internal.ads.zzbtl;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends t {
    public final /* synthetic */ AdActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f20059c;

    public b(r rVar, AdActivity adActivity) {
        this.b = adActivity;
        this.f20059c = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, "ad_overlay");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        Parcel parcelZzda = s0Var.zzda(8, parcelZza);
        zzbtl zzbtlVarZzI = zzbtk.zzI(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbtlVarZzI;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        AdActivity adActivity = this.b;
        zzbcv.zza(adActivity);
        boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue();
        r rVar = this.f20059c;
        if (!zBooleanValue) {
            return ((zzbti) rVar.f20126f).zza(adActivity);
        }
        try {
            try {
                try {
                    return zzbtk.zzI(zzbtn.zzb(com.google.android.gms.dynamite.e.c(adActivity, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl")).zze(new com.google.android.gms.dynamic.b(adActivity)));
                } catch (Exception e2) {
                    throw new com.google.android.gms.ads.internal.util.client.zzr(e2);
                }
            } catch (Exception e3) {
                throw new com.google.android.gms.ads.internal.util.client.zzr(e3);
            }
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e4) {
            zzbuk zzbukVarZza = zzbui.zza(adActivity.getApplicationContext());
            rVar.f20127g = zzbukVarZza;
            zzbukVarZza.zzh(e4, "ClientApiBroker.createAdOverlay");
            return null;
        }
    }
}
