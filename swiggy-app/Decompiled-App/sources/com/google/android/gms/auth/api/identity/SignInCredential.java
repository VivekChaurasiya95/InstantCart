package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class SignInCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInCredential> CREATOR = new com.google.android.exoplayer2.offline.b(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20428a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f20431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PublicKeyCredential f20435i;

    public SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        c0.i(str);
        this.f20428a = str;
        this.b = str2;
        this.f20429c = str3;
        this.f20430d = str4;
        this.f20431e = uri;
        this.f20432f = str5;
        this.f20433g = str6;
        this.f20434h = str7;
        this.f20435i = publicKeyCredential;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return com.facebook.appevents.j.t(this.f20428a, signInCredential.f20428a) && com.facebook.appevents.j.t(this.b, signInCredential.b) && com.facebook.appevents.j.t(this.f20429c, signInCredential.f20429c) && com.facebook.appevents.j.t(this.f20430d, signInCredential.f20430d) && com.facebook.appevents.j.t(this.f20431e, signInCredential.f20431e) && com.facebook.appevents.j.t(this.f20432f, signInCredential.f20432f) && com.facebook.appevents.j.t(this.f20433g, signInCredential.f20433g) && com.facebook.appevents.j.t(this.f20434h, signInCredential.f20434h) && com.facebook.appevents.j.t(this.f20435i, signInCredential.f20435i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20428a, this.b, this.f20429c, this.f20430d, this.f20431e, this.f20432f, this.f20433g, this.f20434h, this.f20435i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20428a, false);
        x.Y0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f20429c, false);
        x.Y0(parcel, 4, this.f20430d, false);
        x.X0(parcel, 5, this.f20431e, i2, false);
        x.Y0(parcel, 6, this.f20432f, false);
        x.Y0(parcel, 7, this.f20433g, false);
        x.Y0(parcel, 8, this.f20434h, false);
        x.X0(parcel, 9, this.f20435i, i2, false);
        x.f1(iE1, parcel);
    }
}
