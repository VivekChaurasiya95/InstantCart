package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class uh extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public androidx.compose.animation.core.i o;
    public androidx.compose.ui.c p;
    public boolean s;
    public long q = -9223372034707292160L;
    public long r = androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15);
    public final androidx.compose.runtime.h1 t = androidx.compose.runtime.t.p(null);

    public uh(androidx.compose.animation.core.i iVar, androidx.compose.ui.c cVar) {
        this.o = iVar;
        this.p = cVar;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        this.q = -9223372034707292160L;
        this.s = false;
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        ((androidx.compose.runtime.w2) this.t).setValue(null);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(final androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR;
        th thVar;
        long jD;
        th thVar2;
        y0Var.getClass();
        if (b1Var.M()) {
            this.r = j2;
            this.s = true;
            t1VarR = y0Var.R(j2);
        } else {
            t1VarR = y0Var.R(this.s ? this.r : j2);
        }
        final androidx.compose.ui.layout.t1 t1Var = t1VarR;
        int i2 = t1Var.f7711a;
        int i3 = t1Var.b;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        long j3 = (((long) i3) & 4294967295L) | (((long) i2) << 32);
        if (b1Var.M()) {
            this.q = j3;
            c2 = ' ';
            jD = j3;
            j3 = jD;
        } else {
            long j4 = !androidx.compose.ui.unit.m.b(this.q, -9223372034707292160L) ? this.q : j3;
            androidx.compose.runtime.h1 h1Var = this.t;
            th thVar3 = (th) ((androidx.compose.runtime.w2) h1Var).getValue();
            if (thVar3 != null) {
                androidx.compose.animation.core.b bVar = thVar3.f35657a;
                boolean z = (androidx.compose.ui.unit.m.b(j4, ((androidx.compose.ui.unit.m) bVar.d()).f8737a) || bVar.e()) ? false : true;
                if (!androidx.compose.ui.unit.m.b(j4, ((androidx.compose.ui.unit.m) ((androidx.compose.runtime.w2) bVar.f2474e).getValue()).f8737a) || z) {
                    thVar3.b = ((androidx.compose.ui.unit.m) bVar.d()).f8737a;
                    thVar2 = thVar3;
                    kotlinx.coroutines.n.w(O0(), null, null, new SizeAnimationNoClipNode$animateTo$data$1$1(thVar2, j4, this, null), 3);
                } else {
                    thVar2 = thVar3;
                }
                thVar = thVar2;
            } else {
                long j5 = j4;
                thVar = new th(new androidx.compose.animation.core.b(new androidx.compose.ui.unit.m(j5), androidx.compose.animation.core.c.p, new androidx.compose.ui.unit.m(4294967297L), 8), j5);
            }
            ((androidx.compose.runtime.w2) h1Var).setValue(thVar);
            jD = androidx.compose.ui.unit.c.d(j2, ((androidx.compose.ui.unit.m) thVar.f35657a.d()).f8737a);
        }
        final int i4 = (int) (jD >> c2);
        final int i5 = (int) (jD & 4294967295L);
        final long j6 = j3;
        return b1Var.c0(i4, i5, kotlin.collections.p0.c(), new Function1() { // from class: in.swiggy.android.compose.screen.host.sh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                s1Var.getClass();
                androidx.compose.ui.layout.s1.i(s1Var, t1Var, this.f35590a.p.a(j6, (((long) i5) & 4294967295L) | (((long) i4) << 32), b1Var.getLayoutDirection()));
                return Unit.f87273a;
            }
        });
    }
}
