package com.google.android.gms.internal.mlkit_vision_text_common;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzvj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzvj> CREATOR = new zzvk();
    private final String zza;
    private final Rect zzb;
    private final List zzc;
    private final float zzd;
    private final float zze;

    public zzvj(String str, Rect rect, List list, float f2, float f3) {
        this.zza = str;
        this.zzb = rect;
        this.zzc = list;
        this.zzd = f2;
        this.zze = f3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        String str = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, str, false);
        x.X0(parcel, 2, this.zzb, i2, false);
        x.c1(parcel, 3, this.zzc, false);
        float f2 = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f2);
        float f3 = this.zze;
        x.d1(parcel, 5, 4);
        parcel.writeFloat(f3);
        x.f1(iE1, parcel);
    }

    public final float zza() {
        return this.zze;
    }

    public final float zzb() {
        return this.zzd;
    }

    public final Rect zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zza;
    }

    public final List zze() {
        return this.zzc;
    }
}
