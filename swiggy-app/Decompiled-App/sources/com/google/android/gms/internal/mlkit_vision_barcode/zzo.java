package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new zzab();
    public double zza;
    public double zzb;

    public zzo(double d2, double d3) {
        this.zza = d2;
        this.zzb = d3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        double d2 = this.zza;
        x.d1(parcel, 2, 8);
        parcel.writeDouble(d2);
        double d3 = this.zzb;
        x.d1(parcel, 3, 8);
        parcel.writeDouble(d3);
        x.f1(iE1, parcel);
    }

    public zzo() {
    }
}
