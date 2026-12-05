package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbp> CREATOR = new zzbq();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj instanceof zzbp;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "InferenceErrorDetails {}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        x.f1(x.e1(20293, parcel), parcel);
    }
}
