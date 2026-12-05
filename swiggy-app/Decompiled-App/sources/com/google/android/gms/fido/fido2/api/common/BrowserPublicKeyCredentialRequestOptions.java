package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BrowserPublicKeyCredentialRequestOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialRequestOptions> CREATOR = new com.google.android.gms.common.moduleinstall.a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKeyCredentialRequestOptions f20975a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20976c;

    public BrowserPublicKeyCredentialRequestOptions(PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, Uri uri, byte[] bArr) {
        c0.i(publicKeyCredentialRequestOptions);
        this.f20975a = publicKeyCredentialRequestOptions;
        c0.i(uri);
        c0.b(uri.getScheme() != null, "origin scheme must be non-empty");
        c0.b(uri.getAuthority() != null, "origin authority must be non-empty");
        this.b = uri;
        c0.b(bArr == null || bArr.length == 32, "clientDataHash must be 32 bytes long");
        this.f20976c = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialRequestOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialRequestOptions browserPublicKeyCredentialRequestOptions = (BrowserPublicKeyCredentialRequestOptions) obj;
        return j.t(this.f20975a, browserPublicKeyCredentialRequestOptions.f20975a) && j.t(this.b, browserPublicKeyCredentialRequestOptions.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20975a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f20975a, i2, false);
        x.X0(parcel, 3, this.b, i2, false);
        x.P0(parcel, 4, this.f20976c, false);
        x.f1(iE1, parcel);
    }
}
