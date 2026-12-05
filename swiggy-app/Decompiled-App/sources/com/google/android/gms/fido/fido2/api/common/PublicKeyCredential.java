package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new com.google.android.gms.common.moduleinstall.b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20985a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AuthenticatorAttestationResponse f20987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AuthenticatorAssertionResponse f20988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AuthenticatorErrorResponse f20989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AuthenticationExtensionsClientOutputs f20990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20991h;

    public PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z = false;
        }
        c0.a(z);
        this.f20985a = str;
        this.b = str2;
        this.f20986c = bArr;
        this.f20987d = authenticatorAttestationResponse;
        this.f20988e = authenticatorAssertionResponse;
        this.f20989f = authenticatorErrorResponse;
        this.f20990g = authenticationExtensionsClientOutputs;
        this.f20991h = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return j.t(this.f20985a, publicKeyCredential.f20985a) && j.t(this.b, publicKeyCredential.b) && Arrays.equals(this.f20986c, publicKeyCredential.f20986c) && j.t(this.f20987d, publicKeyCredential.f20987d) && j.t(this.f20988e, publicKeyCredential.f20988e) && j.t(this.f20989f, publicKeyCredential.f20989f) && j.t(this.f20990g, publicKeyCredential.f20990g) && j.t(this.f20991h, publicKeyCredential.f20991h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20985a, this.b, this.f20986c, this.f20988e, this.f20987d, this.f20989f, this.f20990g, this.f20991h});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20985a, false);
        x.Y0(parcel, 2, this.b, false);
        x.P0(parcel, 3, this.f20986c, false);
        x.X0(parcel, 4, this.f20987d, i2, false);
        x.X0(parcel, 5, this.f20988e, i2, false);
        x.X0(parcel, 6, this.f20989f, i2, false);
        x.X0(parcel, 7, this.f20990g, i2, false);
        x.Y0(parcel, 8, this.f20991h, false);
        x.f1(iE1, parcel);
    }
}
