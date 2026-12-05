package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/x;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/e0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class x extends androidx.compose.ui.node.y0 {
    public final androidx.compose.animation.core.q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.k1 f2848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.k1 f2849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.animation.core.k1 f2850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f0 f2851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g0 f2852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f2853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f2854i;

    public x(androidx.compose.animation.core.q1 q1Var, androidx.compose.animation.core.k1 k1Var, androidx.compose.animation.core.k1 k1Var2, androidx.compose.animation.core.k1 k1Var3, f0 f0Var, g0 g0Var, Function0 function0, y yVar) {
        this.b = q1Var;
        this.f2848c = k1Var;
        this.f2849d = k1Var2;
        this.f2850e = k1Var3;
        this.f2851f = f0Var;
        this.f2852g = g0Var;
        this.f2853h = function0;
        this.f2854i = yVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new e0(this.b, this.f2848c, this.f2849d, this.f2850e, this.f2851f, this.f2852g, this.f2853h, this.f2854i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(xVar.b, this.b) && Intrinsics.e(xVar.f2848c, this.f2848c) && Intrinsics.e(xVar.f2849d, this.f2849d) && Intrinsics.e(xVar.f2850e, this.f2850e) && xVar.f2851f.equals(this.f2851f) && Intrinsics.e(xVar.f2852g, this.f2852g) && xVar.f2853h == this.f2853h && Intrinsics.e(xVar.f2854i, this.f2854i);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        androidx.compose.animation.core.k1 k1Var = this.f2848c;
        int iHashCode2 = (iHashCode + (k1Var != null ? k1Var.hashCode() : 0)) * 31;
        androidx.compose.animation.core.k1 k1Var2 = this.f2849d;
        int iHashCode3 = (iHashCode2 + (k1Var2 != null ? k1Var2.hashCode() : 0)) * 31;
        androidx.compose.animation.core.k1 k1Var3 = this.f2850e;
        return this.f2854i.hashCode() + androidx.activity.a.e(this.f2853h, (this.f2852g.f2712a.hashCode() + ((this.f2851f.f2709a.hashCode() + ((iHashCode3 + (k1Var3 != null ? k1Var3.hashCode() : 0)) * 31)) * 31)) * 31, 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        e0 e0Var = (e0) pVar;
        e0Var.o = this.b;
        e0Var.p = this.f2848c;
        e0Var.q = this.f2849d;
        e0Var.r = this.f2850e;
        e0Var.s = this.f2851f;
        e0Var.t = this.f2852g;
        e0Var.u = this.f2853h;
        e0Var.v = this.f2854i;
    }
}
