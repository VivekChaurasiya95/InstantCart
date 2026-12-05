package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/y1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/z1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class y1 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f3692g;

    public y1(float f2, float f3, float f4, float f5, boolean z, Function1 function1) {
        this.b = f2;
        this.f3688c = f3;
        this.f3689d = f4;
        this.f3690e = f5;
        this.f3691f = z;
        this.f3692g = function1;
        boolean z2 = true;
        boolean z3 = (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.isNaN(f2)) & (f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.isNaN(f3)) & (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.isNaN(f4));
        if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !Float.isNaN(f5)) {
            z2 = false;
        }
        if (!z3 || !z2) {
            androidx.compose.foundation.layout.internal.a.a("Padding must be non-negative");
        }
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        z1 z1Var = new z1();
        z1Var.o = this.b;
        z1Var.p = this.f3688c;
        z1Var.q = this.f3689d;
        z1Var.r = this.f3690e;
        z1Var.s = this.f3691f;
        return z1Var;
    }

    public final boolean equals(Object obj) {
        y1 y1Var = obj instanceof y1 ? (y1) obj : null;
        return y1Var != null && androidx.compose.ui.unit.g.c(this.b, y1Var.b) && androidx.compose.ui.unit.g.c(this.f3688c, y1Var.f3688c) && androidx.compose.ui.unit.g.c(this.f3689d, y1Var.f3689d) && androidx.compose.ui.unit.g.c(this.f3690e, y1Var.f3690e) && this.f3691f == y1Var.f3691f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3691f) + androidx.appcompat.widget.a1.c(this.f3690e, androidx.appcompat.widget.a1.c(this.f3689d, androidx.appcompat.widget.a1.c(this.f3688c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        z1 z1Var = (z1) pVar;
        z1Var.o = this.b;
        z1Var.p = this.f3688c;
        z1Var.q = this.f3689d;
        z1Var.r = this.f3690e;
        z1Var.s = this.f3691f;
    }
}
