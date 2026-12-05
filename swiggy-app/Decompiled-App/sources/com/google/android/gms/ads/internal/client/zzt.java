package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new com.google.android.exoplayer2.offline.b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20197a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20199d;

    public zzt(long j2, String str, int i2, int i3) {
        this.f20197a = i2;
        this.b = i3;
        this.f20198c = str;
        this.f20199d = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20197a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.Y0(parcel, 3, this.f20198c, false);
        com.facebook.internal.x.d1(parcel, 4, 8);
        parcel.writeLong(this.f20199d);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
