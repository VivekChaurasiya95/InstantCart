package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzz extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzz> CREATOR = new zzaa();
    private final int zza;
    private final String zzb;
    private final Bitmap zzc;
    private final int zzd;
    private final ParcelFileDescriptor zze;
    private final ParcelFileDescriptor zzf;

    public zzz(int i2, String str, Bitmap bitmap, int i3, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = bitmap;
        this.zzd = i3;
        this.zze = parcelFileDescriptor;
        this.zzf = parcelFileDescriptor2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.zza;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 2, this.zzb, false);
        x.X0(parcel, 3, this.zzc, i2, false);
        int i4 = this.zzd;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i4);
        x.X0(parcel, 5, this.zze, i2, false);
        x.X0(parcel, 6, this.zzf, i2, false);
        x.f1(iE1, parcel);
    }

    public final ParcelFileDescriptor zza() {
        return this.zzf;
    }

    public final ParcelFileDescriptor zzb() {
        return this.zze;
    }
}
