package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/AuthenticationToken;", "Landroid/os/Parcelable;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AuthenticationToken implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = new com.google.android.gms.maps.model.j(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15891a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AuthenticationTokenHeader f15892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AuthenticationTokenClaims f15893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15894e;

    public AuthenticationToken(Parcel parcel) {
        String string = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string, CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
        this.f15891a = string;
        String string2 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string2, "expectedNonce");
        this.b = string2;
        Parcelable parcelable = parcel.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (parcelable == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f15892c = (AuthenticationTokenHeader) parcelable;
        Parcelable parcelable2 = parcel.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
        if (parcelable2 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f15893d = (AuthenticationTokenClaims) parcelable2;
        String string3 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string3, "signature");
        this.f15894e = string3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationToken)) {
            return false;
        }
        AuthenticationToken authenticationToken = (AuthenticationToken) obj;
        return Intrinsics.e(this.f15891a, authenticationToken.f15891a) && Intrinsics.e(this.b, authenticationToken.b) && Intrinsics.e(this.f15892c, authenticationToken.f15892c) && Intrinsics.e(this.f15893d, authenticationToken.f15893d) && Intrinsics.e(this.f15894e, authenticationToken.f15894e);
    }

    public final int hashCode() {
        return this.f15894e.hashCode() + ((this.f15893d.hashCode() + ((this.f15892c.hashCode() + defpackage.w.b(defpackage.w.b(527, 31, this.f15891a), 31, this.b)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f15891a);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.f15892c, i2);
        parcel.writeParcelable(this.f15893d, i2);
        parcel.writeString(this.f15894e);
    }
}
