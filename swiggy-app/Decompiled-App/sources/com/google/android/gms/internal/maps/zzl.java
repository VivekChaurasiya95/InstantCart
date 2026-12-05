package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.a;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzl extends zza implements zzn {
    public zzl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final boolean zzA() throws RemoteException {
        Parcel parcelZzJ = zzJ(16, zza());
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final double zzd() throws RemoteException {
        Parcel parcelZzJ = zzJ(6, zza());
        double d2 = parcelZzJ.readDouble();
        parcelZzJ.recycle();
        return d2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final float zze() throws RemoteException {
        Parcel parcelZzJ = zzJ(8, zza());
        float f2 = parcelZzJ.readFloat();
        parcelZzJ.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final float zzf() throws RemoteException {
        Parcel parcelZzJ = zzJ(14, zza());
        float f2 = parcelZzJ.readFloat();
        parcelZzJ.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int zzg() throws RemoteException {
        Parcel parcelZzJ = zzJ(12, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int zzh() throws RemoteException {
        Parcel parcelZzJ = zzJ(10, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int zzi() throws RemoteException {
        Parcel parcelZzJ = zzJ(18, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final a zzj() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzJ(24, zza()));
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final LatLng zzk() throws RemoteException {
        Parcel parcelZzJ = zzJ(4, zza());
        LatLng latLng = (LatLng) zzc.zza(parcelZzJ, LatLng.CREATOR);
        parcelZzJ.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final String zzl() throws RemoteException {
        Parcel parcelZzJ = zzJ(2, zza());
        String string = parcelZzJ.readString();
        parcelZzJ.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final List zzm() throws RemoteException {
        Parcel parcelZzJ = zzJ(22, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzJ.createTypedArrayList(PatternItem.CREATOR);
        parcelZzJ.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzn() throws RemoteException {
        zzc(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzo(LatLng latLng) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, latLng);
        zzc(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzp(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzc(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzq(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzc(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzr(double d2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeDouble(d2);
        zzc(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzs(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzc(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzt(List list) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzc(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzu(float f2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f2);
        zzc(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzv(a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzg(parcelZza, aVar);
        zzc(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzw(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzc(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final void zzx(float f2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f2);
        zzc(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final boolean zzy(zzn zznVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzg(parcelZza, zznVar);
        Parcel parcelZzJ = zzJ(17, parcelZza);
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final boolean zzz() throws RemoteException {
        Parcel parcelZzJ = zzJ(20, zza());
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }
}
