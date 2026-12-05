package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18690a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImmutableMap f18697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f18698j;

    public c(a aVar, ImmutableMap immutableMap, b bVar) {
        this.f18690a = aVar.f18666a;
        this.b = aVar.b;
        this.f18691c = aVar.f18667c;
        this.f18692d = aVar.f18668d;
        this.f18694f = aVar.f18671g;
        this.f18695g = aVar.f18672h;
        this.f18693e = aVar.f18670f;
        this.f18696h = aVar.f18673i;
        this.f18697i = immutableMap;
        this.f18698j = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f18690a.equals(cVar.f18690a) && this.b == cVar.b && this.f18691c.equals(cVar.f18691c) && this.f18692d == cVar.f18692d && this.f18693e == cVar.f18693e && this.f18697i.equals(cVar.f18697i) && this.f18698j.equals(cVar.f18698j) && com.google.android.exoplayer2.util.x.a(this.f18694f, cVar.f18694f) && com.google.android.exoplayer2.util.x.a(this.f18695g, cVar.f18695g) && com.google.android.exoplayer2.util.x.a(this.f18696h, cVar.f18696h);
    }

    public final int hashCode() {
        int iHashCode = (this.f18698j.hashCode() + ((this.f18697i.hashCode() + ((((defpackage.w.b((defpackage.w.b(217, 31, this.f18690a) + this.b) * 31, 31, this.f18691c) + this.f18692d) * 31) + this.f18693e) * 31)) * 31)) * 31;
        String str = this.f18694f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18695g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18696h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
