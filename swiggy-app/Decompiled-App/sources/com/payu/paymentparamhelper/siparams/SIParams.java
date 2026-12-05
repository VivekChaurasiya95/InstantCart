package com.payu.paymentparamhelper.siparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;

/* JADX INFO: loaded from: classes4.dex */
public class SIParams implements Parcelable {
    public static final Parcelable.Creator<SIParams> CREATOR = new e(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25177a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SIParamsDetails f25179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BeneficiaryDetails f25182g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25177a);
        parcel.writeString(this.b);
        parcel.writeByte(this.f25178c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f25179d, i2);
        parcel.writeParcelable(this.f25182g, i2);
        parcel.writeString(this.f25180e);
        parcel.writeString(this.f25181f);
    }
}
