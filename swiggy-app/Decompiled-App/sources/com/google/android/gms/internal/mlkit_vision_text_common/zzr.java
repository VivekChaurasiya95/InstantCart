package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();
    public final zzn[] zza;
    public final zzf zzb;
    public final zzf zzc;
    public final String zzd;
    public final float zze;
    public final String zzf;
    public final boolean zzg;

    public zzr(zzn[] zznVarArr, zzf zzfVar, zzf zzfVar2, String str, float f2, String str2, boolean z) {
        this.zza = zznVarArr;
        this.zzb = zzfVar;
        this.zzc = zzfVar2;
        this.zzd = str;
        this.zze = f2;
        this.zzf = str2;
        this.zzg = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzn[] zznVarArr = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.b1(parcel, 2, zznVarArr, i2);
        x.X0(parcel, 3, this.zzb, i2, false);
        x.X0(parcel, 4, this.zzc, i2, false);
        x.Y0(parcel, 5, this.zzd, false);
        float f2 = this.zze;
        x.d1(parcel, 6, 4);
        parcel.writeFloat(f2);
        x.Y0(parcel, 7, this.zzf, false);
        boolean z = this.zzg;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
