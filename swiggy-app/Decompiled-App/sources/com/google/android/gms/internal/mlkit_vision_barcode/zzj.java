package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new zzw();
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public String zzh;

    public zzj(int i2, int i3, int i4, int i5, int i6, int i7, boolean z, String str) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = z;
        this.zzh = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = this.zzb;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i4);
        int i5 = this.zzc;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i5);
        int i6 = this.zzd;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i6);
        int i7 = this.zze;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i7);
        int i8 = this.zzf;
        x.d1(parcel, 7, 4);
        parcel.writeInt(i8);
        boolean z = this.zzg;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        x.Y0(parcel, 9, this.zzh, false);
        x.f1(iE1, parcel);
    }

    public zzj() {
    }
}
