package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t {
    public static final void a(final y yVar, List list, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        String str;
        Object instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1;
        int i3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1118750378);
        int i4 = (i0Var2.i(yVar) ? 4 : 2) | i2 | (i0Var2.i(list) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            final Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU);
            }
            final d0 d0Var = (d0) objU;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(yVar.s, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            String str2 = yVar.o;
            MapBuilder mapBuilder = yVar.p;
            in.swiggy.android.compose.instamart.print.viewmodel.v vVar = (in.swiggy.android.compose.instamart.print.viewmodel.v) y2VarCollectAsStateWithLifecycle.getValue();
            if (Intrinsics.e(vVar, in.swiggy.android.compose.instamart.print.viewmodel.o.f33706a)) {
                str = "idle";
            } else if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.p) {
                str = ((in.swiggy.android.compose.instamart.print.viewmodel.p) vVar).b ? "validating" : "uploading";
            } else if (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.t) {
                str = "success";
            } else if (Intrinsics.e(vVar, in.swiggy.android.compose.instamart.print.viewmodel.m.f33705a)) {
                str = "cancelled";
            } else {
                if (!(vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.n) && !(vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.u) && !(vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.l) && !(vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.s)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = "error";
            }
            in.swiggy.android.perfmetrics.i.a(str2, mapBuilder, str, "idle", null, i0Var2, 3072, 16);
            i0Var = i0Var2;
            androidx.activity.result.contract.k kVar = new androidx.activity.result.contract.k(2);
            boolean zI = i0Var.i(yVar) | i0Var.i(d0Var) | i0Var.i(context);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new Function1() { // from class: in.swiggy.android.compose.instamart.print.composable.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Intent intent;
                        ActivityResult activityResult = (ActivityResult) obj;
                        activityResult.getClass();
                        int i5 = activityResult.f189a;
                        y yVar2 = yVar;
                        if (i5 != -1 || (intent = activityResult.b) == null) {
                            yVar2.d4();
                        } else {
                            kotlinx.coroutines.n.w(d0Var, null, null, new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1(yVar2, context, intent, null), 3);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU2);
            }
            androidx.activity.compose.r rVarA = com.google.common.util.concurrent.c.A(kVar, (Function1) objU2, i0Var, 0);
            boolean zI2 = i0Var.i(list) | i0Var.i(context) | i0Var.i(yVar) | i0Var.i(rVarA);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                i3 = 1;
                instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1 = new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1(list, yVar, rVarA, context, null);
                i0Var.t0(instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1);
            } else {
                instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1 = objU3;
                i3 = 1;
            }
            androidx.compose.runtime.j.g(i0Var, list, (Function2) instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1);
            boolean zI3 = i0Var.i(rVarA) | i0Var.i(yVar);
            Object objU4 = i0Var.U();
            if (zI3 || objU4 == w0Var) {
                objU4 = new o(rVarA, yVar, i3);
                i0Var.t0(objU4);
            }
            in.swiggy.android.compose.instamart.print.composable.common.l.b(yVar, (Function0) objU4, i0Var, i4 & 14);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(yVar, list, i2, 2);
        }
    }

    public static final void b(y yVar, List list, androidx.compose.runtime.m mVar, int i2) {
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2060697217);
        int i3 = (i0Var.i(yVar) ? 4 : 2) | i2 | (i0Var.i(list) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, AppType.Instamart, null, 29), androidx.compose.runtime.internal.g.d(-189466262, new r(yVar, list), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(yVar, list, i2, 1);
        }
    }
}
