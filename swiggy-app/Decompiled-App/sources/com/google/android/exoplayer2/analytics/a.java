package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.source.h0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16864a;
    public final c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f16866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c2 f16868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h0 f16870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16872j;

    public a(long j2, c2 c2Var, int i2, h0 h0Var, long j3, c2 c2Var2, int i3, h0 h0Var2, long j4, long j5) {
        this.f16864a = j2;
        this.b = c2Var;
        this.f16865c = i2;
        this.f16866d = h0Var;
        this.f16867e = j3;
        this.f16868f = c2Var2;
        this.f16869g = i3;
        this.f16870h = h0Var2;
        this.f16871i = j4;
        this.f16872j = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f16864a == aVar.f16864a && this.f16865c == aVar.f16865c && this.f16867e == aVar.f16867e && this.f16869g == aVar.f16869g && this.f16871i == aVar.f16871i && this.f16872j == aVar.f16872j && com.google.common.base.n.b(this.b, aVar.b) && com.google.common.base.n.b(this.f16866d, aVar.f16866d) && com.google.common.base.n.b(this.f16868f, aVar.f16868f) && com.google.common.base.n.b(this.f16870h, aVar.f16870h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f16864a), this.b, Integer.valueOf(this.f16865c), this.f16866d, Long.valueOf(this.f16867e), this.f16868f, Integer.valueOf(this.f16869g), this.f16870h, Long.valueOf(this.f16871i), Long.valueOf(this.f16872j)});
    }
}
