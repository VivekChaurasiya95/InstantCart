package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.fido.zzaj;
import com.google.android.gms.internal.fido.zzak;
import com.google.android.gms.internal.fido.zzbf;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new com.google.android.gms.common.moduleinstall.a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f20965a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f20967d;

    public AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        c0.i(bArr);
        this.f20965a = bArr;
        c0.i(bArr2);
        this.b = bArr2;
        c0.i(bArr3);
        this.f20966c = bArr3;
        c0.i(strArr);
        this.f20967d = strArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.f20965a, authenticatorAttestationResponse.f20965a) && Arrays.equals(this.b, authenticatorAttestationResponse.b) && Arrays.equals(this.f20966c, authenticatorAttestationResponse.f20966c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f20965a)), Integer.valueOf(Arrays.hashCode(this.b)), Integer.valueOf(Arrays.hashCode(this.f20966c))});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzbf zzbfVarZzd = zzbf.zzd();
        byte[] bArr = this.f20965a;
        zzajVarZza.zzb("keyHandle", zzbfVarZzd.zze(bArr, 0, bArr.length));
        zzbf zzbfVarZzd2 = zzbf.zzd();
        byte[] bArr2 = this.b;
        zzajVarZza.zzb("clientDataJSON", zzbfVarZzd2.zze(bArr2, 0, bArr2.length));
        zzbf zzbfVarZzd3 = zzbf.zzd();
        byte[] bArr3 = this.f20966c;
        zzajVarZza.zzb("attestationObject", zzbfVarZzd3.zze(bArr3, 0, bArr3.length));
        zzajVarZza.zzb("transports", Arrays.toString(this.f20967d));
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f20965a, false);
        x.P0(parcel, 3, this.b, false);
        x.P0(parcel, 4, this.f20966c, false);
        x.Z0(parcel, 5, this.f20967d, false);
        x.f1(iE1, parcel);
    }
}
