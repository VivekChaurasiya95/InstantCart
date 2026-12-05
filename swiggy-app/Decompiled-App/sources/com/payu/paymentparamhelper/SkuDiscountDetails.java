package com.payu.paymentparamhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;

/* JADX INFO: loaded from: classes4.dex */
public class SkuDiscountDetails implements Parcelable {
    public static final Parcelable.Creator<SkuDiscountDetails> CREATOR = new f(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f25168a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f25169c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeDouble(this.f25168a);
        parcel.writeDouble(this.b);
        parcel.writeDouble(this.f25169c);
    }
}
