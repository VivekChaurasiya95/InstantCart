package com.payu.paymentparamhelper.threeDS2Params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class SDKDeviceRenderOptions implements Parcelable {
    public static final Parcelable.Creator<SDKDeviceRenderOptions> CREATOR = new e(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25193a;
    public ArrayList b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25193a);
        parcel.writeStringList(this.b);
    }
}
