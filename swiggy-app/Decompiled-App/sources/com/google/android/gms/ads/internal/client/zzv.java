package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new com.google.android.exoplayer2.scheduler.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20200a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zze f20201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f20202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20206h;

    public zzv(String str, long j2, zze zzeVar, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.f20200a = str;
        this.b = j2;
        this.f20201c = zzeVar;
        this.f20202d = bundle;
        this.f20203e = str2;
        this.f20204f = str3;
        this.f20205g = str4;
        this.f20206h = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 1, this.f20200a, false);
        com.facebook.internal.x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        com.facebook.internal.x.X0(parcel, 3, this.f20201c, i2, false);
        com.facebook.internal.x.O0(parcel, 4, this.f20202d, false);
        com.facebook.internal.x.Y0(parcel, 5, this.f20203e, false);
        com.facebook.internal.x.Y0(parcel, 6, this.f20204f, false);
        com.facebook.internal.x.Y0(parcel, 7, this.f20205g, false);
        com.facebook.internal.x.Y0(parcel, 8, this.f20206h, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
