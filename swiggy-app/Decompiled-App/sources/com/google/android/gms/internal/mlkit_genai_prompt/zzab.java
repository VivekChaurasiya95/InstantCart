package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = new zzac();
    public final int zza;
    private final String zzb;

    @Deprecated
    private final float zzc;
    private final float zzd;

    public zzab(String str, float f2, int i2, float f3) {
        this.zzb = str;
        this.zzc = f2;
        this.zza = i2;
        this.zzd = f3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zzb;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        float f2 = this.zzc;
        x.d1(parcel, 2, 4);
        parcel.writeFloat(f2);
        int i3 = this.zza;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        float f3 = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f3);
        x.f1(iE1, parcel);
    }

    public final float zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zzb;
    }
}
