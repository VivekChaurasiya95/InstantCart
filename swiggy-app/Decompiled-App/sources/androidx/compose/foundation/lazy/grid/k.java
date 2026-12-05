package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.foundation.lazy.layout.v0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f3817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f3818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f3820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f3821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f3824j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar, t0 t0Var, int i2, y yVar, int i3, int i4, long j2) {
        super(0);
        this.f3820f = t0Var;
        this.f3821g = yVar;
        this.f3822h = i3;
        this.f3823i = i4;
        this.f3824j = j2;
        this.f3817c = iVar;
        this.f3818d = t0Var;
        this.f3819e = i2;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final u0 B(int i2, int i3, int i4, long j2) {
        return J(i2, i3, i4, this.f3819e, j2);
    }

    public final q J(int i2, int i3, int i4, int i5, long j2) {
        int iJ;
        i iVar = this.f3817c;
        Object objD = iVar.d(i2);
        Object objG = iVar.b.g(i2);
        List listC = C(this.f3818d, i2, j2);
        if (androidx.compose.ui.unit.b.g(j2)) {
            iJ = androidx.compose.ui.unit.b.k(j2);
        } else {
            if (!androidx.compose.ui.unit.b.f(j2)) {
                androidx.compose.foundation.internal.a.a("does not have fixed height");
            }
            iJ = androidx.compose.ui.unit.b.j(j2);
        }
        LayoutDirection layoutDirection = this.f3820f.b.getLayoutDirection();
        k0 k0Var = this.f3821g.f3891m;
        return new q(i2, objD, iJ, i5, layoutDirection, this.f3822h, this.f3823i, listC, this.f3824j, objG, k0Var, j2, i3, i4);
    }
}
