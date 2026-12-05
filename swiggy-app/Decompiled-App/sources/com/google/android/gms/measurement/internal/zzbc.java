package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbc extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbc> CREATOR = new com.google.android.gms.identity.intents.model.a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f21746a;

    public zzbc(Bundle bundle) {
        this.f21746a = bundle;
    }

    public final Double a() {
        return Double.valueOf(this.f21746a.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        s sVar = new s();
        sVar.f21609a = this.f21746a.keySet().iterator();
        return sVar;
    }

    public final String toString() {
        return this.f21746a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.O0(parcel, 2, x1(), false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public final Bundle x1() {
        return new Bundle(this.f21746a);
    }

    public final String y1() {
        return this.f21746a.getString(FirebaseAnalytics.Param.CURRENCY);
    }
}
