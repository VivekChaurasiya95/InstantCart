package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new com.google.android.gms.common.moduleinstall.a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKeyCredentialRpEntity f20992a;
    public final PublicKeyCredentialUserEntity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f20995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f20996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AuthenticatorSelectionCriteria f20997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f20998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TokenBinding f20999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AttestationConveyancePreference f21000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AuthenticationExtensions f21001k;

    public PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, ArrayList arrayList, Double d2, ArrayList arrayList2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions) {
        c0.i(publicKeyCredentialRpEntity);
        this.f20992a = publicKeyCredentialRpEntity;
        c0.i(publicKeyCredentialUserEntity);
        this.b = publicKeyCredentialUserEntity;
        c0.i(bArr);
        this.f20993c = bArr;
        c0.i(arrayList);
        this.f20994d = arrayList;
        this.f20995e = d2;
        this.f20996f = arrayList2;
        this.f20997g = authenticatorSelectionCriteria;
        this.f20998h = num;
        this.f20999i = tokenBinding;
        if (str != null) {
            try {
                this.f21000j = AttestationConveyancePreference.fromString(str);
            } catch (AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException e2) {
                com.google.gson.internal.c.q(e2);
                throw null;
            }
        } else {
            this.f21000j = null;
        }
        this.f21001k = authenticationExtensions;
    }

    public final boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        List list2 = publicKeyCredentialCreationOptions.f20994d;
        List list3 = publicKeyCredentialCreationOptions.f20996f;
        if (j.t(this.f20992a, publicKeyCredentialCreationOptions.f20992a) && j.t(this.b, publicKeyCredentialCreationOptions.b) && Arrays.equals(this.f20993c, publicKeyCredentialCreationOptions.f20993c) && j.t(this.f20995e, publicKeyCredentialCreationOptions.f20995e)) {
            List list4 = this.f20994d;
            if (list4.containsAll(list2) && list2.containsAll(list4) && ((((list = this.f20996f) == null && list3 == null) || (list != null && list3 != null && list.containsAll(list3) && list3.containsAll(list))) && j.t(this.f20997g, publicKeyCredentialCreationOptions.f20997g) && j.t(this.f20998h, publicKeyCredentialCreationOptions.f20998h) && j.t(this.f20999i, publicKeyCredentialCreationOptions.f20999i) && j.t(this.f21000j, publicKeyCredentialCreationOptions.f21000j) && j.t(this.f21001k, publicKeyCredentialCreationOptions.f21001k))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20992a, this.b, Integer.valueOf(Arrays.hashCode(this.f20993c)), this.f20994d, this.f20995e, this.f20996f, this.f20997g, this.f20998h, this.f20999i, this.f21000j, this.f21001k});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f20992a, i2, false);
        x.X0(parcel, 3, this.b, i2, false);
        x.P0(parcel, 4, this.f20993c, false);
        x.c1(parcel, 5, this.f20994d, false);
        x.R0(parcel, 6, this.f20995e);
        x.c1(parcel, 7, this.f20996f, false);
        x.X0(parcel, 8, this.f20997g, i2, false);
        x.V0(parcel, 9, this.f20998h);
        x.X0(parcel, 10, this.f20999i, i2, false);
        AttestationConveyancePreference attestationConveyancePreference = this.f21000j;
        x.Y0(parcel, 11, attestationConveyancePreference == null ? null : attestationConveyancePreference.toString(), false);
        x.X0(parcel, 12, this.f21001k, i2, false);
        x.f1(iE1, parcel);
    }
}
