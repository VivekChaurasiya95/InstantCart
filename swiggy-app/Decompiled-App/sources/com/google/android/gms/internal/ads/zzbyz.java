package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbyz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbyz> CREATOR = new zzbza();
    public final String zza;
    public final String zzb;

    @Deprecated
    public final zzr zzc;
    public final zzm zzd;
    public final int zze;
    public final String zzf;

    public zzbyz(String str, String str2, zzr zzrVar, zzm zzmVar, int i2, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzrVar;
        this.zzd = zzmVar;
        this.zze = i2;
        this.zzf = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        x.Y0(parcel, 2, this.zzb, false);
        x.X0(parcel, 3, this.zzc, i2, false);
        x.X0(parcel, 4, this.zzd, i2, false);
        int i3 = this.zze;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 6, this.zzf, false);
        x.f1(iE1, parcel);
    }
}
