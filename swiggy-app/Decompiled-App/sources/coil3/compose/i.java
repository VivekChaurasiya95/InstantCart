package coil3.compose;

import android.os.Trace;
import androidx.compose.runtime.f2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.r0;
import coil3.size.Precision;
import coil3.size.Scale;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends androidx.compose.ui.graphics.painter.c implements f2 {
    public static final r0 v = new r0(25);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b0 f13481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g1 f13483j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f13485l;
    public Function1 n;
    public l q;
    public c r;
    public final q0 s;
    public final q0 t;
    public final e0 u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f13479f = t.p(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13480g = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f13484k = 9205357640488583168L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function1 f13486m = v;
    public androidx.compose.ui.layout.p o = androidx.compose.ui.layout.o.b;
    public int p = 1;

    public i(c cVar) {
        this.r = cVar;
        this.s = kotlinx.coroutines.flow.i.a(cVar);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(d.f13475a);
        this.t = q0VarA;
        this.u = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static final coil3.request.f k(i iVar, coil3.request.f fVar, boolean z) {
        coil3.request.c cVarA = coil3.request.f.a(fVar);
        cVarA.f13777d = new com.airbnb.lottie.network.f(5, fVar, iVar);
        coil3.request.e eVar = fVar.t;
        if (eVar.f13804g == null) {
            cVarA.f13786m = coil3.size.g.f13850a;
        }
        if (eVar.f13805h == null) {
            androidx.compose.ui.layout.p pVar = iVar.o;
            int i2 = coil3.compose.internal.i.b;
            cVarA.n = (Intrinsics.e(pVar, androidx.compose.ui.layout.o.b) || Intrinsics.e(pVar, androidx.compose.ui.layout.o.f7682e)) ? Scale.FIT : Scale.FILL;
        }
        if (eVar.f13806i == null) {
            cVarA.o = Precision.INEXACT;
        }
        if (z) {
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
            cVarA.f13780g = emptyCoroutineContext;
            cVarA.f13781h = emptyCoroutineContext;
            cVarA.f13782i = emptyCoroutineContext;
        }
        return cVarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void l(i iVar, h hVar) {
        coil3.request.i iVar2;
        androidx.compose.ui.graphics.painter.c cVarA;
        Function1 function1;
        Object objA;
        f2 f2Var;
        f2 f2Var2;
        q0 q0Var = iVar.t;
        h hVar2 = (h) q0Var.getValue();
        h hVar3 = (h) iVar.f13486m.invoke(hVar);
        q0Var.k(hVar3);
        androidx.compose.ui.layout.p pVar = iVar.o;
        if (!(hVar3 instanceof g)) {
            if (hVar3 instanceof e) {
                iVar2 = ((e) hVar3).b;
            } else {
                cVarA = null;
            }
            if (cVarA == null) {
                cVarA = hVar3.a();
            }
            ((w2) iVar.f13479f).setValue(cVarA);
            if (hVar2.a() != hVar3.a()) {
                objA = hVar2.a();
                if (objA instanceof f2) {
                    f2Var = (f2) objA;
                } else {
                    f2Var = null;
                }
                if (f2Var != null) {
                    f2Var.g();
                }
                Object objA2 = hVar3.a();
                f2Var2 = objA2 instanceof f2 ? (f2) objA2 : null;
                if (f2Var2 != null) {
                    f2Var2.b();
                }
            }
            function1 = iVar.n;
            if (function1 != null) {
                function1.invoke(hVar3);
            }
        }
        iVar2 = ((g) hVar3).b;
        coil3.transition.f fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(iVar2.a(), coil3.request.h.f13822a)).a(k.f13505a, iVar2);
        if (fVarA instanceof coil3.transition.b) {
            androidx.compose.ui.graphics.painter.c cVarA2 = hVar2.a();
            if (!(hVar2 instanceof f)) {
                cVarA2 = null;
            }
            androidx.compose.ui.graphics.painter.c cVarA3 = hVar3.a();
            kotlin.time.e eVar = kotlin.time.f.b;
            cVarA = new n(cVarA2, cVarA3, pVar, com.google.android.play.core.appupdate.b.J0(((coil3.transition.b) fVarA).f13875c, DurationUnit.MILLISECONDS), ((iVar2 instanceof coil3.request.n) && ((coil3.request.n) iVar2).f13844g) ? false : true, ((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(iVar2.a(), k.f13506c)).booleanValue());
        } else {
            cVarA = null;
        }
        if (cVarA == null) {
            cVarA = hVar3.a();
        }
        ((w2) iVar.f13479f).setValue(cVarA);
        if (hVar2.a() != hVar3.a()) {
            objA = hVar2.a();
            if (objA instanceof f2) {
                f2Var = (f2) objA;
            } else {
                f2Var = null;
            }
            if (f2Var != null) {
                f2Var.g();
            }
            Object objA3 = hVar3.a();
            if (objA3 instanceof f2) {
            }
            if (f2Var2 != null) {
                f2Var2.b();
            }
        }
        function1 = iVar.n;
        if (function1 != null) {
            function1.invoke(hVar3);
        }
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.f13480g = f2;
        return true;
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objM = m();
            f2 f2Var = objM instanceof f2 ? (f2) objM : null;
            if (f2Var != null) {
                f2Var.b();
            }
            n();
            this.f13482i = true;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        this.f13481h = b0Var;
        return true;
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        g1 g1Var = this.f13483j;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.f13483j = null;
        Object objM = m();
        f2 f2Var = objM instanceof f2 ? (f2) objM : null;
        if (f2Var != null) {
            f2Var.f();
        }
        this.f13482i = false;
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        g1 g1Var = this.f13483j;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.f13483j = null;
        Object objM = m();
        f2 f2Var = objM instanceof f2 ? (f2) objM : null;
        if (f2Var != null) {
            f2Var.g();
        }
        this.f13482i = false;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        androidx.compose.ui.graphics.painter.c cVarM = m();
        if (cVarM != null) {
            return cVarM.i();
        }
        return 9205357640488583168L;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        long jH = dVar.h();
        if (!androidx.compose.ui.geometry.e.a(this.f13484k, jH)) {
            this.f13484k = jH;
        }
        androidx.compose.ui.graphics.painter.c cVarM = m();
        if (cVarM != null) {
            cVarM.e(dVar, dVar.h(), this.f13480g, this.f13481h);
        }
    }

    public final androidx.compose.ui.graphics.painter.c m() {
        return (androidx.compose.ui.graphics.painter.c) ((w2) this.f13479f).getValue();
    }

    public final void n() {
        c cVar = this.r;
        if (cVar == null) {
            return;
        }
        d0 d0Var = this.f13485l;
        if (d0Var == null) {
            Intrinsics.l(AuthorizationResponseParser.SCOPE);
            throw null;
        }
        AsyncImagePainter$launchJob$1 asyncImagePainter$launchJob$1 = new AsyncImagePainter$launchJob$1(this, cVar, null);
        CoroutineContext coroutineContext = d0Var.getCoroutineContext();
        int i2 = coil3.compose.internal.i.b;
        CoroutineContext.Element element = coroutineContext.get(kotlin.coroutines.f.i1);
        z zVar = element instanceof z ? (z) element : null;
        u1 u1VarV = (zVar == null || zVar.equals(o0.b)) ? kotlinx.coroutines.n.v(d0Var, o0.b, CoroutineStart.UNDISPATCHED, asyncImagePainter$launchJob$1) : kotlinx.coroutines.n.v(kotlinx.coroutines.n.a(new coil3.compose.internal.d(d0Var.getCoroutineContext())), new coil3.compose.internal.e(zVar), CoroutineStart.UNDISPATCHED, asyncImagePainter$launchJob$1);
        g1 g1Var = this.f13483j;
        if (g1Var != null) {
            g1Var.e(null);
        }
        this.f13483j = u1VarV;
    }

    public final void o(c cVar) {
        if (Intrinsics.e(this.r, cVar)) {
            return;
        }
        this.r = cVar;
        if (cVar == null) {
            g1 g1Var = this.f13483j;
            if (g1Var != null) {
                g1Var.e(null);
            }
            this.f13483j = null;
        } else if (this.f13482i) {
            n();
        }
        if (cVar != null) {
            q0 q0Var = this.s;
            q0Var.getClass();
            q0Var.l(null, cVar);
        }
    }
}
