package in.swiggy.android.dls.compose.utils;

import androidx.compose.material.t2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {
    public static final void a(int i2, q qVar, long j2, long j3, Function0 function0, m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1391375332);
        int i4 = i3 | (i0Var.e(i2) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128) | (i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.f(j3) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if ((74899 & i4) == 74898 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.e0();
            if ((i3 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            i0Var.s(false);
            t2.b(((Number) bVar.d()).floatValue(), qVar, j2, j3, i0Var, (i4 >> 3) & 8176);
            Float fValueOf = Float.valueOf(1.0f);
            i0Var.j0(-1224400529);
            boolean zI = ((i4 & 112) == 32) | i0Var.i(bVar) | ((i4 & 458752) == 131072);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new LinearProgressWithAnimationKt$LinearProgressWithAnimation$1$1(bVar, i2, function0, null);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            j.g(i0Var, fValueOf, (Function2) objU2);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(i2, qVar, j2, j3, function0, i3);
        }
    }
}
