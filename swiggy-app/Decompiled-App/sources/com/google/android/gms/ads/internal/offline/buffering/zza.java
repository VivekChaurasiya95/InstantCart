package com.google.android.gms.ads.internal.offline.buffering;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.exoplayer2.scheduler.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20210a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20211c;

    public zza(String str, String str2, String str3) {
        this.f20210a = str;
        this.b = str2;
        this.f20211c = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20210a, false);
        x.Y0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f20211c, false);
        x.f1(iE1, parcel);
    }
}
