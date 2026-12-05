package com.amazon.android.apay.commonlibrary.browsinglib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class BrowsingRequest implements Parcelable {
    public static final Parcelable.Creator<BrowsingRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14620a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f14623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f14624f;

    public static class a implements Parcelable.Creator<BrowsingRequest> {
        @Override // android.os.Parcelable.Creator
        public final BrowsingRequest createFromParcel(Parcel parcel) {
            return new BrowsingRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BrowsingRequest[] newArray(int i2) {
            return new BrowsingRequest[i2];
        }
    }

    public BrowsingRequest(Parcel parcel) {
        Boolean bool = Boolean.FALSE;
        this.f14623e = bool;
        this.f14624f = bool;
        this.f14620a = parcel.readString();
        this.b = parcel.readString();
        this.f14621c = parcel.readString();
        this.f14622d = parcel.readString();
        this.f14623e = Boolean.valueOf(parcel.readByte() != 0);
        this.f14624f = Boolean.valueOf(parcel.readByte() != 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCustomTabToolbarColor() {
        return this.f14622d;
    }

    public String getMerchantId() {
        return this.f14621c;
    }

    public String getPayUrl() {
        return this.f14620a;
    }

    public String getStitchingId() {
        return this.b;
    }

    public Boolean isBrowserLaunched() {
        return this.f14623e;
    }

    public Boolean isNewIntentCalled() {
        return this.f14624f;
    }

    public void setIsBrowserLaunched(Boolean bool) {
        this.f14623e = bool;
    }

    public void setIsNewIntentCalled(Boolean bool) {
        this.f14624f = bool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f14620a);
        parcel.writeString(this.b);
        parcel.writeString(this.f14621c);
        parcel.writeString(this.f14622d);
        parcel.writeByte(this.f14623e.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f14624f.booleanValue() ? (byte) 1 : (byte) 0);
    }

    public BrowsingRequest(String str, String str2, String str3, String str4) {
        Boolean bool = Boolean.FALSE;
        this.f14623e = bool;
        this.f14624f = bool;
        this.f14620a = str;
        this.b = str2;
        this.f14621c = str3;
        this.f14622d = str4;
    }
}
