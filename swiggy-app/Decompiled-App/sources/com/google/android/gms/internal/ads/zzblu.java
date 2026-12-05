package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzblu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzblu> CREATOR = new zzblv();
    public final String zza;
    public final boolean zzb;
    public final int zzc;
    public final String zzd;

    public zzblu(String str, boolean z, int i2, String str2) {
        this.zza = str;
        this.zzb = z;
        this.zzc = i2;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        boolean z = this.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        int i3 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 4, this.zzd, false);
        x.f1(iE1, parcel);
    }
}
