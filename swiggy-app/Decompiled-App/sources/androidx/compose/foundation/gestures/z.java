package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/z;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/gestures/b0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class z extends androidx.compose.ui.node.y0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.activity.m0 f3479i = new androidx.activity.m0(13);
    public final androidx.compose.material.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Orientation f3480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.c f3483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.c f3484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3485h;

    public z(androidx.compose.material.p pVar, Orientation orientation, boolean z, boolean z2, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, boolean z3) {
        this.b = pVar;
        this.f3480c = orientation;
        this.f3481d = z;
        this.f3482e = z2;
        this.f3483f = cVar;
        this.f3484g = cVar2;
        this.f3485h = z3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        androidx.activity.m0 m0Var = f3479i;
        boolean z = this.f3481d;
        Orientation orientation = this.f3480c;
        b0 b0Var = new b0(m0Var, z, null, orientation);
        b0Var.J = this.b;
        b0Var.K = orientation;
        b0Var.L = this.f3482e;
        b0Var.M = this.f3483f;
        b0Var.N = this.f3484g;
        b0Var.O = this.f3485h;
        return b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.b, zVar.b) && this.f3480c == zVar.f3480c && this.f3481d == zVar.f3481d && this.f3482e == zVar.f3482e && Intrinsics.e(this.f3483f, zVar.f3483f) && Intrinsics.e(this.f3484g, zVar.f3484g) && this.f3485h == zVar.f3485h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3485h) + ((this.f3484g.hashCode() + ((this.f3483f.hashCode() + defpackage.w.c(defpackage.w.c((this.f3480c.hashCode() + (this.b.hashCode() * 31)) * 31, 961, this.f3481d), 31, this.f3482e)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        boolean z;
        boolean z2;
        b0 b0Var = (b0) pVar;
        androidx.compose.material.p pVar2 = b0Var.J;
        androidx.compose.material.p pVar3 = this.b;
        if (Intrinsics.e(pVar2, pVar3)) {
            z = false;
        } else {
            b0Var.J = pVar3;
            z = true;
        }
        Orientation orientation = b0Var.K;
        Orientation orientation2 = this.f3480c;
        if (orientation != orientation2) {
            b0Var.K = orientation2;
            z = true;
        }
        boolean z3 = b0Var.O;
        boolean z4 = this.f3485h;
        if (z3 != z4) {
            b0Var.O = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        b0Var.M = this.f3483f;
        b0Var.N = this.f3484g;
        b0Var.L = this.f3482e;
        b0Var.u1(f3479i, this.f3481d, null, orientation2, z2);
    }
}
