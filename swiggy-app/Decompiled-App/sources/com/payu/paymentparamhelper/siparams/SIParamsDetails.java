package com.payu.paymentparamhelper.siparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import com.payu.paymentparamhelper.siparams.enums.BillingCycle;
import com.payu.paymentparamhelper.siparams.enums.BillingLimit;
import com.payu.paymentparamhelper.siparams.enums.BillingRule;

/* JADX INFO: loaded from: classes4.dex */
public class SIParamsDetails implements Parcelable {
    public static final Parcelable.Creator<SIParamsDetails> CREATOR = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BillingCycle f25183a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BillingLimit f25190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BillingRule f25191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f25192k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.b);
        parcel.writeString(this.f25184c);
        parcel.writeString(this.f25185d);
        parcel.writeString(this.f25186e);
        parcel.writeString(this.f25187f);
        parcel.writeString(this.f25188g);
        parcel.writeString(this.f25183a.name());
        parcel.writeString(this.f25190i.name());
        parcel.writeString(this.f25191j.name());
        parcel.writeString(this.f25192k);
        parcel.writeInt(this.f25189h ? 1 : 0);
    }
}
