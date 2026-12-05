package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzby extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzby> CREATOR = new zzbz();
    private final List zza;
    private final ParcelFileDescriptor zzb;

    public zzby(List list, ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = list;
        this.zzb = parcelFileDescriptor;
    }

    public static zzby zzb(List list, ParcelFileDescriptor parcelFileDescriptor) {
        return new zzby(list, parcelFileDescriptor);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        List list = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, list, false);
        x.X0(parcel, 2, this.zzb, i2, false);
        x.f1(iE1, parcel);
    }

    public final ParcelFileDescriptor zza() {
        return this.zzb;
    }
}
