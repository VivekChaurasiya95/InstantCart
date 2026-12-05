package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzca extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzca> CREATOR = new zzcb();
    public final int zza;
    final Bundle zzb;
    private final String zzc;

    @Deprecated
    private final float zzd;
    private final float zze;
    private final zzv zzf;

    public zzca(String str, float f2, int i2, float f3, Bundle bundle, zzv zzvVar) {
        this.zzc = str;
        this.zzd = f2;
        this.zza = i2;
        this.zze = f3;
        this.zzb = bundle;
        this.zzf = zzvVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zzc;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        float f2 = this.zzd;
        x.d1(parcel, 2, 4);
        parcel.writeFloat(f2);
        int i3 = this.zza;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        float f3 = this.zze;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f3);
        x.O0(parcel, 5, this.zzb, false);
        x.X0(parcel, 6, this.zzf, i2, false);
        x.f1(iE1, parcel);
    }

    public final float zza() {
        return this.zze;
    }

    public final zzv zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzc;
    }
}
