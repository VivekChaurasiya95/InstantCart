package org.jetbrains.compose.resources;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.vector.m0;
import androidx.compose.ui.platform.i1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.x;
import kotlinx.datetime.v;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f90130a = LazyKt.lazy(new v(18));
    public static final Lazy b = LazyKt.lazy(new v(19));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f90131c = LazyKt.lazy(new v(20));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.v2.compose.factory.j f90132d = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(27);

    public static final Object a(String str, String str2, b bVar, Function1 function1, SuspendLambda suspendLambda) {
        ImageResourcesKt$loadImage$2 imageResourcesKt$loadImage$2 = new ImageResourcesKt$loadImage$2(function1, bVar, str, null);
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = f90132d;
        jVar.getClass();
        return kotlinx.coroutines.n.k(new AsyncCache$getOrLoad$2(jVar, str2, imageResourcesKt$loadImage$2, null), suspendLambda);
    }

    public static final androidx.compose.ui.graphics.painter.c b(d dVar, androidx.compose.runtime.m mVar) {
        androidx.compose.ui.graphics.painter.c aVar;
        dVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1508925367);
        z2 z2Var = n.b;
        ((m) i0Var.k(z2Var)).getClass();
        l lVarA = m.a(i0Var);
        boolean zG = i0Var.g(dVar) | i0Var.g(lVarA);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            objU = n.a(dVar, lVarA).b;
            i0Var.t0(objU);
        }
        String str = (String) objU;
        if (x.p(str, ".xml", true)) {
            i0Var.j0(-1267601485);
            z2 z2Var2 = p.f90141a;
            z2Var2.getClass();
            a.a(i0Var, 0);
            b bVar = (b) i0Var.k(z2Var2);
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new v(22);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            boolean zG2 = i0Var.g(dVar) | i0Var.i(bVar) | i0Var.g(dVar2);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new ImageResourcesKt$vectorResource$imageVector$3$1(dVar, bVar, dVar2, null);
                i0Var.t0(objU3);
            }
            aVar = m0.f((androidx.compose.ui.graphics.vector.f) q.a(dVar, bVar, dVar2, function0, (Function2) objU3, i0Var).getValue(), i0Var);
            i0Var.s(false);
        } else if (x.p(str, ".svg", true)) {
            i0Var.j0(-1267490226);
            z2 z2Var3 = p.f90141a;
            z2Var3.getClass();
            a.a(i0Var, 0);
            b bVar2 = (b) i0Var.k(z2Var3);
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new v(21);
                i0Var.t0(objU4);
            }
            Function0 function1 = (Function0) objU4;
            boolean zG3 = i0Var.g(dVar) | i0Var.i(bVar2) | i0Var.g(dVar3);
            Object objU5 = i0Var.U();
            if (zG3 || objU5 == w0Var) {
                objU5 = new ImageResourcesKt$svgPainter$svgPainter$3$1(dVar, bVar2, dVar3, null);
                i0Var.t0(objU5);
            }
            aVar = (androidx.compose.ui.graphics.painter.c) q.a(dVar, bVar2, dVar3, function1, (Function2) objU5, i0Var).getValue();
            i0Var.s(false);
        } else {
            i0Var.j0(-1267441060);
            z2 z2Var4 = p.f90141a;
            z2Var4.getClass();
            a.a(i0Var, 0);
            b bVar3 = (b) i0Var.k(z2Var4);
            ((m) i0Var.k(z2Var)).getClass();
            l lVarA2 = m.a(i0Var);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new v(17);
                i0Var.t0(objU6);
            }
            Function0 function2 = (Function0) objU6;
            boolean zG4 = i0Var.g(dVar) | i0Var.g(lVarA2) | i0Var.i(bVar3);
            Object objU7 = i0Var.U();
            if (zG4 || objU7 == w0Var) {
                objU7 = new ImageResourcesKt$imageResource$imageBitmap$3$1(dVar, lVarA2, bVar3, null);
                i0Var.t0(objU7);
            }
            aVar = new androidx.compose.ui.graphics.painter.a((androidx.compose.ui.graphics.i) q.a(dVar, bVar3, lVarA2, function2, (Function2) objU7, i0Var).getValue());
            i0Var.s(false);
        }
        i0Var.s(false);
        return aVar;
    }
}
