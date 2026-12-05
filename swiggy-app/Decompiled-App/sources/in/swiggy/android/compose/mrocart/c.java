package in.swiggy.android.compose.mrocart;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final void a(x xVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        xVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1781114217);
        int i3 = (i0Var.i(xVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(xVar.f33828m, (LifecycleOwner) null, Lifecycle.State.RESUMED, (CoroutineContext) null, i0Var, 384, 5);
            in.swiggy.dls.componentkit.basecrouton.models.i iVar = ((t) y2VarCollectAsStateWithLifecycle.getValue()).b;
            if (iVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b(xVar, i2, 0);
                    return;
                }
                return;
            }
            if (!((t) y2VarCollectAsStateWithLifecycle.getValue()).f33806a || ((t) y2VarCollectAsStateWithLifecycle.getValue()).f33808d) {
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new b(xVar, i2, 1);
                    return;
                }
                return;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)) | i0Var.g(context) | i0Var.h(((t) y2VarCollectAsStateWithLifecycle.getValue()).f33811g);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = null;
                if (!com.facebook.appevents.c.E(context)) {
                    Drawable drawable = context.getDrawable(((t) y2VarCollectAsStateWithLifecycle.getValue()).f33811g ? in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg_dark : in.swiggy.dls.componentkit.f.dls_ck_crouton_container_bg);
                    if (drawable != null) {
                        objU = drawable.mutate();
                    }
                }
                i0Var.t0(objU);
            }
            com.facebook.appevents.internal.e.e(((t) y2VarCollectAsStateWithLifecycle.getValue()).f33810f, androidx.compose.runtime.internal.g.d(296300692, new in.swiggy.android.accounts.components.ui.header.s((Drawable) objU, iVar), i0Var), i0Var, 48);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            y1VarW3.f6839d = new in.swiggy.android.accounts.components.ui.header.s(xVar, qVar, i2, 23);
        }
    }
}
