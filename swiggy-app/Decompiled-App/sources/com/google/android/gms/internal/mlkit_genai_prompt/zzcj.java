package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcj> CREATOR = new zzck();
    private final int zza;

    public zzcj(int i2) {
        this.zza = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzcj) && this.zza == ((zzcj) obj).zza;
    }

    public final int hashCode() {
        return this.zza;
    }

    public final String toString() {
        String str;
        int i2 = this.zza;
        if (i2 == 0) {
            str = "UNSPECIFIED";
        } else if (i2 != 1) {
            str = i2 != 2 ? "Unknown" : "NOT_RETRYABLE";
        } else {
            str = "RETRYABLE";
        }
        return w.D("RetryDetails { retryGuidance = ", str, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        x.f1(iE1, parcel);
    }
}
