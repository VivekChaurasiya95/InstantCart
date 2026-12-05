package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbwp;
import com.google.android.gms.internal.ads.zzbwq;
import com.google.android.gms.internal.ads.zzbxc;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzbph f20056d;

    public a(Context context, String str, zzbph zzbphVar) {
        this.b = context;
        this.f20055c = str;
        this.f20056d = zzbphVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object a() {
        r.d(this.b, "rewarded");
        return new l2();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        parcelZza.writeString(this.f20055c);
        zzaym.zzf(parcelZza, this.f20056d);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(12, parcelZza);
        zzbwq zzbwqVarZzr = zzbwp.zzr(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbwqVarZzr;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object c() {
        return zzbxc.zza(this.b, this.f20055c, this.f20056d);
    }
}
