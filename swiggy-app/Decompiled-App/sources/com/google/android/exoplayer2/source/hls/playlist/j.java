package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.s1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f18544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f18545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f18547m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final DrmInitData q;
    public final ImmutableList r;
    public final ImmutableList s;
    public final ImmutableMap t;
    public final long u;
    public final i v;

    public j(int i2, String str, List list, long j2, boolean z, long j3, boolean z2, int i3, long j4, int i4, long j5, long j6, boolean z3, boolean z4, boolean z5, DrmInitData drmInitData, List list2, List list3, i iVar, Map map) {
        super(str, list, z3);
        this.f18538d = i2;
        this.f18542h = j3;
        this.f18541g = z;
        this.f18543i = z2;
        this.f18544j = i3;
        this.f18545k = j4;
        this.f18546l = i4;
        this.f18547m = j5;
        this.n = j6;
        this.o = z4;
        this.p = z5;
        this.q = drmInitData;
        this.r = ImmutableList.j(list2);
        this.s = ImmutableList.j(list3);
        this.t = ImmutableMap.c(map);
        if (!list3.isEmpty()) {
            e eVar = (e) s1.d(list3);
            this.u = eVar.f18527e + eVar.f18525c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            g gVar = (g) s1.d(list2);
            this.u = gVar.f18527e + gVar.f18525c;
        }
        long jMin = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            long j7 = this.u;
            jMin = j2 >= 0 ? Math.min(j7, j2) : Math.max(0L, j7 + j2);
        }
        this.f18539e = jMin;
        this.f18540f = j2 >= 0;
        this.v = iVar;
    }

    @Override // com.google.android.exoplayer2.offline.a
    public final Object a(List list) {
        return this;
    }
}
