package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 extends androidx.compose.ui.p implements androidx.compose.ui.node.o {
    public androidx.compose.foundation.interaction.l o;
    public int p;
    public final androidx.compose.animation.core.b q;
    public kotlinx.coroutines.u1 r;

    public p0(androidx.compose.foundation.interaction.l lVar, int i2) {
        lVar.getClass();
        this.o = lVar;
        this.p = i2;
        this.q = androidx.compose.animation.core.c.a(1.0f);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        a1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        kotlinx.coroutines.u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r = null;
    }

    public final void a1() {
        if (this.n) {
            kotlinx.coroutines.u1 u1Var = this.r;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.r = kotlinx.coroutines.n.w(O0(), null, null, new PressScaleNode$restartPressCollection$1(this, null), 3);
        }
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        float fFloatValue = ((Number) this.q.d()).floatValue();
        if (fFloatValue == 1.0f) {
            h0Var.a();
            return;
        }
        androidx.work.impl.model.z zVar = h0Var.f7814a.b;
        long jY = zVar.y();
        zVar.k().save();
        try {
            androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) zVar.b;
            vVar.x(fFloatValue, fFloatValue, com.bumptech.glide.e.l(((androidx.work.impl.model.z) vVar.b).y()));
            h0Var.a();
        } finally {
            defpackage.w.C(zVar, jY);
        }
    }
}
