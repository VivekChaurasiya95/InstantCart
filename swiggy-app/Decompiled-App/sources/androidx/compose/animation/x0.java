package androidx.compose.animation;

import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2855a;
    public final g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n1 f2856c = new n1(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.animation.core.b f2859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f2861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f2862i;

    public x0(Object obj, g1 g1Var) {
        this.f2855a = obj;
        this.b = g1Var;
        EmptyList emptyList = EmptyList.f87280a;
        this.f2857d = androidx.compose.runtime.t.p(emptyList);
        this.f2858e = androidx.compose.runtime.t.p(emptyList);
        this.f2859f = new androidx.compose.animation.core.b(new androidx.compose.ui.geometry.b(0L), androidx.compose.animation.core.c.n, null, 12);
        this.f2861h = new Function0<androidx.compose.ui.geometry.b>() { // from class: androidx.compose.animation.SharedElement$momentumAnimationOffset$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object obj2;
                x0 x0Var = this.b;
                boolean z = x0Var.f2860g;
                androidx.compose.animation.core.b bVar = x0Var.f2859f;
                g1 g1Var2 = x0Var.b;
                if (!z && g1Var2.c() && bVar.e()) {
                    List listC = x0Var.c();
                    int size = listC.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = listC.get(i2);
                        if (((y0) obj2).d().b()) {
                            break;
                        }
                        i2++;
                    }
                    y0 y0Var = (y0) obj2;
                    if (y0Var != null) {
                        androidx.compose.animation.core.b0 b0Var = y0Var.d().f2830f;
                        if (b0Var instanceof androidx.compose.animation.core.x0) {
                            androidx.compose.animation.core.x0 x0Var2 = (androidx.compose.animation.core.x0) b0Var;
                            kotlinx.coroutines.n.w(g1Var2.b, null, null, new SharedElement$momentumAnimationOffset$1$2$1(x0Var, new androidx.compose.animation.core.x0(x0Var2.f2693a, x0Var2.b, new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L))), null), 3);
                        }
                        x0Var.f2860g = true;
                    }
                }
                return new androidx.compose.ui.geometry.b(((androidx.compose.ui.geometry.b) bVar.d()).f6991a);
            }
        };
        this.f2862i = new Function0<Unit>() { // from class: androidx.compose.animation.SharedElement$observingVisibilityChange$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List listB = this.b.b();
                int size = listB.size();
                for (int i2 = 0; i2 < size; i2++) {
                    y0 y0Var = (y0) listB.get(i2);
                    if (y0Var.d().b() && y0Var.j()) {
                        break;
                    }
                }
                return Unit.f87273a;
            }
        };
    }

    public final boolean a() {
        n1 n1Var = this.f2856c;
        return n1Var.a().b() || n1Var.a().d() || ((StateChangeRequest) n1Var.f2819g) == StateChangeRequest.MatchFound;
    }

    public final List b() {
        return (List) ((w2) this.f2857d).getValue();
    }

    public final List c() {
        return (List) ((w2) this.f2858e).getValue();
    }

    public final boolean d() {
        List listC = c();
        int size = listC.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.animation.core.q1 q1Var = ((y0) listC.get(i2)).d().b;
            while (true) {
                androidx.compose.animation.core.q1 q1Var2 = q1Var.b;
                if (q1Var2 == null) {
                    break;
                }
                q1Var = q1Var2;
            }
            if (!Intrinsics.e(q1Var.f2630a.h(), ((w2) q1Var.f2632d).getValue())) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        List listB = b();
        ArrayList arrayList = new ArrayList();
        int size = listB.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            y0 y0Var = (y0) listB.get(i2);
            if (y0Var.j()) {
                arrayList.add(y0Var);
                if (y0Var.d().b()) {
                    z = true;
                }
            }
        }
        ((w2) this.f2858e).setValue(arrayList);
        n1 n1Var = this.f2856c;
        x0 x0Var = (x0) n1Var.f2815c;
        androidx.compose.runtime.g1 g1Var = (androidx.compose.runtime.g1) n1Var.f2817e;
        if (x0Var.c().size() > 1 && z) {
            n1Var.f2819g = StateChangeRequest.MatchFound;
            ((s2) g1Var).j(n1Var.f2814a + 1);
        } else if (!x0Var.b.c()) {
            n1Var.f2819g = StateChangeRequest.NoRequest;
            n1Var.f2814a = ((s2) g1Var).i();
            ((w2) ((androidx.compose.runtime.h1) n1Var.f2816d)).setValue(n0.f2813a);
        } else if (!z) {
            n1Var.f2819g = StateChangeRequest.VisibleContentAbsentDuringTransition;
            ((s2) g1Var).j(n1Var.f2814a + 1);
        }
        n1Var.b();
    }
}
