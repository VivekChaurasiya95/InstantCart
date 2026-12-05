package com.payu.paymentparamhelper.threeDS2Params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;

/* JADX INFO: loaded from: classes4.dex */
public class SDKEphemParams implements Parcelable {
    public static final Parcelable.Creator<SDKEphemParams> CREATOR = new f(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25194a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25196d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25194a);
        parcel.writeString(this.b);
        parcel.writeString(this.f25195c);
        parcel.writeString(this.f25196d);
    }
}
