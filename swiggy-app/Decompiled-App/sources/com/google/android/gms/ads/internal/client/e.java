package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbtd;
import com.google.android.gms.internal.ads.zzbte;
import com.google.android.gms.internal.ads.zzbtg;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbph f20082c;

    public e(Context context, zzbph zzbphVar) {
        this.b = context;
        this.f20082c = zzbphVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzf(parcelZza, this.f20082c);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(15, parcelZza);
        zzbte zzbteVarZzb = zzbtd.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbteVarZzb;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
        try {
            try {
                try {
                    return zzbtg.zzb(com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b("com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl")).zze(bVar, this.f20082c, 251815200);
                } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException unused) {
                    return null;
                }
            } catch (Exception e2) {
                throw new com.google.android.gms.ads.internal.util.client.zzr(e2);
            }
        } catch (Exception e3) {
            throw new com.google.android.gms.ads.internal.util.client.zzr(e3);
        }
    }
}
