package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/q0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/p0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class q0 extends androidx.compose.ui.node.y0 {
    public g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f2824c;

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new p0(this.b, this.f2824c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q0) {
            q0 q0Var = (q0) obj;
            if (this.b == q0Var.b && this.f2824c == q0Var.f2824c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + androidx.activity.a.e(this.f2824c, this.b.hashCode() * 31, 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        p0 p0Var = (p0) pVar;
        p0Var.o = this.b;
        p0Var.p = this.f2824c;
        p0Var.q.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
