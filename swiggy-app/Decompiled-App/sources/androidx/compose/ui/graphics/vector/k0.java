package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends androidx.compose.ui.graphics.painter.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f7356f = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.e(0));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f7357g = androidx.compose.runtime.t.p(Boolean.FALSE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f7358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.runtime.p f7359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h1 f7360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.graphics.b0 f7362l;

    public k0(c cVar) {
        d0 d0Var = new d0(cVar);
        d0Var.f7289f = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit = Unit.f87273a;
                ((w2) this.b.f7360j).setValue(unit);
                return unit;
            }
        };
        this.f7358h = d0Var;
        this.f7360j = androidx.compose.runtime.t.o(Unit.f87273a, androidx.compose.runtime.w0.f6820c);
        this.f7361k = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.f7361k = f2;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(androidx.compose.ui.graphics.b0 b0Var) {
        this.f7362l = b0Var;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        return ((androidx.compose.ui.geometry.e) ((w2) this.f7356f).getValue()).f7003a;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        androidx.compose.ui.graphics.b0 b0Var = this.f7362l;
        d0 d0Var = this.f7358h;
        if (b0Var == null) {
            b0Var = (androidx.compose.ui.graphics.b0) ((w2) d0Var.f7290g).getValue();
        }
        if (((Boolean) ((w2) this.f7357g).getValue()).booleanValue() && dVar.getLayoutDirection() == LayoutDirection.Rtl) {
            long jE0 = dVar.E0();
            androidx.work.impl.model.z zVarX0 = dVar.x0();
            long jY = zVarX0.y();
            zVarX0.k().save();
            try {
                ((androidx.appcompat.app.v) zVarX0.b).x(-1.0f, 1.0f, jE0);
                d0Var.e(dVar, this.f7361k, b0Var);
                defpackage.w.C(zVarX0, jY);
            } catch (Throwable th) {
                defpackage.w.C(zVarX0, jY);
                throw th;
            }
        } else {
            d0Var.e(dVar, this.f7361k, b0Var);
        }
        ((w2) this.f7360j).getValue();
    }
}
