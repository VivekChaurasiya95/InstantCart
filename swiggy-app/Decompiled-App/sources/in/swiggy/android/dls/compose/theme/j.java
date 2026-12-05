package in.swiggy.android.dls.compose.theme;

import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f44771a = new z2(new in.swiggy.android.commons.utils.q(21));

    public static final void a(DlsTextV2RenderingMode dlsTextV2RenderingMode, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(949415887);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.e(dlsTextV2RenderingMode == null ? -1 : dlsTextV2RenderingMode.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i4 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            if (i5 != 0) {
                dlsTextV2RenderingMode = DlsTextV2RenderingMode.TextViewParity;
            }
            androidx.compose.runtime.j.a(f44771a.a(new i(dlsTextV2RenderingMode)), fVar, i0Var, 56);
        }
        DlsTextV2RenderingMode dlsTextV2RenderingMode2 = dlsTextV2RenderingMode;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.superbutton.f0(i2, i3, 1, dlsTextV2RenderingMode2, fVar);
        }
    }
}
