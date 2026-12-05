package com.google.android.gms.ads.internal.client;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new com.google.android.exoplayer2.offline.b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20173a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f20174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f20176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f20180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final zzft f20181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Location f20182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f20183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bundle f20184m;
    public final Bundle n;
    public final List o;
    public final String p;
    public final String q;
    public final boolean r;
    public final zzc s;
    public final int t;
    public final String u;
    public final List v;
    public final int w;
    public final String x;
    public final int y;
    public final long z;

    public zzm(int i2, long j2, Bundle bundle, int i3, List list, boolean z, int i4, boolean z2, String str, zzft zzftVar, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z3, zzc zzcVar, int i5, String str5, ArrayList arrayList, int i6, String str6, int i7, long j3) {
        this.f20173a = i2;
        this.b = j2;
        this.f20174c = bundle == null ? new Bundle() : bundle;
        this.f20175d = i3;
        this.f20176e = list;
        this.f20177f = z;
        this.f20178g = i4;
        this.f20179h = z2;
        this.f20180i = str;
        this.f20181j = zzftVar;
        this.f20182k = location;
        this.f20183l = str2;
        this.f20184m = bundle2 == null ? new Bundle() : bundle2;
        this.n = bundle3;
        this.o = list2;
        this.p = str3;
        this.q = str4;
        this.r = z3;
        this.s = zzcVar;
        this.t = i5;
        this.u = str5;
        this.v = arrayList == null ? new ArrayList() : arrayList;
        this.w = i6;
        this.x = str6;
        this.y = i7;
        this.z = j3;
    }

    public final boolean a(zzm zzmVar) {
        return zzmVar != null && this.f20173a == zzmVar.f20173a && this.b == zzmVar.b && in.swiggy.android.swiggylynx.utils.f.W(this.f20174c, zzmVar.f20174c) && this.f20175d == zzmVar.f20175d && com.facebook.appevents.j.t(this.f20176e, zzmVar.f20176e) && this.f20177f == zzmVar.f20177f && this.f20178g == zzmVar.f20178g && this.f20179h == zzmVar.f20179h && com.facebook.appevents.j.t(this.f20180i, zzmVar.f20180i) && com.facebook.appevents.j.t(this.f20181j, zzmVar.f20181j) && com.facebook.appevents.j.t(this.f20182k, zzmVar.f20182k) && com.facebook.appevents.j.t(this.f20183l, zzmVar.f20183l) && in.swiggy.android.swiggylynx.utils.f.W(this.f20184m, zzmVar.f20184m) && in.swiggy.android.swiggylynx.utils.f.W(this.n, zzmVar.n) && com.facebook.appevents.j.t(this.o, zzmVar.o) && com.facebook.appevents.j.t(this.p, zzmVar.p) && com.facebook.appevents.j.t(this.q, zzmVar.q) && this.r == zzmVar.r && this.t == zzmVar.t && com.facebook.appevents.j.t(this.u, zzmVar.u) && com.facebook.appevents.j.t(this.v, zzmVar.v) && this.w == zzmVar.w && com.facebook.appevents.j.t(this.x, zzmVar.x) && this.y == zzmVar.y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        return a(zzmVar) && this.z == zzmVar.z;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20173a), Long.valueOf(this.b), this.f20174c, Integer.valueOf(this.f20175d), this.f20176e, Boolean.valueOf(this.f20177f), Integer.valueOf(this.f20178g), Boolean.valueOf(this.f20179h), this.f20180i, this.f20181j, this.f20182k, this.f20183l, this.f20184m, this.n, this.o, this.p, this.q, Boolean.valueOf(this.r), Integer.valueOf(this.t), this.u, this.v, Integer.valueOf(this.w), this.x, Integer.valueOf(this.y), Long.valueOf(this.z)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20173a);
        com.facebook.internal.x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        com.facebook.internal.x.O0(parcel, 3, this.f20174c, false);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20175d);
        com.facebook.internal.x.a1(parcel, 5, this.f20176e);
        com.facebook.internal.x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20177f ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 7, 4);
        parcel.writeInt(this.f20178g);
        com.facebook.internal.x.d1(parcel, 8, 4);
        parcel.writeInt(this.f20179h ? 1 : 0);
        com.facebook.internal.x.Y0(parcel, 9, this.f20180i, false);
        com.facebook.internal.x.X0(parcel, 10, this.f20181j, i2, false);
        com.facebook.internal.x.X0(parcel, 11, this.f20182k, i2, false);
        com.facebook.internal.x.Y0(parcel, 12, this.f20183l, false);
        com.facebook.internal.x.O0(parcel, 13, this.f20184m, false);
        com.facebook.internal.x.O0(parcel, 14, this.n, false);
        com.facebook.internal.x.a1(parcel, 15, this.o);
        com.facebook.internal.x.Y0(parcel, 16, this.p, false);
        com.facebook.internal.x.Y0(parcel, 17, this.q, false);
        com.facebook.internal.x.d1(parcel, 18, 4);
        parcel.writeInt(this.r ? 1 : 0);
        com.facebook.internal.x.X0(parcel, 19, this.s, i2, false);
        com.facebook.internal.x.d1(parcel, 20, 4);
        parcel.writeInt(this.t);
        com.facebook.internal.x.Y0(parcel, 21, this.u, false);
        com.facebook.internal.x.a1(parcel, 22, this.v);
        com.facebook.internal.x.d1(parcel, 23, 4);
        parcel.writeInt(this.w);
        com.facebook.internal.x.Y0(parcel, 24, this.x, false);
        com.facebook.internal.x.d1(parcel, 25, 4);
        parcel.writeInt(this.y);
        com.facebook.internal.x.d1(parcel, 26, 8);
        parcel.writeLong(this.z);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
