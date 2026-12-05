package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = new com.google.android.gms.identity.intents.model.b(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21747a;
    public final zzbc b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21749d;

    public zzbh(zzbh zzbhVar, long j2) {
        com.google.android.gms.common.internal.c0.i(zzbhVar);
        this.f21747a = zzbhVar.f21747a;
        this.b = zzbhVar.b;
        this.f21748c = zzbhVar.f21748c;
        this.f21749d = j2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        StringBuilder sbW = defpackage.w.w("origin=", this.f21748c, ",name=", this.f21747a, ",params=");
        sbW.append(strValueOf);
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 2, this.f21747a, false);
        com.facebook.internal.x.X0(parcel, 3, this.b, i2, false);
        com.facebook.internal.x.Y0(parcel, 4, this.f21748c, false);
        com.facebook.internal.x.d1(parcel, 5, 8);
        parcel.writeLong(this.f21749d);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzbh(String str, zzbc zzbcVar, String str2, long j2) {
        this.f21747a = str;
        this.b = zzbcVar;
        this.f21748c = str2;
        this.f21749d = j2;
    }
}
