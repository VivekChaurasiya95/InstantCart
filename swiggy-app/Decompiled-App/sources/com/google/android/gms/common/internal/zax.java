package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new com.google.android.exoplayer2.scheduler.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20811a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Scope[] f20813d;

    public zax(int i2, int i3, int i4, Scope[] scopeArr) {
        this.f20811a = i2;
        this.b = i3;
        this.f20812c = i4;
        this.f20813d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20811a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20812c);
        com.facebook.internal.x.b1(parcel, 4, this.f20813d, i2);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
