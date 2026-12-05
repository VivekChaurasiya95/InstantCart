package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new zzao();
    public int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    public int zze;

    public zzan(int i2, int i3, int i4, long j2, int i5) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = j2;
        this.zze = i5;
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
        long j2 = this.zzd;
        x.d1(parcel, 5, 8);
        parcel.writeLong(j2);
        int i6 = this.zze;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i6);
        x.f1(iE1, parcel);
    }

    public zzan() {
    }
}
