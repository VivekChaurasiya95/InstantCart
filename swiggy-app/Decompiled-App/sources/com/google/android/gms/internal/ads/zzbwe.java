package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwe extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbwe> CREATOR = new zzbwf();
    public final zzm zza;
    public final String zzb;

    public zzbwe(zzm zzmVar, String str) {
        this.zza = zzmVar;
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzm zzmVar = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, zzmVar, i2, false);
        x.Y0(parcel, 3, this.zzb, false);
        x.f1(iE1, parcel);
    }
}
