package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.ui.graphics.g0;
import java.util.List;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f4180a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f4181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f4182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t0 f4185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d0 f4191m;
    public final boolean n;
    public final List o;
    public final g0 p;
    public final k q;
    public final j r;
    public final int s;

    public l(w wVar, List list, e eVar, com.google.net.cronet.okhttptransport.b bVar, long j2, boolean z, t0 t0Var, int i2, long j3, int i3, int i4, int i5, d0 d0Var, boolean z2, List list2, g0 g0Var) {
        this.f4180a = wVar;
        this.b = list;
        this.f4181c = eVar;
        this.f4182d = bVar;
        this.f4183e = j2;
        this.f4184f = z;
        this.f4185g = t0Var;
        this.f4186h = i2;
        this.f4187i = j3;
        this.f4188j = i3;
        this.f4189k = i4;
        this.f4190l = i5;
        this.f4191m = d0Var;
        this.n = z2;
        this.o = list2;
        this.p = g0Var;
        this.q = new k(this, z, eVar, t0Var, bVar);
        this.r = wVar.f4247e;
        this.s = ((int[]) bVar.b).length;
    }

    public final long a(e eVar, int i2, int i3) {
        eVar.b.b.G(i2);
        return (((long) i3) << 32) | (((long) (i3 + 1)) & 4294967295L);
    }
}
