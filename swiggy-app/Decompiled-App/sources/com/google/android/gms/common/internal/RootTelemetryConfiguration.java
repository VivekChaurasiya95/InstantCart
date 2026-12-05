package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new androidx.databinding.o(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20745a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20748e;

    public RootTelemetryConfiguration(int i2, boolean z, boolean z2, int i3, int i4) {
        this.f20745a = i2;
        this.b = z;
        this.f20746c = z2;
        this.f20747d = i3;
        this.f20748e = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20745a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20746c ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20747d);
        com.facebook.internal.x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20748e);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
