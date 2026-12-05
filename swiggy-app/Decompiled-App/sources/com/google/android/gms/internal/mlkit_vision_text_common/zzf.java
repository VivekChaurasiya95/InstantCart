package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new zzg();
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final float zze;

    public zzf(int i2, int i3, int i4, int i5, float f2) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = f2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zza;
        int iE1 = x.e1(20293, parcel);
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
        float f2 = this.zze;
        x.d1(parcel, 6, 4);
        parcel.writeFloat(f2);
        x.f1(iE1, parcel);
    }
}
