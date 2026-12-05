package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbw extends AbstractSafeParcelable implements SafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new zzbx();
    private final int zza;
    private final String zzb;
    private final Bitmap zzc;
    private final int zzd;
    private final ParcelFileDescriptor zze;
    private final boolean zzf;
    private final zzbu zzg;

    public zzbw(int i2, String str, Bitmap bitmap, int i3, ParcelFileDescriptor parcelFileDescriptor, boolean z, zzbu zzbuVar) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = bitmap;
        this.zzd = i3;
        this.zze = parcelFileDescriptor;
        this.zzf = z;
        this.zzg = zzbuVar;
    }

    public static zzbw zzc(int i2, String str) {
        return new zzbw(0, str, null, 0, null, false, null);
    }

    public static zzbw zzd(int i2, Bitmap bitmap, boolean z) {
        return new zzbw(0, null, bitmap, 1, null, false, null);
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
        boolean z = this.zzf;
        x.d1(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        x.X0(parcel, 7, this.zzg, i2, false);
        x.f1(iE1, parcel);
    }

    public final ParcelFileDescriptor zza() {
        return this.zze;
    }

    public final zzbu zzb() {
        return this.zzg;
    }
}
