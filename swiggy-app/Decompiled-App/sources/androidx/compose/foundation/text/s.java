package androidx.compose.foundation.text;

import android.os.Build;
import androidx.compose.runtime.z2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f5033a = new z2(new defpackage.h(3));
    public static Boolean b;

    public static final void a(androidx.compose.ui.text.h hVar, androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.text.font.h hVar2, List list, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Executor executor = (Executor) i0Var.k(f5033a);
        if (executor == null || !b(hVar.b.length())) {
            i0Var.j0(-517090505);
            i0Var.s(false);
        } else {
            i0Var.j0(-518737659);
            try {
                executor.execute(new androidx.camera.core.processing.concurrent.f(b1Var, (LayoutDirection) i0Var.k(androidx.compose.ui.platform.i1.n), list, hVar, (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h), hVar2, 1));
            } catch (RejectedExecutionException unused) {
            }
            i0Var.s(false);
        }
    }

    public static final boolean b(int i2) {
        if (Build.VERSION.SDK_INT >= 28 && i2 >= 8 && i2 < 1000) {
            if (b == null) {
                b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = b;
            bool.getClass();
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
