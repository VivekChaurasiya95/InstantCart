package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new com.google.android.gms.identity.intents.model.b(26);
    public final int A;
    public final String B;
    public final int C;
    public final long D;
    public final String E;
    public final String F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21758a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f21765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f21767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f21768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f21769m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final Boolean r;
    public final long s;
    public final List t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final boolean y;
    public final long z;

    public zzp(String str, String str2, String str3, long j2, String str4, long j3, long j4, String str5, boolean z, boolean z2, String str6, long j5, int i2, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, boolean z5, long j7, int i3, String str11, int i4, long j8, String str12, String str13) {
        com.google.android.gms.common.internal.c0.f(str);
        this.f21758a = str;
        this.b = TextUtils.isEmpty(str2) ? null : str2;
        this.f21759c = str3;
        this.f21766j = j2;
        this.f21760d = str4;
        this.f21761e = j3;
        this.f21762f = j4;
        this.f21763g = str5;
        this.f21764h = z;
        this.f21765i = z2;
        this.f21767k = str6;
        this.f21768l = 0L;
        this.f21769m = j5;
        this.n = i2;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j6;
        this.t = list;
        this.u = null;
        this.v = str8;
        this.w = str9;
        this.x = str10;
        this.y = z5;
        this.z = j7;
        this.A = i3;
        this.B = str11;
        this.C = i4;
        this.D = j8;
        this.E = str12;
        this.F = str13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 2, this.f21758a, false);
        com.facebook.internal.x.Y0(parcel, 3, this.b, false);
        com.facebook.internal.x.Y0(parcel, 4, this.f21759c, false);
        com.facebook.internal.x.Y0(parcel, 5, this.f21760d, false);
        com.facebook.internal.x.d1(parcel, 6, 8);
        parcel.writeLong(this.f21761e);
        com.facebook.internal.x.d1(parcel, 7, 8);
        parcel.writeLong(this.f21762f);
        com.facebook.internal.x.Y0(parcel, 8, this.f21763g, false);
        com.facebook.internal.x.d1(parcel, 9, 4);
        parcel.writeInt(this.f21764h ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 10, 4);
        parcel.writeInt(this.f21765i ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 11, 8);
        parcel.writeLong(this.f21766j);
        com.facebook.internal.x.Y0(parcel, 12, this.f21767k, false);
        com.facebook.internal.x.d1(parcel, 13, 8);
        parcel.writeLong(this.f21768l);
        com.facebook.internal.x.d1(parcel, 14, 8);
        parcel.writeLong(this.f21769m);
        com.facebook.internal.x.d1(parcel, 15, 4);
        parcel.writeInt(this.n);
        com.facebook.internal.x.d1(parcel, 16, 4);
        parcel.writeInt(this.o ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 18, 4);
        parcel.writeInt(this.p ? 1 : 0);
        com.facebook.internal.x.Y0(parcel, 19, this.q, false);
        Boolean bool = this.r;
        if (bool != null) {
            com.facebook.internal.x.d1(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        com.facebook.internal.x.d1(parcel, 22, 8);
        parcel.writeLong(this.s);
        com.facebook.internal.x.a1(parcel, 23, this.t);
        com.facebook.internal.x.Y0(parcel, 24, this.u, false);
        com.facebook.internal.x.Y0(parcel, 25, this.v, false);
        com.facebook.internal.x.Y0(parcel, 26, this.w, false);
        com.facebook.internal.x.Y0(parcel, 27, this.x, false);
        com.facebook.internal.x.d1(parcel, 28, 4);
        parcel.writeInt(this.y ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 29, 8);
        parcel.writeLong(this.z);
        com.facebook.internal.x.d1(parcel, 30, 4);
        parcel.writeInt(this.A);
        com.facebook.internal.x.Y0(parcel, 31, this.B, false);
        com.facebook.internal.x.d1(parcel, 32, 4);
        parcel.writeInt(this.C);
        com.facebook.internal.x.d1(parcel, 34, 8);
        parcel.writeLong(this.D);
        com.facebook.internal.x.Y0(parcel, 35, this.E, false);
        com.facebook.internal.x.Y0(parcel, 36, this.F, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzp(String str, String str2, String str3, String str4, long j2, long j3, String str5, boolean z, boolean z2, long j4, String str6, long j5, long j6, int i2, boolean z3, boolean z4, String str7, Boolean bool, long j7, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z5, long j8, int i3, String str12, int i4, long j9, String str13, String str14) {
        this.f21758a = str;
        this.b = str2;
        this.f21759c = str3;
        this.f21766j = j4;
        this.f21760d = str4;
        this.f21761e = j2;
        this.f21762f = j3;
        this.f21763g = str5;
        this.f21764h = z;
        this.f21765i = z2;
        this.f21767k = str6;
        this.f21768l = j5;
        this.f21769m = j6;
        this.n = i2;
        this.o = z3;
        this.p = z4;
        this.q = str7;
        this.r = bool;
        this.s = j7;
        this.t = arrayList;
        this.u = str8;
        this.v = str9;
        this.w = str10;
        this.x = str11;
        this.y = z5;
        this.z = j8;
        this.A = i3;
        this.B = str12;
        this.C = i4;
        this.D = j9;
        this.E = str13;
        this.F = str14;
    }
}
