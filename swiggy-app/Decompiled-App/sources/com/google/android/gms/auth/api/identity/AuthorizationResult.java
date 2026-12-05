package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new com.google.android.exoplayer2.scheduler.a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20390a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f20393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PendingIntent f20394f;

    public AuthorizationResult(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f20390a = str;
        this.b = str2;
        this.f20391c = str3;
        c0.i(arrayList);
        this.f20392d = arrayList;
        this.f20394f = pendingIntent;
        this.f20393e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return com.facebook.appevents.j.t(this.f20390a, authorizationResult.f20390a) && com.facebook.appevents.j.t(this.b, authorizationResult.b) && com.facebook.appevents.j.t(this.f20391c, authorizationResult.f20391c) && com.facebook.appevents.j.t(this.f20392d, authorizationResult.f20392d) && com.facebook.appevents.j.t(this.f20394f, authorizationResult.f20394f) && com.facebook.appevents.j.t(this.f20393e, authorizationResult.f20393e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20390a, this.b, this.f20391c, this.f20392d, this.f20394f, this.f20393e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20390a, false);
        x.Y0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f20391c, false);
        x.a1(parcel, 4, this.f20392d);
        x.X0(parcel, 5, this.f20393e, i2, false);
        x.X0(parcel, 6, this.f20394f, i2, false);
        x.f1(iE1, parcel);
    }
}
