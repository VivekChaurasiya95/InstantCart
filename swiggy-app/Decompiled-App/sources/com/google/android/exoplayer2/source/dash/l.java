package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f18315a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f18316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.exoplayer2.source.dash.manifest.g f18318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18320g;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j b = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18321h = -9223372036854775807L;

    public l(com.google.android.exoplayer2.source.dash.manifest.g gVar, o0 o0Var, boolean z) {
        this.f18315a = o0Var;
        this.f18318e = gVar;
        this.f18316c = gVar.b;
        b(gVar, z);
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final void a() {
    }

    public final void b(com.google.android.exoplayer2.source.dash.manifest.g gVar, boolean z) {
        int i2 = this.f18320g;
        long j2 = -9223372036854775807L;
        long j3 = i2 == 0 ? -9223372036854775807L : this.f18316c[i2 - 1];
        this.f18317d = z;
        this.f18318e = gVar;
        long[] jArr = gVar.b;
        this.f18316c = jArr;
        long j4 = this.f18321h;
        if (j4 == -9223372036854775807L) {
            if (j3 != -9223372036854775807L) {
                this.f18320g = x.b(jArr, j3, false);
            }
        } else {
            int iB = x.b(jArr, j4, true);
            this.f18320g = iB;
            if (this.f18317d && iB == this.f18316c.length) {
                j2 = j4;
            }
            this.f18321h = j2;
        }
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int l(long j2) {
        int iMax = Math.max(this.f18320g, x.b(this.f18316c, j2, true));
        int i2 = iMax - this.f18320g;
        this.f18320g = iMax;
        return i2;
    }

    @Override // com.google.android.exoplayer2.source.e1
    public final int q(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2) {
        int i3 = this.f18320g;
        boolean z = i3 == this.f18316c.length;
        if (z && !this.f18317d) {
            eVar.b = 4;
            return -4;
        }
        if ((i2 & 2) != 0 || !this.f18319f) {
            jVar.f69688c = this.f18315a;
            this.f18319f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i2 & 1) == 0) {
            this.f18320g = i3 + 1;
        }
        if ((i2 & 4) == 0) {
            byte[] bArrS = this.b.s(this.f18318e.f18356a[i3]);
            eVar.h(bArrS.length);
            eVar.f17156d.put(bArrS);
        }
        eVar.f17158f = this.f18316c[i3];
        eVar.b = 1;
        return -4;
    }
}
