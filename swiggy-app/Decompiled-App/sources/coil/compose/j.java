package coil.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.f2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends androidx.compose.ui.graphics.painter.c implements f2 {
    public static final Function1 u = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.q f13090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f13091g = kotlinx.coroutines.flow.i.a(new androidx.compose.ui.geometry.e(0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1 f13092h = t.p(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h1 f13093i = t.p(Float.valueOf(1.0f));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h1 f13094j = t.p(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f13095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.ui.graphics.painter.c f13096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function1 f13097m;
    public Function1 n;
    public androidx.compose.ui.layout.p o;
    public int p;
    public boolean q;
    public final h1 r;
    public final h1 s;
    public final h1 t;

    public j(coil.request.k kVar, coil.g gVar) {
        c cVar = c.f13085a;
        this.f13095k = cVar;
        this.f13097m = AsyncImagePainter$Companion$DefaultTransform$1.b;
        this.o = androidx.compose.ui.layout.o.b;
        this.p = 1;
        this.r = t.p(cVar);
        this.s = t.p(kVar);
        this.t = t.p(gVar);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        ((w2) this.f13093i).setValue(Float.valueOf(f2));
        return true;
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        if (this.f13090f != null) {
            return;
        }
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        this.f13090f = qVarA;
        Object obj = this.f13096l;
        f2 f2Var = obj instanceof f2 ? (f2) obj : null;
        if (f2Var != null) {
            f2Var.b();
        }
        if (!this.q) {
            kotlinx.coroutines.n.w(qVarA, null, null, new AsyncImagePainter$onRemembered$1(this, null), 3);
            return;
        }
        coil.request.i iVarA = coil.request.k.a((coil.request.k) ((w2) this.s).getValue());
        iVarA.b = ((coil.g) ((w2) this.t).getValue()).f13207a;
        iVarA.z = null;
        coil.request.k kVarB = iVarA.b();
        Integer num = kVarB.C;
        kVarB.F.getClass();
        Drawable drawableB = coil.util.e.b(kVarB, num);
        l(new e(drawableB != null ? k(drawableB) : null));
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        ((w2) this.f13094j).setValue(b0Var);
        return true;
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        androidx.concurrent.futures.q qVar = this.f13090f;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        this.f13090f = null;
        Object obj = this.f13096l;
        f2 f2Var = obj instanceof f2 ? (f2) obj : null;
        if (f2Var == null) {
            return;
        }
        f2Var.f();
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        androidx.concurrent.futures.q qVar = this.f13090f;
        if (qVar != null) {
            kotlinx.coroutines.n.h(qVar, null);
        }
        this.f13090f = null;
        Object obj = this.f13096l;
        f2 f2Var = obj instanceof f2 ? (f2) obj : null;
        if (f2Var == null) {
            return;
        }
        f2Var.g();
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        androidx.compose.ui.graphics.painter.c cVar = (androidx.compose.ui.graphics.painter.c) ((w2) this.f13092h).getValue();
        androidx.compose.ui.geometry.e eVar = cVar == null ? null : new androidx.compose.ui.geometry.e(cVar.i());
        if (eVar == null) {
            return 9205357640488583168L;
        }
        return eVar.f7003a;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        androidx.compose.ui.geometry.e eVar = new androidx.compose.ui.geometry.e(dVar.h());
        q0 q0Var = this.f13091g;
        q0Var.getClass();
        q0Var.l(null, eVar);
        androidx.compose.ui.graphics.painter.c cVar = (androidx.compose.ui.graphics.painter.c) ((w2) this.f13092h).getValue();
        if (cVar == null) {
            return;
        }
        cVar.e(dVar, dVar.h(), ((Number) ((w2) this.f13093i).getValue()).floatValue(), (b0) ((w2) this.f13094j).getValue());
    }

    public final androidx.compose.ui.graphics.painter.c k(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return in.swiggy.android.widget.list.label.di.a.b(new androidx.compose.ui.graphics.i(((BitmapDrawable) drawable).getBitmap()), this.p);
        }
        return drawable instanceof ColorDrawable ? new androidx.compose.ui.graphics.painter.b(i0.b(((ColorDrawable) drawable).getColor())) : new com.google.accompanist.drawablepainter.c(drawable.mutate());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    public final void l(g gVar) {
        coil.request.l lVar;
        androidx.compose.ui.graphics.painter.c cVarA;
        Function1 function1;
        Object objA;
        f2 f2Var;
        f2 f2Var2;
        g gVar2 = this.f13095k;
        g gVar3 = (g) this.f13097m.invoke(gVar);
        this.f13095k = gVar3;
        ((w2) this.r).setValue(gVar3);
        if (!(gVar3 instanceof f)) {
            if (gVar3 instanceof d) {
                lVar = ((d) gVar3).b;
            } else {
                cVarA = null;
            }
            if (cVarA == null) {
                cVarA = gVar3.a();
            }
            this.f13096l = cVarA;
            ((w2) this.f13092h).setValue(cVarA);
            if (this.f13090f != null && gVar2.a() != gVar3.a()) {
                objA = gVar2.a();
                if (objA instanceof f2) {
                    f2Var = (f2) objA;
                } else {
                    f2Var = null;
                }
                if (f2Var != null) {
                    f2Var.g();
                }
                Object objA2 = gVar3.a();
                f2Var2 = objA2 instanceof f2 ? (f2) objA2 : null;
                if (f2Var2 != null) {
                    f2Var2.b();
                }
            }
            function1 = this.n;
            if (function1 == null) {
                return;
            }
            function1.invoke(gVar3);
        }
        lVar = ((f) gVar3).b;
        coil.transition.f fVarA = lVar.b().f13359j.a(l.f13098a, lVar);
        if (fVarA instanceof coil.transition.b) {
            cVarA = new p(gVar2 instanceof e ? gVar2.a() : null, gVar3.a(), this.o, ((coil.transition.b) fVarA).f13410c, ((lVar instanceof coil.request.s) && ((coil.request.s) lVar).f13384g) ? false : true);
        } else {
            cVarA = null;
        }
        if (cVarA == null) {
            cVarA = gVar3.a();
        }
        this.f13096l = cVarA;
        ((w2) this.f13092h).setValue(cVarA);
        if (this.f13090f != null) {
            objA = gVar2.a();
            if (objA instanceof f2) {
                f2Var = (f2) objA;
            } else {
                f2Var = null;
            }
            if (f2Var != null) {
                f2Var.g();
            }
            Object objA3 = gVar3.a();
            if (objA3 instanceof f2) {
            }
            if (f2Var2 != null) {
                f2Var2.b();
            }
        }
        function1 = this.n;
        if (function1 == null) {
            return;
        }
        function1.invoke(gVar3);
    }
}
