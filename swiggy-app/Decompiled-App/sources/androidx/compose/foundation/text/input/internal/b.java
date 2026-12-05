package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.foundation.text.e0;
import androidx.compose.foundation.text.i0;
import androidx.compose.foundation.text.r1;
import androidx.compose.foundation.text.t1;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import androidx.compose.ui.text.x0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.compose.ui.text.input.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f4791a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f4792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0 f4793d;

    @Override // androidx.compose.ui.text.input.t
    public final void a() {
        j(null);
    }

    @Override // androidx.compose.ui.text.input.t
    public final void b() throws Throwable {
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.b = null;
        b0 b0VarI = i();
        if (b0VarI != null) {
            ((j0) b0VarI).e();
        }
    }

    @Override // androidx.compose.ui.text.input.t
    public final void c() {
        f2 f2Var;
        p pVar = this.f4791a;
        if (pVar == null || (f2Var = (f2) c0.a(pVar, i1.q)) == null) {
            return;
        }
        ((j1) f2Var).a();
    }

    @Override // androidx.compose.ui.text.input.t
    public final void d(y yVar, y yVar2) {
        t tVar = this.f4792c;
        if (tVar != null) {
            boolean z = (a1.b(tVar.f4832h.b, yVar2.b) && Intrinsics.e(tVar.f4832h.f8541c, yVar2.f8541c)) ? false : true;
            tVar.f4832h = yVar2;
            int size = tVar.f4834j.size();
            for (int i2 = 0; i2 < size; i2++) {
                u uVar = (u) ((WeakReference) tVar.f4834j.get(i2)).get();
                if (uVar != null) {
                    uVar.f4843g = yVar2;
                }
            }
            r rVar = tVar.f4837m;
            synchronized (rVar.f4814c) {
                rVar.f4821j = null;
                rVar.f4823l = null;
                rVar.f4822k = null;
                rVar.f4824m = null;
                rVar.n = null;
            }
            if (Intrinsics.e(yVar, yVar2)) {
                if (z) {
                    n nVar = tVar.b;
                    int iF = a1.f(yVar2.b);
                    int iE = a1.e(yVar2.b);
                    a1 a1Var = tVar.f4832h.f8541c;
                    int iF2 = a1Var != null ? a1.f(a1Var.f8309a) : -1;
                    a1 a1Var2 = tVar.f4832h.f8541c;
                    nVar.b().updateSelection((View) nVar.b, iF, iE, iF2, a1Var2 != null ? a1.e(a1Var2.f8309a) : -1);
                    return;
                }
                return;
            }
            if (yVar != null && (!Intrinsics.e(yVar.f8540a.b, yVar2.f8540a.b) || (a1.b(yVar.b, yVar2.b) && !Intrinsics.e(yVar.f8541c, yVar2.f8541c)))) {
                n nVar2 = tVar.b;
                nVar2.b().restartInput((View) nVar2.b);
                return;
            }
            int size2 = tVar.f4834j.size();
            for (int i3 = 0; i3 < size2; i3++) {
                u uVar2 = (u) ((WeakReference) tVar.f4834j.get(i3)).get();
                if (uVar2 != null) {
                    y yVar3 = tVar.f4832h;
                    n nVar3 = tVar.b;
                    if (uVar2.f4847k) {
                        uVar2.f4843g = yVar3;
                        if (uVar2.f4845i) {
                            nVar3.b().updateExtractedText((View) nVar3.b, uVar2.f4844h, in.swiggy.android.widget.rxcards.viewmodels.rig.h.n(yVar3));
                        }
                        a1 a1Var3 = yVar3.f8541c;
                        long j2 = yVar3.b;
                        int iF3 = a1Var3 != null ? a1.f(a1Var3.f8309a) : -1;
                        a1 a1Var4 = yVar3.f8541c;
                        nVar3.b().updateSelection((View) nVar3.b, a1.f(j2), a1.e(j2), iF3, a1Var4 != null ? a1.e(a1Var4.f8309a) : -1);
                    }
                }
            }
        }
    }

    @Override // androidx.compose.ui.text.input.t
    public final void e() {
        f2 f2Var;
        p pVar = this.f4791a;
        if (pVar == null || (f2Var = (f2) c0.a(pVar, i1.q)) == null) {
            return;
        }
        ((j1) f2Var).b();
    }

    @Override // androidx.compose.ui.text.input.t
    public final void f(y yVar, androidx.compose.ui.text.input.j jVar, e0 e0Var, i0 i0Var) {
        j(new r1(yVar, this, jVar, e0Var, i0Var));
    }

    @Override // androidx.compose.ui.text.input.t
    public final void g(y yVar, androidx.compose.ui.text.input.r rVar, x0 x0Var, t1 t1Var, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2) {
        t tVar = this.f4792c;
        if (tVar != null) {
            r rVar2 = tVar.f4837m;
            synchronized (rVar2.f4814c) {
                try {
                    rVar2.f4821j = yVar;
                    rVar2.f4823l = rVar;
                    rVar2.f4822k = x0Var;
                    rVar2.f4824m = cVar;
                    rVar2.n = cVar2;
                    if (rVar2.f4816e || rVar2.f4815d) {
                        rVar2.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.compose.ui.text.input.t
    public final void h(androidx.compose.ui.geometry.c cVar) {
        Rect rect;
        t tVar = this.f4792c;
        if (tVar != null) {
            tVar.f4836l = new Rect(kotlin.math.c.b(cVar.f6993a), kotlin.math.c.b(cVar.b), kotlin.math.c.b(cVar.f6994c), kotlin.math.c.b(cVar.f6995d));
            if (!tVar.f4834j.isEmpty() || (rect = tVar.f4836l) == null) {
                return;
            }
            tVar.f4826a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final b0 i() {
        j0 j0Var = this.f4793d;
        if (j0Var != null) {
            return j0Var;
        }
        if (!androidx.compose.foundation.text.handwriting.e.f4742a) {
            return null;
        }
        j0 j0VarB = kotlinx.coroutines.flow.k.b(1, 0, BufferOverflow.DROP_LATEST, 2);
        this.f4793d = j0VarB;
        return j0VarB;
    }

    public final void j(r1 r1Var) {
        p pVar = this.f4791a;
        if (pVar == null) {
            return;
        }
        this.b = pVar.n ? kotlinx.coroutines.n.w(pVar.O0(), null, CoroutineStart.UNDISPATCHED, new LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1(pVar, new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2(r1Var, this, pVar, null), null), 1) : null;
    }

    public final void k(p pVar) {
        if (this.f4791a != pVar) {
            androidx.compose.foundation.internal.a.c("Expected textInputModifierNode to be " + pVar + " but was " + this.f4791a);
        }
        this.f4791a = null;
    }
}
