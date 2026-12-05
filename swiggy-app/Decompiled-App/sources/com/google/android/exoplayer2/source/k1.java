package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends c2 {
    public static final Object n = new Object();
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f18618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f18619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.x0 f18620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.u0 f18621m;

    static {
        com.google.android.exoplayer2.q0 q0Var = new com.google.android.exoplayer2.q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new com.google.android.exoplayer2.v0(uri, null, null, list, null, immutableListM, null);
        }
        q0Var.a();
        com.google.android.exoplayer2.z0 z0Var = com.google.android.exoplayer2.z0.H;
    }

    public k1(long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, Object obj, com.google.android.exoplayer2.x0 x0Var) {
        this(-9223372036854775807L, -9223372036854775807L, j2, j3, j4, j5, z, z2, false, obj, x0Var, z3 ? x0Var.f19914c : null);
    }

    @Override // com.google.android.exoplayer2.c2
    public final int b(Object obj) {
        return n != obj ? -1 : 0;
    }

    @Override // com.google.android.exoplayer2.c2
    public final a2 f(int i2, a2 a2Var, boolean z) {
        com.google.android.exoplayer2.util.c.h(i2, 1);
        Object obj = z ? n : null;
        long j2 = -this.f18614f;
        a2Var.getClass();
        a2Var.h(null, obj, 0, this.f18612d, j2, com.google.android.exoplayer2.source.ads.b.f18165f, false);
        return a2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.c2
    public final Object l(int i2) {
        com.google.android.exoplayer2.util.c.h(i2, 1);
        return n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
  0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.c2
    public final b2 m(int i2, b2 b2Var, long j2) {
        long j3;
        com.google.android.exoplayer2.util.c.h(i2, 1);
        long j4 = this.f18615g;
        boolean z = this.f18617i;
        if (!z || this.f18618j || j2 == 0) {
            j3 = j4;
        } else {
            long j5 = this.f18613e;
            if (j5 != -9223372036854775807L) {
                j4 += j2;
                if (j4 <= j5) {
                    j3 = j4;
                }
            }
            j3 = -9223372036854775807L;
        }
        b2Var.b(b2.r, this.f18620l, this.f18619k, this.b, this.f18611c, -9223372036854775807L, this.f18616h, z, this.f18621m, j3, this.f18613e, 0, 0, this.f18614f);
        return b2Var;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return 1;
    }

    public k1(long j2, boolean z, boolean z2, com.google.android.exoplayer2.x0 x0Var) {
        this(j2, j2, 0L, 0L, z, false, z2, null, x0Var);
    }

    public k1(long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, Object obj, com.google.android.exoplayer2.x0 x0Var, com.google.android.exoplayer2.u0 u0Var) {
        this.b = j2;
        this.f18611c = j3;
        this.f18612d = j4;
        this.f18613e = j5;
        this.f18614f = j6;
        this.f18615g = j7;
        this.f18616h = z;
        this.f18617i = z2;
        this.f18618j = z3;
        this.f18619k = obj;
        x0Var.getClass();
        this.f18620l = x0Var;
        this.f18621m = u0Var;
    }
}
