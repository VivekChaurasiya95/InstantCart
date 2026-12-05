package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzazi;
import com.google.android.gms.internal.ads.zzbai;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends zzayk implements j0 {
    public i0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager");
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void A0(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzaym.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzdb(22, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void C(com.google.android.gms.dynamic.b bVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, bVar);
        zzdb(44, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void J(zzm zzmVar, p2 p2Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, p2Var);
        zzdb(43, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void a0(w wVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, wVar);
        zzdb(45, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void e0(zzfw zzfwVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzfwVar);
        zzdb(29, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void j(o2 o2Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, o2Var);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void j0(s sVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, sVar);
        zzdb(20, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void l(zzr zzrVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzrVar);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void n0(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzaym.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzdb(34, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void s(zzazi zzaziVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzaziVar);
        zzdb(8, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final boolean t(zzm zzmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzmVar);
        Parcel parcelZzda = zzda(4, parcelZza);
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void w(n2 n2Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, n2Var);
        zzdb(42, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void z(zzbai zzbaiVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbaiVar);
        zzdb(40, parcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzB() throws RemoteException {
        zzdb(6, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final zzr zzg() throws RemoteException {
        Parcel parcelZzda = zzda(12, zza());
        zzr zzrVar = (zzr) zzaym.zza(parcelZzda, zzr.CREATOR);
        parcelZzda.recycle();
        return zzrVar;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final a0 zzi() throws RemoteException {
        a0 zVar;
        Parcel parcelZzda = zzda(33, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
            zVar = iInterfaceQueryLocalInterface instanceof a0 ? (a0) iInterfaceQueryLocalInterface : new z(strongBinder);
        }
        parcelZzda.recycle();
        return zVar;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final r0 zzj() throws RemoteException {
        r0 p0Var;
        Parcel parcelZzda = zzda(32, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            p0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            p0Var = iInterfaceQueryLocalInterface instanceof r0 ? (r0) iInterfaceQueryLocalInterface : new p0(strongBinder);
        }
        parcelZzda.recycle();
        return p0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final s1 zzk() throws RemoteException {
        s1 q1Var;
        Parcel parcelZzda = zzda(41, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            q1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            q1Var = iInterfaceQueryLocalInterface instanceof s1 ? (s1) iInterfaceQueryLocalInterface : new q1(strongBinder);
        }
        parcelZzda.recycle();
        return q1Var;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final v1 zzl() throws RemoteException {
        v1 t1Var;
        Parcel parcelZzda = zzda(26, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            t1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            t1Var = iInterfaceQueryLocalInterface instanceof v1 ? (v1) iInterfaceQueryLocalInterface : new t1(strongBinder);
        }
        parcelZzda.recycle();
        return t1Var;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final com.google.android.gms.dynamic.a zzn() {
        return androidx.compose.ui.unit.a.d(zzda(1, zza()));
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final String zzr() throws RemoteException {
        Parcel parcelZzda = zzda(31, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzx() throws RemoteException {
        zzdb(2, zza());
    }

    @Override // com.google.android.gms.ads.internal.client.j0
    public final void zzz() throws RemoteException {
        zzdb(5, zza());
    }
}
