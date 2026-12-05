package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.w1 f5454a = new androidx.compose.animation.core.w1(256, (androidx.compose.animation.core.w) null, 6);

    public static final c1 a(DrawerValue drawerValue, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        int i2 = 1;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new u(i2);
            i0Var.t0(objU);
        }
        Function1 function1 = (Function1) objU;
        int i3 = 0;
        Object[] objArr = new Object[0];
        androidx.work.impl.model.e eVar = new androidx.work.impl.model.e(i2, new e0(6), new androidx.compose.animation.core.d1(3, function1));
        boolean zG = ((androidx.compose.runtime.i0) mVar).g(function1);
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        Object objU2 = i0Var2.U();
        if (zG || objU2 == w0Var) {
            objU2 = new a1(i3, drawerValue, function1);
            i0Var2.t0(objU2);
        }
        return (c1) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU2, i0Var2, 0);
    }
}
