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
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new com.google.android.gms.common.moduleinstall.b(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f20961a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f20963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f20964e;

    public AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        c0.i(bArr);
        this.f20961a = bArr;
        c0.i(bArr2);
        this.b = bArr2;
        c0.i(bArr3);
        this.f20962c = bArr3;
        c0.i(bArr4);
        this.f20963d = bArr4;
        this.f20964e = bArr5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.f20961a, authenticatorAssertionResponse.f20961a) && Arrays.equals(this.b, authenticatorAssertionResponse.b) && Arrays.equals(this.f20962c, authenticatorAssertionResponse.f20962c) && Arrays.equals(this.f20963d, authenticatorAssertionResponse.f20963d) && Arrays.equals(this.f20964e, authenticatorAssertionResponse.f20964e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f20961a)), Integer.valueOf(Arrays.hashCode(this.b)), Integer.valueOf(Arrays.hashCode(this.f20962c)), Integer.valueOf(Arrays.hashCode(this.f20963d)), Integer.valueOf(Arrays.hashCode(this.f20964e))});
    }

    public final String toString() {
        zzaj zzajVarZza = zzak.zza(this);
        zzbf zzbfVarZzd = zzbf.zzd();
        byte[] bArr = this.f20961a;
        zzajVarZza.zzb("keyHandle", zzbfVarZzd.zze(bArr, 0, bArr.length));
        zzbf zzbfVarZzd2 = zzbf.zzd();
        byte[] bArr2 = this.b;
        zzajVarZza.zzb("clientDataJSON", zzbfVarZzd2.zze(bArr2, 0, bArr2.length));
        zzbf zzbfVarZzd3 = zzbf.zzd();
        byte[] bArr3 = this.f20962c;
        zzajVarZza.zzb("authenticatorData", zzbfVarZzd3.zze(bArr3, 0, bArr3.length));
        zzbf zzbfVarZzd4 = zzbf.zzd();
        byte[] bArr4 = this.f20963d;
        zzajVarZza.zzb("signature", zzbfVarZzd4.zze(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f20964e;
        if (bArr5 != null) {
            zzajVarZza.zzb("userHandle", zzbf.zzd().zze(bArr5, 0, bArr5.length));
        }
        return zzajVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f20961a, false);
        x.P0(parcel, 3, this.b, false);
        x.P0(parcel, 4, this.f20962c, false);
        x.P0(parcel, 5, this.f20963d, false);
        x.P0(parcel, 6, this.f20964e, false);
        x.f1(iE1, parcel);
    }
}
