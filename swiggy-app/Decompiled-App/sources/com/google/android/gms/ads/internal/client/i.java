package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzr f20097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f20099e;

    public i(r rVar, Context context, zzr zzrVar, String str) {
        this.b = context;
        this.f20097c = zzrVar;
        this.f20098d = str;
        this.f20099e = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, "search");
        return new i2();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        j0 i0Var;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzd(parcelZza, this.f20097c);
        parcelZza.writeString(this.f20098d);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(10, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            i0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            i0Var = iInterfaceQueryLocalInterface instanceof j0 ? (j0) iInterfaceQueryLocalInterface : new i0(strongBinder);
        }
        parcelZzda.recycle();
        return i0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object c() {
        return ((q2) this.f20099e.b).a(this.b, this.f20097c, this.f20098d, null, 3);
    }
}
