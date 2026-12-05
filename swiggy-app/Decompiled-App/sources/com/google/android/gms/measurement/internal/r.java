package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21588a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f21593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f21594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f21595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f21596j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f21597k;

    public r(String str, String str2, long j2, long j3, long j4, long j5, long j6, Long l2, Long l3, Long l4, Boolean bool) {
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        com.google.android.gms.common.internal.c0.a(j2 >= 0);
        com.google.android.gms.common.internal.c0.a(j3 >= 0);
        com.google.android.gms.common.internal.c0.a(j4 >= 0);
        com.google.android.gms.common.internal.c0.a(j6 >= 0);
        this.f21588a = str;
        this.b = str2;
        this.f21589c = j2;
        this.f21590d = j3;
        this.f21591e = j4;
        this.f21592f = j5;
        this.f21593g = j6;
        this.f21594h = l2;
        this.f21595i = l3;
        this.f21596j = l4;
        this.f21597k = bool;
    }

    public final r a(long j2) {
        return new r(this.f21588a, this.b, this.f21589c, this.f21590d, this.f21591e, j2, this.f21593g, this.f21594h, this.f21595i, this.f21596j, this.f21597k);
    }

    public final r b(Long l2, Long l3, Boolean bool) {
        return new r(this.f21588a, this.b, this.f21589c, this.f21590d, this.f21591e, this.f21592f, this.f21593g, this.f21594h, l2, l3, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public r(String str, String str2, long j2) {
        this(str, str2, 0L, 0L, 0L, j2, 0L, null, null, null, null);
    }
}
