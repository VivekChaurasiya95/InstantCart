package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 extends m0 {
    public androidx.compose.animation.core.i o;
    public boolean r;
    public long p = -9223372034707292160L;
    public long q = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
    public final androidx.compose.runtime.h1 s = androidx.compose.runtime.t.p(null);

    public r1(androidx.compose.animation.core.i iVar) {
        this.o = iVar;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        this.p = -9223372034707292160L;
        this.r = false;
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        ((w2) this.s).setValue(null);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(final androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR;
        q1 q1Var;
        long jD;
        q1 q1Var2;
        if (b1Var.M()) {
            this.q = j2;
            this.r = true;
            t1VarR = y0Var.R(j2);
        } else {
            t1VarR = y0Var.R(this.r ? this.q : j2);
        }
        final androidx.compose.ui.layout.t1 t1Var = t1VarR;
        int i2 = t1Var.f7711a;
        int i3 = t1Var.b;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        long j3 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        if (b1Var.M()) {
            this.p = j3;
            c2 = ' ';
            jD = j3;
            j3 = jD;
        } else {
            long j4 = o.k(this.p) ? this.p : j3;
            androidx.compose.runtime.h1 h1Var = this.s;
            q1 q1Var3 = (q1) ((w2) h1Var).getValue();
            if (q1Var3 != null) {
                androidx.compose.animation.core.b bVar = q1Var3.f2825a;
                boolean z = (androidx.compose.ui.unit.m.b(j4, ((androidx.compose.ui.unit.m) bVar.d()).f8737a) || bVar.e()) ? false : true;
                if (!androidx.compose.ui.unit.m.b(j4, ((androidx.compose.ui.unit.m) ((w2) bVar.f2474e).getValue()).f8737a) || z) {
                    q1Var3.b = ((androidx.compose.ui.unit.m) bVar.d()).f8737a;
                    q1Var2 = q1Var3;
                    kotlinx.coroutines.n.w(O0(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(q1Var2, j4, this, null), 3);
                } else {
                    q1Var2 = q1Var3;
                }
                q1Var = q1Var2;
            } else {
                long j5 = j4;
                q1Var = new q1(new androidx.compose.animation.core.b(new androidx.compose.ui.unit.m(j5), androidx.compose.animation.core.c.p, new androidx.compose.ui.unit.m(4294967297L), 8), j5);
            }
            ((w2) h1Var).setValue(q1Var);
            jD = androidx.compose.ui.unit.c.d(j2, ((androidx.compose.ui.unit.m) q1Var.f2825a.d()).f8737a);
        }
        final int i4 = (int) (jD >> c2);
        final int i5 = (int) (jD & 4294967295L);
        final long j6 = j3;
        return b1Var.c0(i4, i5, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>(this) { // from class: androidx.compose.animation.SizeAnimationModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                long j7 = (((long) i4) << 32) | (((long) i5) & 4294967295L);
                LayoutDirection layoutDirection = b1Var.getLayoutDirection();
                long j8 = j6;
                float f2 = (((int) (j7 >> 32)) - ((int) (j8 >> 32))) / 2.0f;
                float f3 = (((int) (j7 & 4294967295L)) - ((int) (j8 & 4294967295L))) / 2.0f;
                float f4 = layoutDirection == LayoutDirection.Ltr ? -1.0f : (-1.0f) * (-1.0f);
                float f5 = (1.0f - 1.0f) * f3;
                int iRound = Math.round((f4 + 1.0f) * f2);
                androidx.compose.ui.layout.s1.i(s1Var, t1Var, (((long) Math.round(f5)) & 4294967295L) | (((long) iRound) << 32));
                return Unit.f87273a;
            }
        });
    }
}
