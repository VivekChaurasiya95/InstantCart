package com.moengage.pushbase.model.action;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationAction implements Parcelable {
    public static final Parcelable.Creator<NavigationAction> CREATOR = new com.google.android.material.internal.e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24735a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f24737d;

    public NavigationAction(Parcel parcel) {
        this.f24735a = parcel.readString();
        this.b = parcel.readString();
        this.f24736c = parcel.readString();
        this.f24737d = parcel.readBundle(getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "NavigationAction{actionType='" + this.f24735a + "', navigationType='" + this.b + "', navigationUrl='" + this.f24736c + "', keyValuePair=" + this.f24737d + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        try {
            parcel.writeString(this.f24735a);
            parcel.writeString(this.b);
            parcel.writeString(this.f24736c);
            parcel.writeBundle(this.f24737d);
        } catch (Exception e2) {
            com.moengage.pushbase.internal.repository.local.a aVar = new com.moengage.pushbase.internal.repository.local.a(19);
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, aVar, 4);
        }
    }

    public NavigationAction(Bundle bundle, String str, String str2, String str3) {
        this.f24735a = str;
        this.b = str2;
        this.f24736c = str3;
        this.f24737d = bundle;
    }
}
