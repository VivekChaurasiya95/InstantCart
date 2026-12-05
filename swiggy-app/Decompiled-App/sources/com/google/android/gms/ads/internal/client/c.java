package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbui;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends t {
    public final /* synthetic */ OutOfContextTestingActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbph f20072c;

    public c(OutOfContextTestingActivity outOfContextTestingActivity, zzbph zzbphVar) {
        this.b = outOfContextTestingActivity;
        this.f20072c = zzbphVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, "out_of_context_tester");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        OutOfContextTestingActivity outOfContextTestingActivity = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(outOfContextTestingActivity);
        zzbcv.zza(outOfContextTestingActivity);
        o1 o1Var = null;
        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzjH)).booleanValue()) {
            Parcel parcelZza = s0Var.zza();
            zzaym.zzf(parcelZza, bVar);
            zzaym.zzf(parcelZza, this.f20072c);
            parcelZza.writeInt(251815200);
            Parcel parcelZzda = s0Var.zzda(17, parcelZza);
            IBinder strongBinder = parcelZzda.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
                o1Var = iInterfaceQueryLocalInterface instanceof o1 ? (o1) iInterfaceQueryLocalInterface : new o1(strongBinder);
            }
            parcelZzda.recycle();
        }
        return o1Var;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        OutOfContextTestingActivity outOfContextTestingActivity = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(outOfContextTestingActivity);
        zzbcv.zza(outOfContextTestingActivity);
        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzjH)).booleanValue()) {
            try {
                return ((p1) in.swiggy.android.feature.fingerprint.e.y0(outOfContextTestingActivity, "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl", new in.swiggy.android.discovery.sheets.a(29))).d(bVar, this.f20072c);
            } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e2) {
                zzbui.zza(outOfContextTestingActivity).zzh(e2, "ClientApiBroker.getOutOfContextTester");
            }
        }
        return null;
    }
}
