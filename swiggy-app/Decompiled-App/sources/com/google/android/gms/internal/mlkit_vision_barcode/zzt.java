package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new zzag();
    public String zza;
    public String zzb;
    public int zzc;

    public zzt(String str, String str2, int i2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.zza, false);
        x.Y0(parcel, 3, this.zzb, false);
        int i3 = this.zzc;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }

    public zzt() {
    }
}
