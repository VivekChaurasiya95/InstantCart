package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbmg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbmg> CREATOR = new zzbmh();
    public final int zza;
    public final int zzb;
    public final String zzc;
    public final int zzd;

    public zzbmg(int i2, int i3, String str, int i4) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = str;
        this.zzd = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zzb;
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 2, this.zzc, false);
        int i4 = this.zzd;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i4);
        int i5 = this.zza;
        x.d1(parcel, 1000, 4);
        parcel.writeInt(i5);
        x.f1(iE1, parcel);
    }
}
