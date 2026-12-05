package com.google.android.exoplayer2;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 implements g {
    public static final Object r = new Object();
    public static final Object s = new Object();
    public static final x0 t;
    public Object b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u0 f17102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17104m;
    public long n;
    public int o;
    public int p;
    public long q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f17093a = r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f17094c = t;

    static {
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        Uri uri = Uri.EMPTY;
        t = new x0("com.google.android.exoplayer2.Timeline", new s0(q0Var), uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
    }

    public final boolean a() {
        com.google.android.exoplayer2.util.c.i(this.f17101j == (this.f17102k != null));
        return this.f17102k != null;
    }

    public final void b(Object obj, x0 x0Var, Object obj2, long j2, long j3, long j4, boolean z, boolean z2, u0 u0Var, long j5, long j6, int i2, int i3, long j7) {
        v0 v0Var;
        this.f17093a = obj;
        this.f17094c = x0Var != null ? x0Var : t;
        this.b = (x0Var == null || (v0Var = x0Var.b) == null) ? null : v0Var.f19776f;
        this.f17095d = obj2;
        this.f17096e = j2;
        this.f17097f = j3;
        this.f17098g = j4;
        this.f17099h = z;
        this.f17100i = z2;
        this.f17101j = u0Var != null;
        this.f17102k = u0Var;
        this.f17104m = j5;
        this.n = j6;
        this.o = i2;
        this.p = i3;
        this.q = j7;
        this.f17103l = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b2.class.equals(obj.getClass())) {
            b2 b2Var = (b2) obj;
            if (com.google.android.exoplayer2.util.x.a(this.f17093a, b2Var.f17093a) && com.google.android.exoplayer2.util.x.a(this.f17094c, b2Var.f17094c) && com.google.android.exoplayer2.util.x.a(this.f17095d, b2Var.f17095d) && com.google.android.exoplayer2.util.x.a(this.f17102k, b2Var.f17102k) && this.f17096e == b2Var.f17096e && this.f17097f == b2Var.f17097f && this.f17098g == b2Var.f17098g && this.f17099h == b2Var.f17099h && this.f17100i == b2Var.f17100i && this.f17103l == b2Var.f17103l && this.f17104m == b2Var.f17104m && this.n == b2Var.n && this.o == b2Var.o && this.p == b2Var.p && this.q == b2Var.q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f17094c.hashCode() + ((this.f17093a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f17095d;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        u0 u0Var = this.f17102k;
        int iHashCode3 = (iHashCode2 + (u0Var != null ? u0Var.hashCode() : 0)) * 31;
        long j2 = this.f17096e;
        int i2 = (iHashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f17097f;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f17098g;
        int i4 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f17099h ? 1 : 0)) * 31) + (this.f17100i ? 1 : 0)) * 31) + (this.f17103l ? 1 : 0)) * 31;
        long j5 = this.f17104m;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.n;
        int i6 = (((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.o) * 31) + this.p) * 31;
        long j7 = this.q;
        return i6 + ((int) (j7 ^ (j7 >>> 32)));
    }
}
