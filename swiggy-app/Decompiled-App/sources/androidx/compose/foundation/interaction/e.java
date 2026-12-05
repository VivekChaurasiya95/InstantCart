package androidx.compose.foundation.interaction;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static final h1 a(l lVar, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = t.p(Boolean.FALSE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zG = i0Var.g(lVar);
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new DragInteractionKt$collectIsDraggedAsState$1$1(lVar, h1Var, null);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.g(i0Var, lVar, (Function2) objU2);
        return h1Var;
    }

    public static final h1 b(l lVar, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = t.p(Boolean.FALSE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new PressInteractionKt$collectIsPressedAsState$1$1(lVar, h1Var, null);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.g(i0Var, lVar, (Function2) objU2);
        return h1Var;
    }
}
