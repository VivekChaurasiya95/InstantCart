package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.x1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends androidx.compose.ui.p implements androidx.compose.ui.node.w, x1 {
    public Function1 o;

    public u(Function1 function1) {
        this.o = function1;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        z0 z0Var;
        boolean z;
        g1 g1VarG = androidx.compose.ui.node.k.g(this, 2);
        if (g1VarG.I) {
            z0Var = g1VarG.G;
            z = g1VarG.H;
        } else {
            w0 w0Var = i0.f7117a;
            if (w0Var == null) {
                i0.f7117a = new w0();
            } else {
                w0Var.a();
            }
            w0 w0Var2 = i0.f7117a;
            w0Var2.getClass();
            w0Var2.s = g1VarG.p.z;
            w0Var2.r = com.facebook.appevents.cloudbridge.c.g0(g1VarG.f7712c);
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                this.o.invoke(w0Var2);
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                z0Var = w0Var2.o;
                z = w0Var2.p;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        }
        if (z) {
            androidx.compose.ui.semantics.y.n(b0Var, z0Var);
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.graphics.BlockGraphicsLayerModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1.y((s1) obj, t1VarR, 0, 0, this.o, 4);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean k() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.o + ')';
    }
}
