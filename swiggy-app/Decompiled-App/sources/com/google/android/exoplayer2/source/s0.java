package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.c2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends h {
    public static final com.google.android.exoplayer2.x0 r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0[] f18834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c2[] f18835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f18836m;
    public final com.moengage.core.internal.utils.a n;
    public int o;
    public long[][] p;
    public MergingMediaSource$IllegalMergeException q;

    static {
        com.google.android.exoplayer2.q0 q0Var = new com.google.android.exoplayer2.q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList.m();
        r = new com.google.android.exoplayer2.x0("MergingMediaSource", new com.google.android.exoplayer2.s0(q0Var), null, new com.google.android.exoplayer2.u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), com.google.android.exoplayer2.z0.H);
    }

    public s0(j0... j0VarArr) {
        com.moengage.core.internal.utils.a aVar = new com.moengage.core.internal.utils.a(26);
        this.f18834k = j0VarArr;
        this.n = aVar;
        this.f18836m = new ArrayList(Arrays.asList(j0VarArr));
        this.o = -1;
        this.f18835l = new c2[j0VarArr.length];
        this.p = new long[0][];
        new HashMap();
        com.google.android.play.core.appupdate.b.M(8, "expectedKeys");
        com.google.common.collect.f1 f1Var = new com.google.common.collect.f1();
        com.google.android.play.core.appupdate.b.M(2, "expectedValuesPerKey");
        new com.google.common.collect.h1(f1Var).a();
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final com.google.android.exoplayer2.x0 a() {
        j0[] j0VarArr = this.f18834k;
        return j0VarArr.length > 0 ? j0VarArr[0].a() : r;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        r0 r0Var = (r0) e0Var;
        int i2 = 0;
        while (true) {
            j0[] j0VarArr = this.f18834k;
            if (i2 >= j0VarArr.length) {
                return;
            }
            j0 j0Var = j0VarArr[i2];
            e0 e0Var2 = r0Var.f18657a[i2];
            if (e0Var2 instanceof p0) {
                e0Var2 = ((p0) e0Var2).f18648a;
            }
            j0Var.b(e0Var2);
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        j0[] j0VarArr = this.f18834k;
        int length = j0VarArr.length;
        e0[] e0VarArr = new e0[length];
        c2[] c2VarArr = this.f18835l;
        int iB = c2VarArr[0].b(h0Var.f18409a);
        for (int i2 = 0; i2 < length; i2++) {
            e0VarArr[i2] = j0VarArr[i2].c(h0Var.b(c2VarArr[i2].l(iB)), nVar, j2 - this.p[iB][i2]);
        }
        return new r0(this.n, this.p[iB], e0VarArr);
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.j0
    public final void d() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.q;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.d();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(com.google.android.exoplayer2.upstream.q qVar) {
        this.f18417j = qVar;
        this.f18416i = com.google.android.exoplayer2.util.x.l(null);
        int i2 = 0;
        while (true) {
            j0[] j0VarArr = this.f18834k;
            if (i2 >= j0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i2), j0VarArr[i2]);
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.h, com.google.android.exoplayer2.source.a
    public final void r() {
        super.r();
        Arrays.fill(this.f18835l, (Object) null);
        this.o = -1;
        this.q = null;
        ArrayList arrayList = this.f18836m;
        arrayList.clear();
        Collections.addAll(arrayList, this.f18834k);
    }

    @Override // com.google.android.exoplayer2.source.h
    public final h0 v(Object obj, h0 h0Var) {
        if (((Integer) obj).intValue() == 0) {
            return h0Var;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.h
    public final void x(Object obj, a aVar, c2 c2Var) {
        Integer num = (Integer) obj;
        if (this.q != null) {
            return;
        }
        if (this.o == -1) {
            this.o = c2Var.h();
        } else if (c2Var.h() != this.o) {
            this.q = new MergingMediaSource$IllegalMergeException();
            return;
        }
        int length = this.p.length;
        c2[] c2VarArr = this.f18835l;
        if (length == 0) {
            this.p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.o, c2VarArr.length);
        }
        ArrayList arrayList = this.f18836m;
        arrayList.remove(aVar);
        c2VarArr[num.intValue()] = c2Var;
        if (arrayList.isEmpty()) {
            p(c2VarArr[0]);
        }
    }
}
