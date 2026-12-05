package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new com.google.android.exoplayer2.offline.b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20158a;
    public final String b;

    public zzc(String str, String str2) {
        this.f20158a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 1, this.f20158a, false);
        com.facebook.internal.x.Y0(parcel, 2, this.b, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
