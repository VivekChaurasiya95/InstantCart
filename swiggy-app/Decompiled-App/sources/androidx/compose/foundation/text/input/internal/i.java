package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final void a(CursorAnchorInfo.Builder builder, x0 x0Var, androidx.compose.ui.geometry.c cVar) {
        if (cVar.f()) {
            return;
        }
        x xVar = x0Var.b;
        int i2 = xVar.f8697f - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        int iD = kotlin.ranges.r.d(xVar.e(cVar.b), 0, i2);
        int iD2 = kotlin.ranges.r.d(xVar.e(cVar.f6995d), 0, i2);
        if (iD > iD2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(x0Var.e(iD), xVar.f(iD), x0Var.f(iD), xVar.b(iD));
            if (iD == iD2) {
                return;
            } else {
                iD++;
            }
        }
    }
}
