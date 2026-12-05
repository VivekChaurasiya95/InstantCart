package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.foundation.lazy.layout.v0;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f4117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f4118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t0 f4121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.e f4124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.f f4125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f4126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4127m;
    public final /* synthetic */ long n;
    public final /* synthetic */ d0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j2, boolean z, n nVar, t0 t0Var, int i2, int i3, androidx.compose.ui.e eVar, androidx.compose.ui.f fVar, int i4, int i5, long j3, d0 d0Var) {
        super(0);
        this.f4120f = z;
        this.f4121g = t0Var;
        this.f4122h = i2;
        this.f4123i = i3;
        this.f4124j = eVar;
        this.f4125k = fVar;
        this.f4126l = i4;
        this.f4127m = i5;
        this.n = j3;
        this.o = d0Var;
        this.f4117c = nVar;
        this.f4118d = t0Var;
        this.f4119e = androidx.compose.ui.unit.c.b(0, z ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : androidx.compose.ui.unit.b.h(j2), 5);
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final u0 B(int i2, int i3, int i4, long j2) {
        return J(i2, j2);
    }

    public final v J(int i2, long j2) {
        n nVar = this.f4117c;
        Object objD = nVar.d(i2);
        Object objG = nVar.b.g(i2);
        return new v(i2, C(this.f4118d, i2, j2), this.f4120f, this.f4124j, this.f4125k, this.f4121g.b.getLayoutDirection(), this.f4126l, this.f4127m, i2 == this.f4122h + (-1) ? 0 : this.f4123i, this.n, objD, objG, this.o.o, j2);
    }
}
