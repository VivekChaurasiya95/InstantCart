package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbfv;
import com.google.android.gms.internal.ads.zzbhd;
import com.google.android.gms.internal.ads.zzbhg;
import com.google.android.gms.internal.ads.zzbhj;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbhm;
import com.google.android.gms.internal.ads.zzbhn;
import com.google.android.gms.internal.ads.zzbhq;
import com.google.android.gms.internal.ads.zzbht;
import com.google.android.gms.internal.ads.zzbmo;

/* JADX INFO: loaded from: classes4.dex */
public final class h2 extends zzayl implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f20096a;

    public h2() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void Y(o2 o2Var) {
        this.f20096a = o2Var;
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void m(zzbfv zzbfvVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void x(String str, zzbhn zzbhnVar, zzbhk zzbhkVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        a0 zVar;
        switch (i2) {
            case 1:
                g2 g2Var = new g2(this);
                parcel2.writeNoException();
                zzaym.zzf(parcel2, g2Var);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new z(strongBinder);
                }
                zzaym.zzc(parcel);
                this.f20096a = zVar;
                parcel2.writeNoException();
                return true;
            case 3:
                zzbhd.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                zzbhg.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.readString();
                zzbhm.zzb(parcel.readStrongBinder());
                zzbhj.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null && !(strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider") instanceof t0)) {
                    new t0(strongBinder2);
                }
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 8:
                zzbhq.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 9:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbht.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbmo.zzb(parcel.readStrongBinder());
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 15:
                zzaym.zzc(parcel);
                parcel2.writeNoException();
                return true;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final e0 zze() {
        return new g2(this);
    }

    @Override // com.google.android.gms.ads.internal.client.g0
    public final void y0(zzbht zzbhtVar) {
    }
}
