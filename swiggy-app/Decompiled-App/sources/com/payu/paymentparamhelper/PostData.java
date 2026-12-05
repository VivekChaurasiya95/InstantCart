package com.payu.paymentparamhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;

/* JADX INFO: loaded from: classes4.dex */
public class PostData implements Parcelable {
    public static final Parcelable.Creator<PostData> CREATOR = new f(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25162a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25163c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25162a);
        parcel.writeString(this.b);
        parcel.writeInt(this.f25163c);
    }
}
