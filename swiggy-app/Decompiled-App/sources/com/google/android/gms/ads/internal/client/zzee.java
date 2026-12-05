package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzee> CREATOR = new com.google.android.exoplayer2.scheduler.a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20163a;

    public zzee(int i2) {
        this.f20163a = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.f20163a);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
