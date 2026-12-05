package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzbyv;
import com.google.android.gms.internal.ads.zzbyx;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbph f20074c;

    public d(Context context, zzbph zzbphVar) {
        this.b = context;
        this.f20074c = zzbphVar;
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
        zzaym.zzf(parcelZza, this.f20074c);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(14, parcelZza);
        zzbyv zzbyvVarZzb = zzbyu.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbyvVarZzb;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
        try {
            try {
                try {
                    return zzbyx.zzb(com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b("com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl")).zze(bVar, this.f20074c, 251815200);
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
