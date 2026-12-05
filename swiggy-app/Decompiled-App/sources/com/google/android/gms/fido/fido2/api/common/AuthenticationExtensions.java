package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new com.google.android.gms.common.moduleinstall.b(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FidoAppIdExtension f20948a;
    public final zzs b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UserVerificationMethodExtension f20949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zzz f20950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzab f20951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zzad f20952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzu f20953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzag f20954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GoogleThirdPartyPaymentExtension f20955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final zzai f20956j;

    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzai zzaiVar) {
        this.f20948a = fidoAppIdExtension;
        this.f20949c = userVerificationMethodExtension;
        this.b = zzsVar;
        this.f20950d = zzzVar;
        this.f20951e = zzabVar;
        this.f20952f = zzadVar;
        this.f20953g = zzuVar;
        this.f20954h = zzagVar;
        this.f20955i = googleThirdPartyPaymentExtension;
        this.f20956j = zzaiVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return j.t(this.f20948a, authenticationExtensions.f20948a) && j.t(this.b, authenticationExtensions.b) && j.t(this.f20949c, authenticationExtensions.f20949c) && j.t(this.f20950d, authenticationExtensions.f20950d) && j.t(this.f20951e, authenticationExtensions.f20951e) && j.t(this.f20952f, authenticationExtensions.f20952f) && j.t(this.f20953g, authenticationExtensions.f20953g) && j.t(this.f20954h, authenticationExtensions.f20954h) && j.t(this.f20955i, authenticationExtensions.f20955i) && j.t(this.f20956j, authenticationExtensions.f20956j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20948a, this.b, this.f20949c, this.f20950d, this.f20951e, this.f20952f, this.f20953g, this.f20954h, this.f20955i, this.f20956j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f20948a, i2, false);
        x.X0(parcel, 3, this.b, i2, false);
        x.X0(parcel, 4, this.f20949c, i2, false);
        x.X0(parcel, 5, this.f20950d, i2, false);
        x.X0(parcel, 6, this.f20951e, i2, false);
        x.X0(parcel, 7, this.f20952f, i2, false);
        x.X0(parcel, 8, this.f20953g, i2, false);
        x.X0(parcel, 9, this.f20954h, i2, false);
        x.X0(parcel, 10, this.f20955i, i2, false);
        x.X0(parcel, 11, this.f20956j, i2, false);
        x.f1(iE1, parcel);
    }
}
