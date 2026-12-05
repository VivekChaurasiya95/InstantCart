package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/h1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/layout/k1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class h1 extends androidx.compose.ui.node.y0 {
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f3995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Orientation f3996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3997e;

    public h1(Function0 function0, g1 g1Var, Orientation orientation, boolean z) {
        this.b = function0;
        this.f3995c = g1Var;
        this.f3996d = orientation;
        this.f3997e = z;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new k1(this.b, this.f3995c, this.f3996d, this.f3997e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.b == h1Var.b && Intrinsics.e(this.f3995c, h1Var.f3995c) && this.f3996d == h1Var.f3996d && this.f3997e == h1Var.f3997e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + defpackage.w.c((this.f3996d.hashCode() + ((this.f3995c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.f3997e);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        k1 k1Var = (k1) pVar;
        k1Var.o = this.b;
        k1Var.p = this.f3995c;
        Orientation orientation = k1Var.q;
        Orientation orientation2 = this.f3996d;
        if (orientation != orientation2) {
            k1Var.q = orientation2;
            androidx.compose.ui.node.c0.e(k1Var);
        }
        boolean z = k1Var.r;
        boolean z2 = this.f3997e;
        if (z == z2) {
            return;
        }
        k1Var.r = z2;
        k1Var.a1();
        androidx.compose.ui.node.c0.e(k1Var);
    }
}
