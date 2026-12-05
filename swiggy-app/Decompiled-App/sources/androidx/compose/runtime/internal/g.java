package androidx.compose.runtime.internal;

import androidx.compose.runtime.i0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6574a = new Object();
    public static final StackTraceElement[] b = new StackTraceElement[0];

    public static final int a(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final f b(androidx.compose.runtime.m mVar, int i2, Lambda lambda) {
        f fVar;
        i0 i0Var = (i0) mVar;
        i0Var.g0(Integer.rotateLeft(i2, 1), f6574a);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            fVar = new f(lambda, true, i2);
            i0Var.t0(fVar);
        } else {
            objU.getClass();
            fVar = (f) objU;
            fVar.l(lambda);
        }
        i0Var.s(false);
        return fVar;
    }

    public static final long c() {
        return Thread.currentThread().getId();
    }

    public static final f d(int i2, kotlin.f fVar, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new f(fVar, true, i2);
            i0Var.t0(objU);
        }
        f fVar2 = (f) objU;
        fVar2.l(fVar);
        return fVar2;
    }
}
