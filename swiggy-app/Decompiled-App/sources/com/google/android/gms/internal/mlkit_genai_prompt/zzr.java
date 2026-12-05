package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends Exception implements SafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();
    private final int zza;
    private final int zzb;
    private final zzcj zzc;
    private final zzbp zzd;

    public zzr(int i2, int i3, String str, zzcj zzcjVar, zzbp zzbpVar) {
        super(str);
        this.zza = i2;
        this.zzb = i3;
        this.zzc = zzcjVar;
        this.zzd = zzbpVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = this.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i4);
        x.Y0(parcel, 3, getMessage(), false);
        x.X0(parcel, 4, this.zzc, i2, false);
        x.X0(parcel, 5, this.zzd, i2, false);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zzb;
    }
}
