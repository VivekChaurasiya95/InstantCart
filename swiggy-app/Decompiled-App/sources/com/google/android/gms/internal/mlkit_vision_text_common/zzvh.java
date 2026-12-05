package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzvh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvh> CREATOR = new zzvi();
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final boolean zzd;
    private final int zze;
    private final String zzf;
    private final boolean zzg;

    public zzvh(String str, String str2, String str3, boolean z, int i2, String str4, boolean z2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzf = str4;
        this.zze = i2;
        this.zzd = z;
        this.zzg = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        x.Y0(parcel, 2, this.zzb, false);
        x.Y0(parcel, 3, this.zzc, false);
        boolean z = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeInt(z ? 1 : 0);
        int i3 = this.zze;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 6, this.zzf, false);
        boolean z2 = this.zzg;
        x.d1(parcel, 7, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
