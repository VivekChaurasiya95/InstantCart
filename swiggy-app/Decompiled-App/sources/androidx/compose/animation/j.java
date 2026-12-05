package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/j;", "S", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/k;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class j<S> extends androidx.compose.ui.node.y0 {
    public final androidx.compose.animation.core.k1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f2800d;

    public j(androidx.compose.animation.core.k1 k1Var, androidx.compose.runtime.h1 h1Var, l lVar) {
        this.b = k1Var;
        this.f2799c = h1Var;
        this.f2800d = lVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        k kVar = new k();
        kVar.o = this.b;
        kVar.p = this.f2799c;
        kVar.q = this.f2800d;
        kVar.r = -9223372034707292160L;
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(jVar.b, this.b) && jVar.f2799c.equals(this.f2799c);
    }

    public final int hashCode() {
        int iHashCode = this.f2800d.hashCode() * 31;
        androidx.compose.animation.core.k1 k1Var = this.b;
        return this.f2799c.hashCode() + ((iHashCode + (k1Var != null ? k1Var.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        k kVar = (k) pVar;
        kVar.o = this.b;
        kVar.p = this.f2799c;
        kVar.q = this.f2800d;
    }
}
