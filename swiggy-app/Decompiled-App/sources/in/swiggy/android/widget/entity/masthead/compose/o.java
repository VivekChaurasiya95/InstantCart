package in.swiggy.android.widget.entity.masthead.compose;

import android.content.Context;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import androidx.compose.ui.q;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.x0;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o {
    public static final void a(in.swiggy.android.widget.entity.masthead.compose.kit.n nVar, boolean z, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        boolean z2;
        boolean z3;
        nVar.getClass();
        String str = nVar.f71351a;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1872026511);
        int i3 = (i0Var2.g(nVar) ? 4 : 2) | i2 | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            boolean zBooleanValue = ((Boolean) i0Var2.k(u1.f8147a)).booleanValue();
            boolean zG = i0Var2.g(str) | i0Var2.h(zBooleanValue);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (zBooleanValue) {
                    z2 = false;
                    objU = null;
                } else {
                    e0 e0VarA = new com.google.android.exoplayer2.q(context).a();
                    z2 = false;
                    e0VarA.G(x0.b(in.swiggy.android.commons.utils.imageutil.g.s(str, context, 0, 0, false, BusinessLine.Dineout, false, 92)));
                    e0VarA.f0(2);
                    e0VarA.T(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                    e0VarA.v(nVar.f71354e);
                    e0VarA.b();
                    objU = e0VarA;
                }
                i0Var2.t0(objU);
            } else {
                i3 = i3;
                z2 = false;
            }
            r rVar = (r) objU;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = i0Var2.i(rVar) | ((i3 & 112) == 32 ? true : z2);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new MastheadVideoPlayerKt$MastheadVideoPlayer$1$1(rVar, z, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.i(rVar, boolValueOf, (Function2) objU2, i0Var2);
            boolean zI2 = i0Var2.i(rVar);
            Object objU3 = i0Var2.U();
            if (zI2 || objU3 == w0Var) {
                z3 = true;
                objU3 = new in.swiggy.android.widget.discovery.card.compose.e(rVar, 1);
                i0Var2.t0(objU3);
            } else {
                z3 = true;
            }
            androidx.compose.runtime.j.e(rVar, (Function1) objU3, i0Var2);
            q qVarD = p.d(qVar, a0.b, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z2);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (rVar != null) {
                i0Var2.j0(1049583033);
                q qVarK = p.k(n2.f3607c, false, null, null, null, function0, 15);
                boolean zI3 = i0Var2.i(rVar);
                Object objU4 = i0Var2.U();
                if (zI3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.widget.discovery.card.compose.e(rVar, 2);
                    i0Var2.t0(objU4);
                }
                Function1 function2 = (Function1) objU4;
                boolean zI4 = i0Var2.i(rVar);
                Object objU5 = i0Var2.U();
                if (zI4 || objU5 == w0Var) {
                    objU5 = new in.swiggy.android.widget.discovery.card.compose.e(rVar, 3);
                    i0Var2.t0(objU5);
                }
                Function1 function3 = (Function1) objU5;
                i0Var = i0Var2;
                androidx.compose.ui.viewinterop.g.a(function2, qVarK, function3, i0Var, 0, 0);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1046800473);
            }
            i0Var.s(z2);
            i0Var.s(z3);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(nVar, z, function0, qVar, i2, 10);
        }
    }
}
