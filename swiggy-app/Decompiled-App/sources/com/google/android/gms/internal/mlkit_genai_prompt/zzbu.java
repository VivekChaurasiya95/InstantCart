package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbu extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzbu> CREATOR = new zzbv();
    private final ParcelFileDescriptor zza;
    private final String zzb;

    public zzbu(ParcelFileDescriptor parcelFileDescriptor, String str) {
        this.zza = parcelFileDescriptor;
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.zza, i2, false);
        x.Y0(parcel, 2, this.zzb, false);
        x.f1(iE1, parcel);
    }

    public final ParcelFileDescriptor zza() {
        return this.zza;
    }
}
