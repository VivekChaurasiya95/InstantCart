package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.o0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18869a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0[] f18877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f18880m;
    public final List n;
    public final long[] o;
    public final long p;

    public b(String str, String str2, int i2, String str3, long j2, String str4, int i3, int i4, int i5, int i6, String str5, o0[] o0VarArr, List list, long[] jArr, long j3) {
        this.f18879l = str;
        this.f18880m = str2;
        this.f18869a = i2;
        this.b = str3;
        this.f18870c = j2;
        this.f18871d = str4;
        this.f18872e = i3;
        this.f18873f = i4;
        this.f18874g = i5;
        this.f18875h = i6;
        this.f18876i = str5;
        this.f18877j = o0VarArr;
        this.n = list;
        this.o = jArr;
        this.p = j3;
        this.f18878k = list.size();
    }

    public final b a(o0[] o0VarArr) {
        return new b(this.f18879l, this.f18880m, this.f18869a, this.b, this.f18870c, this.f18871d, this.f18872e, this.f18873f, this.f18874g, this.f18875h, this.f18876i, o0VarArr, this.n, this.o, this.p);
    }

    public final long b(int i2) {
        if (i2 == this.f18878k - 1) {
            return this.p;
        }
        long[] jArr = this.o;
        return jArr[i2 + 1] - jArr[i2];
    }
}
