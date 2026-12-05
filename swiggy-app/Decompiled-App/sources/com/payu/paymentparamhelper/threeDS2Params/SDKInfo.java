package com.payu.paymentparamhelper.threeDS2Params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;

/* JADX INFO: loaded from: classes4.dex */
public class SDKInfo implements Parcelable {
    public static final Parcelable.Creator<SDKInfo> CREATOR = new e(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25197a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SDKEphemParams f25201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SDKDeviceRenderOptions f25202g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25197a);
        parcel.writeString(this.b);
        parcel.writeString(this.f25198c);
        parcel.writeString(this.f25199d);
        parcel.writeString(this.f25200e);
        parcel.writeParcelable(this.f25201f, i2);
        parcel.writeParcelable(this.f25202g, i2);
    }
}
