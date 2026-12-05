package in.swiggy.android.composer.feature.voiceSearch.ui;

import androidx.compose.foundation.layout.k;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.style.j;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f38977a;
    public final /* synthetic */ int b;

    public c(List list, int i2) {
        this.f38977a = list;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        int iIntValue = ((Number) obj2).intValue();
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            String str = (String) this.f38977a.get(this.b);
            q qVarN = k.n(n.b, 14.0f, 8.0f, 14.0f, 8.0f);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = b.f38976a;
                i0Var.t0(objU);
            }
            q qVarG = in.swiggy.android.swiggylynx.utils.f.g(qVarN, (Function1) objU);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jF = wVar.f();
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str, qVarG, jF, 0L, null, 0L, new j(3), 0L, 0, false, 0, 0, null, g0Var.p, false, i0Var, 0, 0, 196088);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
