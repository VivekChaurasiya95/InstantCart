package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.menu.header.compose.kit.MenuClosingTimerSeverity;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.graphics.l f35203a;
    public static final androidx.compose.ui.graphics.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f35204c;

    static {
        androidx.work.impl.model.m mVar = new androidx.work.impl.model.m(1);
        mVar.g("M19 10c0 4.97-4.03 9-9 9-4.971 0-9-4.03-9-9 0-4.971 4.029-9 9-9 4.97 0 9 4.029 9 9z");
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        ArrayList arrayList = (ArrayList) mVar.f12634a;
        f35203a = arrayList != null ? androidx.compose.ui.graphics.vector.m0.h(arrayList, lVarA) : androidx.compose.ui.graphics.p.a();
        androidx.work.impl.model.m mVar2 = new androidx.work.impl.model.m(1);
        mVar2.g("M9.386 11.367c-0.169-0.158-0.274-0.363-0.29-0.553l-0.438-4.18c-0.022-0.289 0.12-0.615 0.373-0.872C9.283 5.506 9.632 5.33 10 5.33c0.367 0 0.711 0.175 0.958 0.43 0.249 0.255 0.389 0.58 0.368 0.87l-0.393 4.179v0.002c-0.014 0.19-0.12 0.396-0.288 0.555-0.168 0.158-0.39 0.263-0.631 0.263-0.239 0-0.461-0.105-0.628-0.262zm1.619 2.263c0 0.555-0.449 1.005-1.004 1.005-0.555 0-1.005-0.45-1.005-1.005 0-0.554 0.45-1.004 1.005-1.004 0.555 0 1.004 0.45 1.004 1.004z");
        androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
        ArrayList arrayList2 = (ArrayList) mVar2.f12634a;
        androidx.compose.ui.graphics.l lVarH = arrayList2 != null ? androidx.compose.ui.graphics.vector.m0.h(arrayList2, lVarA2) : androidx.compose.ui.graphics.p.a();
        lVarH.m(1);
        b = lVarH;
        f35204c = 24.0f;
    }

    public static final void a(MenuClosingTimerSeverity menuClosingTimerSeverity, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        menuClosingTimerSeverity.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(840747383);
        int i3 = (i0Var.e(menuClosingTimerSeverity.ordinal()) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            long jC = menuClosingTimerSeverity == MenuClosingTimerSeverity.Error ? androidx.compose.ui.graphics.i0.c(4293211476L) : androidx.compose.ui.graphics.i0.c(4291853568L);
            long j2 = androidx.compose.ui.graphics.a0.f7009e;
            float f2 = f35204c;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(nVar, f2);
            boolean zF = i0Var.f(jC);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                k7 k7Var = new k7(0, jC, j2);
                i0Var.t0(k7Var);
                objU = k7Var;
            }
            androidx.compose.foundation.f2.c(qVarO, (Function1) objU, i0Var, 0);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(menuClosingTimerSeverity, qVar, i2, 6);
        }
    }
}
