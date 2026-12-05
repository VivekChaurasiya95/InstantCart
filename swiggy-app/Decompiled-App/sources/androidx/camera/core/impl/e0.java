package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public interface e0 {
    static void w(v0 v0Var, e0 e0Var, e0 e0Var2, c cVar) {
        if (!Objects.equals(cVar, p0.t0)) {
            v0Var.p(cVar, e0Var2.h(cVar), e0Var2.e(cVar));
            return;
        }
        androidx.camera.core.resolutionselector.b bVar = (androidx.camera.core.resolutionselector.b) e0Var2.i(cVar, null);
        androidx.camera.core.resolutionselector.b bVar2 = (androidx.camera.core.resolutionselector.b) e0Var.i(cVar, null);
        Config$OptionPriority config$OptionPriorityH = e0Var2.h(cVar);
        if (bVar == null) {
            bVar = bVar2;
        } else if (bVar2 != null) {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarH = in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.H(bVar2);
            androidx.camera.core.resolutionselector.a aVar = bVar.f1873a;
            if (aVar != null) {
                aVarH.b = aVar;
            }
            androidx.camera.core.resolutionselector.c cVar2 = bVar.b;
            if (cVar2 != null) {
                aVarH.f73383c = cVar2;
            }
            androidx.camera.core.b0 b0Var = bVar.f1874c;
            if (b0Var != null) {
                aVarH.f73384d = b0Var;
            }
            bVar = new androidx.camera.core.resolutionselector.b((androidx.camera.core.resolutionselector.a) aVarH.b, (androidx.camera.core.resolutionselector.c) aVarH.f73383c, (androidx.camera.core.b0) aVarH.f73384d);
        }
        v0Var.p(cVar, config$OptionPriorityH, bVar);
    }

    static a1 y(e0 e0Var, e0 e0Var2) {
        if (e0Var == null && e0Var2 == null) {
            return a1.f1420c;
        }
        v0 v0VarM = e0Var2 != null ? v0.m(e0Var2) : v0.j();
        if (e0Var != null) {
            Iterator it = e0Var.a().iterator();
            while (it.hasNext()) {
                w(v0VarM, e0Var2, e0Var, (c) it.next());
            }
        }
        return a1.b(v0VarM);
    }

    Set a();

    boolean c(c cVar);

    Object d(c cVar, Config$OptionPriority config$OptionPriority);

    Object e(c cVar);

    void f(androidx.camera.camera2.interop.d dVar);

    Set g(c cVar);

    Config$OptionPriority h(c cVar);

    Object i(c cVar, Object obj);
}
