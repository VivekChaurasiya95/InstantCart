package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new com.google.android.exoplayer2.offline.b(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20807a;
    public final IBinder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConnectionResult f20808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20810e;

    public zav(int i2, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.f20807a = i2;
        this.b = iBinder;
        this.f20808c = connectionResult;
        this.f20809d = z;
        this.f20810e = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        if (!this.f20808c.equals(zavVar.f20808c)) {
            return false;
        }
        IBinder iBinder = this.b;
        l lVarD = iBinder == null ? null : a.d(iBinder);
        IBinder iBinder2 = zavVar.b;
        return com.facebook.appevents.j.t(lVarD, iBinder2 != null ? a.d(iBinder2) : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20807a);
        com.facebook.internal.x.T0(parcel, 2, this.b);
        com.facebook.internal.x.X0(parcel, 3, this.f20808c, i2, false);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20809d ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20810e ? 1 : 0);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
