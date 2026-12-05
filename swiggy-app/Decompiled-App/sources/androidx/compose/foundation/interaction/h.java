package androidx.compose.foundation.interaction;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public static final h1 a(l lVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = t.p(Boolean.FALSE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean z = (((i2 & 14) ^ 6) > 4 && i0Var.g(lVar)) || (i2 & 6) == 4;
        Object objU2 = i0Var.U();
        if (z || objU2 == w0Var) {
            objU2 = new FocusInteractionKt$collectIsFocusedAsState$1$1(lVar, h1Var, null);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.g(i0Var, lVar, (Function2) objU2);
        return h1Var;
    }
}
