package org.jetbrains.compose.resources;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {
    public static final h1 a(d dVar, b bVar, Object obj, Function0 function0, Function2 function2, androidx.compose.runtime.m mVar) {
        dVar.getClass();
        bVar.getClass();
        obj.getClass();
        function0.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        ((m) i0Var.k(n.b)).getClass();
        l lVarA = m.a(i0Var);
        boolean zG = i0Var.g(dVar) | i0Var.g(bVar) | i0Var.g(obj) | i0Var.g(lVarA);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = t.p(kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new ResourceState_blockingKt$rememberResourceState$3$1(function2, lVarA, null)));
            i0Var.t0(objU);
        }
        return (h1) objU;
    }
}
