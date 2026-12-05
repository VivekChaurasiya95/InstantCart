package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = new zzaw();
    final int zza;
    public final String zzb;
    public final int zzc;

    public zzav(int i2, String str, int i3) {
        this.zza = 1;
        c0.i(str);
        this.zzb = str;
        this.zzc = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 2, this.zzb, false);
        int i4 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i4);
        x.f1(iE1, parcel);
    }

    public zzav(String str, int i2) {
        this(1, str, i2);
    }
}
