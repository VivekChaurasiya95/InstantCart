package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbpl;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzr f20092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zzbpl f20094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f20095f;

    public h(r rVar, Context context, zzr zzrVar, String str, zzbpl zzbplVar) {
        this.b = context;
        this.f20092c = zzrVar;
        this.f20093d = str;
        this.f20094e = zzbplVar;
        this.f20095f = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, FirebaseAnalytics.Event.APP_OPEN);
        return new i2();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        j0 i0Var;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzd(parcelZza, this.f20092c);
        parcelZza.writeString(this.f20093d);
        zzaym.zzf(parcelZza, this.f20094e);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(13, parcelZza);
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
        return ((q2) this.f20095f.b).a(this.b, this.f20092c, this.f20093d, this.f20094e, 4);
    }
}
