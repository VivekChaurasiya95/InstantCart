package com.payu.paymentparamhelper.siparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import com.payu.paymentparamhelper.siparams.enums.BeneficiaryAccountType;

/* JADX INFO: loaded from: classes4.dex */
public class BeneficiaryDetails implements Parcelable {
    public static final Parcelable.Creator<BeneficiaryDetails> CREATOR = new f(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25173a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BeneficiaryAccountType f25176e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25173a);
        parcel.writeString(this.b);
        parcel.writeString(this.f25174c);
        parcel.writeString(this.f25176e.name());
        parcel.writeString(this.f25175d);
    }
}
