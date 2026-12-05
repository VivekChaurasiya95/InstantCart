package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzex extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzex> CREATOR = new com.google.android.exoplayer2.offline.b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20164a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20165c;

    public zzex(int i2, int i3, String str) {
        this.f20164a = i2;
        this.b = i3;
        this.f20165c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20164a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.Y0(parcel, 3, this.f20165c, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
