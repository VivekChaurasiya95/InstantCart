package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new com.google.android.gms.common.moduleinstall.b(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20907a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f20909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20912g;

    public zzp(String str, boolean z, boolean z2, IBinder iBinder, boolean z3, boolean z4, boolean z5) {
        this.f20907a = str;
        this.b = z;
        this.f20908c = z2;
        this.f20909d = (Context) com.google.android.gms.dynamic.b.k(com.google.android.gms.dynamic.b.d(iBinder));
        this.f20910e = z3;
        this.f20911f = z4;
        this.f20912g = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20907a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20908c ? 1 : 0);
        x.T0(parcel, 4, new com.google.android.gms.dynamic.b(this.f20909d));
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20910e ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20911f ? 1 : 0);
        x.d1(parcel, 8, 4);
        parcel.writeInt(this.f20912g ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
