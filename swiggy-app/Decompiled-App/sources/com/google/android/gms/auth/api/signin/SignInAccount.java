package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new com.google.android.exoplayer2.offline.b(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20485a;
    public final GoogleSignInAccount b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20486c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        c0.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f20485a = str;
        c0.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f20486c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 4, this.f20485a, false);
        x.X0(parcel, 7, this.b, i2, false);
        x.Y0(parcel, 8, this.f20486c, false);
        x.f1(iE1, parcel);
    }
}
