package in.swiggy.android.dls.compose.utils;

import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void a(String str, in.swiggy.android.dls.imageloading.a aVar, int i2, int i3, q qVar, m mVar, int i4) {
        q qVar2;
        y1 y1VarW;
        str.getClass();
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-142144128);
        int i5 = (i0Var.g(str) ? 4 : 2) | i4 | (i0Var.g(aVar) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        int i6 = i5 | 14352384;
        if ((4793491 & i6) != 4793490 || !i0Var.I()) {
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i0Var.s(false);
            String strB = aVar.f45171a.b(i2, i3, str);
            i0Var.j0(-1224400529);
            boolean zG = ((i6 & 112) == 32) | i0Var.g(strB);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new DlsRemoteDrawableImageKt$DlsRemoteDrawableImage$1$1(aVar, strB, h1Var, null);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            j.g(i0Var, strB, (Function2) objU2);
            androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) h1Var.getValue();
            if (iVar != null) {
                p.b(iVar, null, qVar, null, null, i0Var, ((i6 >> 6) & 896) | 48, 248);
                qVar2 = qVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(str, aVar, i2, i3, qVar2, i4);
            }
        }
        i0Var.c0();
        qVar2 = qVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(str, aVar, i2, i3, qVar2, i4);
        }
    }
}
