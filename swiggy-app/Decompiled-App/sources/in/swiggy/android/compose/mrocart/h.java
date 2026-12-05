package in.swiggy.android.compose.mrocart;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final void a(x xVar, androidx.compose.runtime.m mVar, int i2) {
        xVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1109119420);
        int i3 = (i0Var.i(xVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zI = i0Var.i(lifecycleOwner) | i0Var.i(xVar) | i0Var.i(context);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new MroCartDialogHostKt$MroCartDialogHost$1$1(lifecycleOwner, xVar, context, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.h(xVar, context, lifecycleOwner, (Function2) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(xVar, i2, 2);
        }
    }

    public static final AppCompatActivity b(Context context) {
        context.getClass();
        while (!(context instanceof AppCompatActivity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            context.getClass();
        }
        return (AppCompatActivity) context;
    }
}
