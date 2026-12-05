package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new com.google.android.gms.identity.intents.model.a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21735a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzok f21736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzbh f21740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public zzbh f21742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final zzbh f21744k;

    public zzaf(zzaf zzafVar) {
        com.google.android.gms.common.internal.c0.i(zzafVar);
        this.f21735a = zzafVar.f21735a;
        this.b = zzafVar.b;
        this.f21736c = zzafVar.f21736c;
        this.f21737d = zzafVar.f21737d;
        this.f21738e = zzafVar.f21738e;
        this.f21739f = zzafVar.f21739f;
        this.f21740g = zzafVar.f21740g;
        this.f21741h = zzafVar.f21741h;
        this.f21742i = zzafVar.f21742i;
        this.f21743j = zzafVar.f21743j;
        this.f21744k = zzafVar.f21744k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 2, this.f21735a, false);
        com.facebook.internal.x.Y0(parcel, 3, this.b, false);
        com.facebook.internal.x.X0(parcel, 4, this.f21736c, i2, false);
        long j2 = this.f21737d;
        com.facebook.internal.x.d1(parcel, 5, 8);
        parcel.writeLong(j2);
        boolean z = this.f21738e;
        com.facebook.internal.x.d1(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        com.facebook.internal.x.Y0(parcel, 7, this.f21739f, false);
        com.facebook.internal.x.X0(parcel, 8, this.f21740g, i2, false);
        long j3 = this.f21741h;
        com.facebook.internal.x.d1(parcel, 9, 8);
        parcel.writeLong(j3);
        com.facebook.internal.x.X0(parcel, 10, this.f21742i, i2, false);
        com.facebook.internal.x.d1(parcel, 11, 8);
        parcel.writeLong(this.f21743j);
        com.facebook.internal.x.X0(parcel, 12, this.f21744k, i2, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzaf(String str, String str2, zzok zzokVar, long j2, boolean z, String str3, zzbh zzbhVar, long j3, zzbh zzbhVar2, long j4, zzbh zzbhVar3) {
        this.f21735a = str;
        this.b = str2;
        this.f21736c = zzokVar;
        this.f21737d = j2;
        this.f21738e = z;
        this.f21739f = str3;
        this.f21740g = zzbhVar;
        this.f21741h = j3;
        this.f21742i = zzbhVar2;
        this.f21743j = j4;
        this.f21744k = zzbhVar3;
    }
}
