package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SignInPassword extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInPassword> CREATOR = new com.google.android.exoplayer2.scheduler.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20436a;
    public final String b;

    public SignInPassword(String str, String str2) {
        c0.j(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        c0.g(strTrim, "Account identifier cannot be empty");
        this.f20436a = strTrim;
        c0.f(str2);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return com.facebook.appevents.j.t(this.f20436a, signInPassword.f20436a) && com.facebook.appevents.j.t(this.b, signInPassword.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20436a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20436a, false);
        x.Y0(parcel, 2, this.b, false);
        x.f1(iE1, parcel);
    }
}
