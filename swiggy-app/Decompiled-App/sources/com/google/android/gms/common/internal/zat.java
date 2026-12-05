package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new com.google.android.exoplayer2.scheduler.a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20804a;
    public final Account b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f20806d;

    public zat(int i2, Account account, int i3, GoogleSignInAccount googleSignInAccount) {
        this.f20804a = i2;
        this.b = account;
        this.f20805c = i3;
        this.f20806d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20804a);
        com.facebook.internal.x.X0(parcel, 2, this.b, i2, false);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20805c);
        com.facebook.internal.x.X0(parcel, 4, this.f20806d, i2, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
