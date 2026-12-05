package in.swiggy.address.v5.ui;

import android.content.Context;
import androidx.compose.animation.core.j0;
import androidx.compose.animation.core.w1;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.e0;
import androidx.compose.material.f0;
import androidx.compose.material.g2;
import androidx.compose.material.t1;
import androidx.compose.material.u;
import androidx.compose.material.x0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void a(y2 y2Var, final in.swiggy.address.v5.actionHandler.a aVar, in.swiggy.address.v5.actionHandler.b bVar, in.swiggy.address.ui.addAddress.b bVar2, y2 y2Var2, y2 y2Var3, y2 y2Var4, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        y2Var.getClass();
        aVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        y2Var2.getClass();
        y2Var3.getClass();
        y2Var4.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1787058305);
        int i3 = i2 | (i0Var.g(y2Var) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | (i0Var.i(bVar) ? 256 : 128) | (i0Var.g(bVar2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(y2Var2) ? 16384 : 8192) | (i0Var.g(y2Var3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(y2Var4) ? 1048576 : 524288) | (i0Var.i(function1) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            final d0 d0Var = (d0) objU;
            in.swiggy.address.v5.ui.permissionCard.d dVar = (in.swiggy.address.v5.ui.permissionCard.d) y2Var2.getValue();
            ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new com.mixpanel.android.sessionreplay.models.a(20);
                i0Var.t0(objU2);
            }
            Function1 function2 = (Function1) objU2;
            w1 w1Var = t1.f5983a;
            if ((10 & 4) != 0) {
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new u(2);
                    i0Var.t0(objU3);
                }
                function2 = (Function1) objU3;
            }
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            i0Var.g0(-1222944377, modalBottomSheetValue);
            Object[] objArr = {modalBottomSheetValue, w1Var, false, function2, dVar2};
            androidx.work.impl.model.e eVar = new androidx.work.impl.model.e(1, new e0(7), new x0(dVar2, function2, w1Var, 1));
            boolean zG = i0Var.g(dVar2) | ((((390 & 896) ^ 384) > 256 && i0Var.g(function2)) || (390 & 384) == 256) | i0Var.i(w1Var) | i0Var.h(false);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new j0(modalBottomSheetValue, dVar2, function2, w1Var, 1);
                i0Var.t0(objU4);
            }
            g2 g2Var = (g2) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU4, i0Var, 0);
            i0Var.s(false);
            boolean zG2 = i0Var.g(dVar) | i0Var.i(g2Var);
            Object objU5 = i0Var.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = new AddressFlowKt$AddressFlow$2$1(dVar, g2Var, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var, dVar, (Function2) objU5);
            boolean zI = i0Var.i(d0Var) | i0Var.i(aVar) | i0Var.i(context);
            Object objU6 = i0Var.U();
            if (zI || objU6 == w0Var) {
                objU6 = new Function2() { // from class: in.swiggy.address.v5.ui.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Lifecycle.Event event = (Lifecycle.Event) obj2;
                        ((LifecycleOwner) obj).getClass();
                        event.getClass();
                        if (event == Lifecycle.Event.ON_RESUME) {
                            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.internal.m.f88127a, null, new AddressFlowKt$AddressFlow$3$1$1(aVar, context, null), 2);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU6);
            }
            in.swiggy.address.v5.utils.e.a(null, (Function2) objU6, i0Var, 0);
            long j2 = a0.f7014j;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            f0.j(androidx.compose.runtime.internal.g.d(1980907693, new androidx.compose.foundation.contextmenu.i(5, bVar, dVar), i0Var), null, g2Var, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 0L, wVar.X0(), androidx.compose.runtime.internal.g.d(-949019738, new b(dVar, y2Var, y2Var4, aVar, bVar2, function1, bVar, y2Var3), i0Var), i0Var, 806882822);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(y2Var, aVar, bVar, bVar2, y2Var2, y2Var3, y2Var4, function1, i2);
        }
    }
}
