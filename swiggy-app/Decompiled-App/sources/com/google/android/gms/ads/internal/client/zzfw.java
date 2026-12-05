package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfw> CREATOR = new com.google.android.exoplayer2.scheduler.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20171a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20172c;

    public zzfw(com.google.android.gms.ads.x xVar) {
        this(xVar.f20270a, xVar.b, xVar.f20271c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.f20171a ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20172c ? 1 : 0);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzfw(boolean z, boolean z2, boolean z3) {
        this.f20171a = z;
        this.b = z2;
        this.f20172c = z3;
    }
}
