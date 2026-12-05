package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class zzo {
    public static final /* synthetic */ int zza = 0;

    static {
        zzo.class.getClassLoader();
    }

    private zzo() {
    }

    public static Parcelable zza(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void zzb(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(l.i(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public static void zzc(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
