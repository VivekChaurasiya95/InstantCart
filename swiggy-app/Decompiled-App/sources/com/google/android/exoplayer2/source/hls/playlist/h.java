package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.drm.DrmInitData;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18524a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DrmInitData f18528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f18531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f18533k;

    public h(String str, g gVar, long j2, int i2, long j3, DrmInitData drmInitData, String str2, String str3, long j4, long j5, boolean z) {
        this.f18524a = str;
        this.b = gVar;
        this.f18525c = j2;
        this.f18526d = i2;
        this.f18527e = j3;
        this.f18528f = drmInitData;
        this.f18529g = str2;
        this.f18530h = str3;
        this.f18531i = j4;
        this.f18532j = j5;
        this.f18533k = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l2 = (Long) obj;
        long jLongValue = l2.longValue();
        long j2 = this.f18527e;
        if (j2 > jLongValue) {
            return 1;
        }
        return j2 < l2.longValue() ? -1 : 0;
    }
}
