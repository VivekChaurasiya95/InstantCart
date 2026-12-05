package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredentialParameters extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialParameters> CREATOR = new com.google.android.gms.common.moduleinstall.b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKeyCredentialType f21004a;
    public final COSEAlgorithmIdentifier b;

    public PublicKeyCredentialParameters(String str, int i2) {
        c0.i(str);
        try {
            this.f21004a = PublicKeyCredentialType.fromString(str);
            try {
                this.b = COSEAlgorithmIdentifier.a(i2);
            } catch (COSEAlgorithmIdentifier.UnsupportedAlgorithmIdentifierException e2) {
                com.google.gson.internal.c.q(e2);
                throw null;
            }
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e3) {
            com.google.gson.internal.c.q(e3);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.f21004a.equals(publicKeyCredentialParameters.f21004a) && this.b.equals(publicKeyCredentialParameters.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21004a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21004a.toString(), false);
        x.V0(parcel, 3, Integer.valueOf(this.b.f20977a.getAlgoValue()));
        x.f1(iE1, parcel);
    }
}
