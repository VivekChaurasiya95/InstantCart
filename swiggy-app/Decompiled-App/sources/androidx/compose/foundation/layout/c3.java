package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/c3;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/d3;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class c3 extends androidx.compose.ui.node.y0 {
    public final Direction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f3555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3556e;

    public c3(Direction direction, boolean z, Function2 function2, Object obj) {
        this.b = direction;
        this.f3554c = z;
        this.f3555d = function2;
        this.f3556e = obj;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        d3 d3Var = new d3();
        d3Var.o = this.b;
        d3Var.p = this.f3554c;
        d3Var.q = this.f3555d;
        return d3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c3.class != obj.getClass()) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return this.b == c3Var.b && this.f3554c == c3Var.f3554c && Intrinsics.e(this.f3556e, c3Var.f3556e);
    }

    public final int hashCode() {
        return this.f3556e.hashCode() + defpackage.w.c(this.b.hashCode() * 31, 31, this.f3554c);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        d3 d3Var = (d3) pVar;
        d3Var.o = this.b;
        d3Var.p = this.f3554c;
        d3Var.q = this.f3555d;
    }
}
