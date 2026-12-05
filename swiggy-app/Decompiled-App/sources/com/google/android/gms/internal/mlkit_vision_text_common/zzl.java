package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new zzm();
    public final zzr[] zza;
    public final zzf zzb;
    public final zzf zzc;
    public final zzf zzd;
    public final String zze;
    public final float zzf;
    public final String zzg;
    public final int zzh;
    public final boolean zzi;
    public final int zzj;
    public final int zzk;

    public zzl(zzr[] zzrVarArr, zzf zzfVar, zzf zzfVar2, zzf zzfVar3, String str, float f2, String str2, int i2, boolean z, int i3, int i4) {
        this.zza = zzrVarArr;
        this.zzb = zzfVar;
        this.zzc = zzfVar2;
        this.zzd = zzfVar3;
        this.zze = str;
        this.zzf = f2;
        this.zzg = str2;
        this.zzh = i2;
        this.zzi = z;
        this.zzj = i3;
        this.zzk = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzr[] zzrVarArr = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.b1(parcel, 2, zzrVarArr, i2);
        x.X0(parcel, 3, this.zzb, i2, false);
        x.X0(parcel, 4, this.zzc, i2, false);
        x.X0(parcel, 5, this.zzd, i2, false);
        x.Y0(parcel, 6, this.zze, false);
        float f2 = this.zzf;
        x.d1(parcel, 7, 4);
        parcel.writeFloat(f2);
        x.Y0(parcel, 8, this.zzg, false);
        int i3 = this.zzh;
        x.d1(parcel, 9, 4);
        parcel.writeInt(i3);
        boolean z = this.zzi;
        x.d1(parcel, 10, 4);
        parcel.writeInt(z ? 1 : 0);
        int i4 = this.zzj;
        x.d1(parcel, 11, 4);
        parcel.writeInt(i4);
        int i5 = this.zzk;
        x.d1(parcel, 12, 4);
        parcel.writeInt(i5);
        x.f1(iE1, parcel);
    }
}
