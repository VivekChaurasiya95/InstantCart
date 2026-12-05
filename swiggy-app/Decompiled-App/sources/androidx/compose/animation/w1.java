package androidx.compose.animation;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f2847a = ViewConfiguration.getScrollFriction();

    public static final androidx.compose.animation.core.u a(androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
        boolean zD = i0Var.d(dVar.l0());
        Object objU = i0Var.U();
        if (zD || objU == androidx.compose.runtime.l.f6605a) {
            objU = new androidx.compose.animation.core.u(new androidx.appcompat.app.v(dVar));
            i0Var.t0(objU);
        }
        return (androidx.compose.animation.core.u) objU;
    }
}
