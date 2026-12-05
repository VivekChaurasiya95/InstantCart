package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbu;
import com.google.android.gms.internal.measurement.zzbw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends zzbu implements c0 {
    public e0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final byte[] D(zzbh zzbhVar, String str) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzbhVar);
        parcelA_.writeString(str);
        Parcel parcelZza = zza(9, parcelA_);
        byte[] bArrCreateByteArray = parcelZza.createByteArray();
        parcelZza.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void F(zzbh zzbhVar, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzbhVar);
        zzbw.zza(parcelA_, zzpVar);
        zzb(1, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void G(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(27, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void K(zzaf zzafVar, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzafVar);
        zzbw.zza(parcelA_, zzpVar);
        zzb(12, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void N(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(4, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void O(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(18, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final zzak R(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        Parcel parcelZza = zza(21, parcelA_);
        zzak zzakVar = (zzak) zzbw.zza(parcelZza, zzak.CREATOR);
        parcelZza.recycle();
        return zzakVar;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final String Z(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        Parcel parcelZza = zza(11, parcelA_);
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List a(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzbw.zza(parcelA_, bundle);
        Parcel parcelZza = zza(24, parcelA_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zznk.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void c0(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, bundle);
        zzbw.zza(parcelA_, zzpVar);
        zzb(28, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List e(String str, String str2, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeString(str);
        parcelA_.writeString(str2);
        zzbw.zza(parcelA_, zzpVar);
        Parcel parcelZza = zza(16, parcelA_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzaf.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List g(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeString(null);
        parcelA_.writeString(str2);
        parcelA_.writeString(str3);
        zzbw.zza(parcelA_, z);
        Parcel parcelZza = zza(15, parcelA_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzok.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void i0(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(6, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void m0(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(25, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void n(long j2, String str, String str2, String str3) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeLong(j2);
        parcelA_.writeString(str);
        parcelA_.writeString(str2);
        parcelA_.writeString(str3);
        zzb(10, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List o(String str, String str2, String str3) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeString(null);
        parcelA_.writeString(str2);
        parcelA_.writeString(str3);
        Parcel parcelZza = zza(17, parcelA_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzaf.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void q0(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(20, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final List v0(String str, String str2, boolean z, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeString(str);
        parcelA_.writeString(str2);
        zzbw.zza(parcelA_, z);
        zzbw.zza(parcelA_, zzpVar);
        Parcel parcelZza = zza(14, parcelA_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzok.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void x0(zzok zzokVar, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzokVar);
        zzbw.zza(parcelA_, zzpVar);
        zzb(2, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    public final void z0(zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, zzpVar);
        zzb(26, parcelA_);
    }

    @Override // com.google.android.gms.measurement.internal.c0
    /* JADX INFO: renamed from: a */
    public final void mo237a(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelA_ = a_();
        zzbw.zza(parcelA_, bundle);
        zzbw.zza(parcelA_, zzpVar);
        zzb(19, parcelA_);
    }
}
