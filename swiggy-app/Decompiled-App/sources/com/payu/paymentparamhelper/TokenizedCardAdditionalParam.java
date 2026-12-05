package com.payu.paymentparamhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;

/* JADX INFO: loaded from: classes4.dex */
public class TokenizedCardAdditionalParam implements Parcelable {
    public static final Parcelable.Creator<TokenizedCardAdditionalParam> CREATOR = new e(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25170a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25172d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25170a);
        parcel.writeString(this.b);
        parcel.writeString(this.f25171c);
        parcel.writeString(this.f25172d);
    }
}
