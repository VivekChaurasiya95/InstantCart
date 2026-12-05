package androidx.compose.foundation;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/i1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/k1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class i1 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.text.selection.y0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.text.selection.w0 f3494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y1 f3495d;

    public i1(androidx.compose.foundation.text.selection.y0 y0Var, androidx.compose.foundation.text.selection.w0 w0Var, y1 y1Var) {
        this.b = y0Var;
        this.f3494c = w0Var;
        this.f3495d = y1Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new k1(this.b, this.f3494c, this.f3495d);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.f3495d.hashCode() + ((this.f3494c.hashCode() + defpackage.w.c(androidx.appcompat.widget.a1.c(Float.NaN, androidx.appcompat.widget.a1.c(Float.NaN, androidx.camera.camera2.internal.l.c(defpackage.w.c(androidx.appcompat.widget.a1.c(Float.NaN, this.b.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        k1 k1Var = (k1) pVar;
        k1Var.getClass();
        y1 y1Var = k1Var.q;
        View view = k1Var.r;
        androidx.compose.ui.unit.d dVar = k1Var.s;
        k1Var.o = this.b;
        k1Var.p = this.f3494c;
        y1 y1Var2 = this.f3495d;
        k1Var.q = y1Var2;
        View viewK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(k1Var);
        androidx.compose.ui.unit.d dVar2 = androidx.compose.ui.node.k.j(k1Var).z;
        if (k1Var.t != null) {
            androidx.compose.ui.semantics.a0 a0Var = l1.f3527a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) && !y1Var2.a()) || !androidx.compose.ui.unit.g.c(Float.NaN, Float.NaN) || !androidx.compose.ui.unit.g.c(Float.NaN, Float.NaN) || !y1Var2.equals(y1Var) || !viewK.equals(view) || !Intrinsics.e(dVar2, dVar)) {
                k1Var.b1();
            }
        }
        k1Var.c1();
    }
}
