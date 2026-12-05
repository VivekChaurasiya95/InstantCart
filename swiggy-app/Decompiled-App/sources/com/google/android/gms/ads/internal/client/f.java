package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbks;
import com.google.android.gms.internal.ads.zzbkx;
import com.google.android.gms.internal.ads.zzbky;
import com.google.android.gms.internal.ads.zzbla;
import com.google.android.gms.internal.ads.zzblf;
import com.google.android.gms.internal.ads.zzbph;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbph f20084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.ads.h5.b f20085d;

    public f(Context context, zzbph zzbphVar, com.google.android.gms.ads.h5.b bVar) {
        this.b = context;
        this.f20084c = zzbphVar;
        this.f20085d = bVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* synthetic */ Object a() {
        return new zzblf();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        zzbks zzbksVar = new zzbks(this.f20085d);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzf(parcelZza, this.f20084c);
        parcelZza.writeInt(251815200);
        zzaym.zzf(parcelZza, zzbksVar);
        Parcel parcelZzda = s0Var.zzda(16, parcelZza);
        zzbky zzbkyVarZzb = zzbkx.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbkyVarZzb;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
        try {
            try {
                try {
                    return zzbla.zzb(com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b("com.google.android.gms.ads.DynamiteH5AdsManagerCreatorImpl")).zze(bVar, this.f20084c, 251815200, new zzbks(this.f20085d));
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
