package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzag implements SafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new zzah();
    private final zzki zza;
    private final zzbs zzb;
    private final int zzc;

    public zzag(List list, zzbs zzbsVar, int i2) {
        this.zza = zzki.zzk(list);
        this.zzb = zzbsVar;
        this.zzc = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzki zzkiVar = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, zzkiVar, false);
        x.X0(parcel, 2, this.zzb, i2, false);
        int i3 = this.zzc;
        x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }

    public final int zza() {
        return this.zzc;
    }

    public final zzbs zzb() {
        return this.zzb;
    }

    public final zzki zzc() {
        return this.zza;
    }
}
