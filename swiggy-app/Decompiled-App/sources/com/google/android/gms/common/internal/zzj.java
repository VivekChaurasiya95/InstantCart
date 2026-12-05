package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new androidx.databinding.o(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f20816a;
    public Feature[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConnectionTelemetryConfiguration f20818d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.O0(parcel, 1, this.f20816a, false);
        com.facebook.internal.x.b1(parcel, 2, this.b, i2);
        int i3 = this.f20817c;
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(i3);
        com.facebook.internal.x.X0(parcel, 4, this.f20818d, i2, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
