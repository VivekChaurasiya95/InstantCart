package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzdt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdt> CREATOR = new zzdw();
    public final long zza;
    public final long zzb;
    public final boolean zzc;
    public final String zzd;
    public final String zze;
    public final String zzf;
    public final Bundle zzg;
    public final String zzh;

    public zzdt(long j2, long j3, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.zza = j2;
        this.zzb = j3;
        this.zzc = z;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        long j2 = this.zza;
        x.d1(parcel, 1, 8);
        parcel.writeLong(j2);
        long j3 = this.zzb;
        x.d1(parcel, 2, 8);
        parcel.writeLong(j3);
        boolean z = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        x.Y0(parcel, 4, this.zzd, false);
        x.Y0(parcel, 5, this.zze, false);
        x.Y0(parcel, 6, this.zzf, false);
        x.O0(parcel, 7, this.zzg, false);
        x.Y0(parcel, 8, this.zzh, false);
        x.f1(iE1, parcel);
    }
}
