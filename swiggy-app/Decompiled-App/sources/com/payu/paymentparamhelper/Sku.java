package com.payu.paymentparamhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;

/* JADX INFO: loaded from: classes4.dex */
public class Sku implements Parcelable {
    public static final Parcelable.Creator<Sku> CREATOR = new e(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25164a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25167e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25164a);
        parcel.writeString(this.b);
        parcel.writeInt(this.f25165c);
        parcel.writeByte(this.f25166d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f25167e);
    }
}
