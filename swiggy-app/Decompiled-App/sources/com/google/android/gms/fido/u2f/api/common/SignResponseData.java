package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SignResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<SignResponseData> CREATOR = new com.google.android.gms.common.moduleinstall.b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21060a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f21061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f21062d;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        c0.i(bArr);
        this.f21060a = bArr;
        c0.i(str);
        this.b = str;
        c0.i(bArr2);
        this.f21061c = bArr2;
        c0.i(bArr3);
        this.f21062d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.f21060a, signResponseData.f21060a) && j.t(this.b, signResponseData.b) && Arrays.equals(this.f21061c, signResponseData.f21061c) && Arrays.equals(this.f21062d, signResponseData.f21062d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f21060a)), this.b, Integer.valueOf(Arrays.hashCode(this.f21061c)), Integer.valueOf(Arrays.hashCode(this.f21062d))});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzbf zzbfVarZzd = zzbf.zzd();
        byte[] bArr = this.f21060a;
        zzajVarZza.zzb("keyHandle", zzbfVarZzd.zze(bArr, 0, bArr.length));
        zzajVarZza.zzb("clientDataString", this.b);
        zzbf zzbfVarZzd2 = zzbf.zzd();
        byte[] bArr2 = this.f21061c;
        zzajVarZza.zzb("signatureData", zzbfVarZzd2.zze(bArr2, 0, bArr2.length));
        zzbf zzbfVarZzd3 = zzbf.zzd();
        byte[] bArr3 = this.f21062d;
        zzajVarZza.zzb("application", zzbfVarZzd3.zze(bArr3, 0, bArr3.length));
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f21060a, false);
        x.Y0(parcel, 3, this.b, false);
        x.P0(parcel, 4, this.f21061c, false);
        x.P0(parcel, 5, this.f21062d, false);
        x.f1(iE1, parcel);
    }
}
