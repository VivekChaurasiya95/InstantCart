package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.d1;
import com.google.android.gms.ads.internal.client.h1;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.r1;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbhy extends zzayk implements zzbia {
    public zzbhy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzA() throws RemoteException {
        zzdb(28, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzB(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        zzdb(33, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzC(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        zzdb(17, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzD() throws RemoteException {
        zzdb(27, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzE(d1 d1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, d1Var);
        zzdb(26, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzF(n1 n1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, n1Var);
        zzdb(32, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzG(zzbhx zzbhxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbhxVar);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final boolean zzH() throws RemoteException {
        Parcel parcelZzda = zzda(30, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final boolean zzI() throws RemoteException {
        Parcel parcelZzda = zzda(24, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final boolean zzJ(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        Parcel parcelZzda = zzda(16, parcelZza);
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final double zze() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        double d2 = parcelZzda.readDouble();
        parcelZzda.recycle();
        return d2;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final Bundle zzf() throws RemoteException {
        Parcel parcelZzda = zzda(20, zza());
        Bundle bundle = (Bundle) zzaym.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final s1 zzg() throws RemoteException {
        Parcel parcelZzda = zzda(31, zza());
        s1 s1VarD = r1.d(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return s1VarD;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final v1 zzh() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final zzbfz zzi() throws RemoteException {
        zzbfz zzbfxVar;
        Parcel parcelZzda = zzda(14, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbfxVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zzbfxVar = iInterfaceQueryLocalInterface instanceof zzbfz ? (zzbfz) iInterfaceQueryLocalInterface : new zzbfx(strongBinder);
        }
        parcelZzda.recycle();
        return zzbfxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final zzbgd zzj() throws RemoteException {
        zzbgd zzbgbVar;
        Parcel parcelZzda = zzda(29, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbgbVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            zzbgbVar = iInterfaceQueryLocalInterface instanceof zzbgd ? (zzbgd) iInterfaceQueryLocalInterface : new zzbgb(strongBinder);
        }
        parcelZzda.recycle();
        return zzbgbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final zzbgg zzk() throws RemoteException {
        zzbgg zzbgeVar;
        Parcel parcelZzda = zzda(5, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbgeVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzbgeVar = iInterfaceQueryLocalInterface instanceof zzbgg ? (zzbgg) iInterfaceQueryLocalInterface : new zzbge(strongBinder);
        }
        parcelZzda.recycle();
        return zzbgeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final com.google.android.gms.dynamic.a zzl() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(19, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final com.google.android.gms.dynamic.a zzm() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(18, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzn() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzo() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzp() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzq() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzr() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzs() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final String zzt() throws RemoteException {
        Parcel parcelZzda = zzda(9, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final List zzu() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        ArrayList arrayListZzb = zzaym.zzb(parcelZzda);
        parcelZzda.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final List zzv() throws RemoteException {
        Parcel parcelZzda = zzda(23, zza());
        ArrayList arrayListZzb = zzaym.zzb(parcelZzda);
        parcelZzda.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzw() throws RemoteException {
        zzdb(22, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzx() throws RemoteException {
        zzdb(13, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzy(h1 h1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, h1Var);
        zzdb(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbia
    public final void zzz(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, bundle);
        zzdb(15, parcelZza);
    }
}
