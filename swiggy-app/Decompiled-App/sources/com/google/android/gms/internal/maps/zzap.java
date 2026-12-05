package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.a;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.StyleSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzap extends zza implements zzar {
    public zzap(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzA(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzc(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzB(float f2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f2);
        zzc(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzC(float f2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f2);
        zzc(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final boolean zzD(zzar zzarVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzg(parcelZza, zzarVar);
        Parcel parcelZzJ = zzJ(15, parcelZza);
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final boolean zzE() throws RemoteException {
        Parcel parcelZzJ = zzJ(18, zza());
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final boolean zzF() throws RemoteException {
        Parcel parcelZzJ = zzJ(14, zza());
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final boolean zzG() throws RemoteException {
        Parcel parcelZzJ = zzJ(12, zza());
        boolean zZzh = zzc.zzh(parcelZzJ);
        parcelZzJ.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final float zzd() throws RemoteException {
        Parcel parcelZzJ = zzJ(6, zza());
        float f2 = parcelZzJ.readFloat();
        parcelZzJ.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final float zze() throws RemoteException {
        Parcel parcelZzJ = zzJ(10, zza());
        float f2 = parcelZzJ.readFloat();
        parcelZzJ.recycle();
        return f2;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final int zzf() throws RemoteException {
        Parcel parcelZzJ = zzJ(8, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final int zzg() throws RemoteException {
        Parcel parcelZzJ = zzJ(24, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final int zzh() throws RemoteException {
        Parcel parcelZzJ = zzJ(16, zza());
        int i2 = parcelZzJ.readInt();
        parcelZzJ.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final a zzi() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzJ(28, zza()));
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final Cap zzj() throws RemoteException {
        Parcel parcelZzJ = zzJ(22, zza());
        Cap cap = (Cap) zzc.zza(parcelZzJ, Cap.CREATOR);
        parcelZzJ.recycle();
        return cap;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final Cap zzk() throws RemoteException {
        Parcel parcelZzJ = zzJ(20, zza());
        Cap cap = (Cap) zzc.zza(parcelZzJ, Cap.CREATOR);
        parcelZzJ.recycle();
        return cap;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final String zzl() throws RemoteException {
        Parcel parcelZzJ = zzJ(2, zza());
        String string = parcelZzJ.readString();
        parcelZzJ.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final List zzm() throws RemoteException {
        Parcel parcelZzJ = zzJ(26, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzJ.createTypedArrayList(PatternItem.CREATOR);
        parcelZzJ.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final List zzn() throws RemoteException {
        Parcel parcelZzJ = zzJ(4, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzJ.createTypedArrayList(LatLng.CREATOR);
        parcelZzJ.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final List zzo() throws RemoteException {
        Parcel parcelZzJ = zzJ(30, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzJ.createTypedArrayList(StyleSpan.CREATOR);
        parcelZzJ.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzp() throws RemoteException {
        zzc(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzq(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzc(17, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzr(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzc(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzs(Cap cap) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, cap);
        zzc(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzt(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzc(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzu(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzc(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzv(List list) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzc(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzw(List list) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzc(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzx(List list) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzc(29, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzy(Cap cap) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, cap);
        zzc(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzar
    public final void zzz(a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzg(parcelZza, aVar);
        zzc(27, parcelZza);
    }
}
