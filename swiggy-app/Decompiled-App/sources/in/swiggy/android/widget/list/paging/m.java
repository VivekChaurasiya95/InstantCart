package in.swiggy.android.widget.list.paging;

import androidx.compose.foundation.k2;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.widget.compose.kit.LazyCacheWindow;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(androidx.compose.foundation.lazy.grid.y yVar, int i2, ContinuationImpl continuationImpl) {
        WidgetLazyItemsKt$awaitLaidOutAnchor$1 widgetLazyItemsKt$awaitLaidOutAnchor$1;
        if (continuationImpl instanceof WidgetLazyItemsKt$awaitLaidOutAnchor$1) {
            widgetLazyItemsKt$awaitLaidOutAnchor$1 = (WidgetLazyItemsKt$awaitLaidOutAnchor$1) continuationImpl;
            int i3 = widgetLazyItemsKt$awaitLaidOutAnchor$1.b;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                widgetLazyItemsKt$awaitLaidOutAnchor$1.b = i3 - Integer.MIN_VALUE;
            } else {
                widgetLazyItemsKt$awaitLaidOutAnchor$1 = new WidgetLazyItemsKt$awaitLaidOutAnchor$1(continuationImpl);
            }
        } else {
            widgetLazyItemsKt$awaitLaidOutAnchor$1 = new WidgetLazyItemsKt$awaitLaidOutAnchor$1(continuationImpl);
        }
        Object objH = widgetLazyItemsKt$awaitLaidOutAnchor$1.f74608a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = widgetLazyItemsKt$awaitLaidOutAnchor$1.b;
        if (i4 == 0) {
            kotlin.l.b(objH);
            WidgetLazyItemsKt$awaitLaidOutAnchor$2 widgetLazyItemsKt$awaitLaidOutAnchor$2 = new WidgetLazyItemsKt$awaitLaidOutAnchor$2(yVar, i2, null);
            widgetLazyItemsKt$awaitLaidOutAnchor$1.b = 1;
            objH = kotlinx.coroutines.f0.h(1000L, widgetLazyItemsKt$awaitLaidOutAnchor$2, widgetLazyItemsKt$awaitLaidOutAnchor$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        return Boolean.valueOf(objH != null);
    }

    public static final j b(c0 c0Var, LazyCacheWindow lazyCacheWindow, androidx.compose.foundation.lazy.grid.y yVar, Function0 function0, Map map, Function0 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.foundation.lazy.grid.y yVar2;
        Function0 function2;
        Function0 function3;
        androidx.compose.foundation.lazy.layout.l lVar;
        c0Var.getClass();
        LazyCacheWindow lazyCacheWindow2 = (i3 & 1) != 0 ? null : lazyCacheWindow;
        int i4 = i3 & 2;
        int i5 = 8;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i6 = 1;
        if (i4 == 0) {
            yVar2 = yVar;
        } else if (lazyCacheWindow2 != null) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(679865584);
            int i7 = in.swiggy.android.widget.compose.kit.l0.f69924a[lazyCacheWindow2.ordinal()];
            if (i7 == 1) {
                lVar = in.swiggy.android.widget.compose.kit.e.f69867a;
            } else if (i7 == 2) {
                lVar = in.swiggy.android.widget.compose.kit.e.b;
            } else {
                if (i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                lVar = in.swiggy.android.widget.compose.kit.e.f69868c;
            }
            androidx.compose.foundation.lazy.grid.p pVar = androidx.compose.foundation.lazy.grid.z.f3892a;
            Object[] objArr = {lVar};
            androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
            androidx.work.impl.model.e eVarZ0 = com.google.android.gms.dynamite.f.z0(new k2(4), new o1(lVar, i5));
            boolean zG = i0Var.g(lVar) | i0Var.e(0) | i0Var.e(0);
            Object objU = i0Var.U();
            if (zG || objU == w0Var) {
                objU = new androidx.activity.e(lVar, 6);
                i0Var.t0(objU);
            }
            yVar2 = (androidx.compose.foundation.lazy.grid.y) androidx.compose.runtime.saveable.k.b(objArr, eVarZ0, (Function0) objU, i0Var, 0);
            i0Var.s(false);
        } else {
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(679945781);
            androidx.compose.foundation.lazy.grid.y yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
            i0Var2.s(false);
            yVar2 = yVarA;
        }
        if ((i3 & 4) != 0) {
            androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
            Object objU2 = i0Var3.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.feature.featureFlags.v2.constants.d(i6);
                i0Var3.t0(objU2);
            }
            function2 = (Function0) objU2;
        } else {
            function2 = function0;
        }
        Map mapC = (i3 & 8) != 0 ? p0.c() : map;
        if ((i3 & 16) != 0) {
            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
            Object objU3 = i0Var4.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.instamart.item.component.l0(i5);
                i0Var4.t0(objU3);
            }
            function3 = (Function0) objU3;
        } else {
            function3 = function1;
        }
        if ((i3 & 32) != 0) {
            androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
            Object objU4 = i0Var5.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.feature.featureFlags.v2.constants.d(i6);
                i0Var5.t0(objU4);
            }
        }
        androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
        int i8 = (i2 & 896) ^ 384;
        boolean zG2 = i0Var6.g(c0Var) | ((i8 > 256 && i0Var6.g(yVar2)) || (i2 & 384) == 256);
        Object objU5 = i0Var6.U();
        if (zG2 || objU5 == w0Var) {
            objU5 = new j(c0Var, yVar2);
            i0Var6.t0(objU5);
        }
        j jVar = (j) objU5;
        y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(jVar.f74685c, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var6, 0, 7);
        boolean zG3 = i0Var6.g(y2VarCollectAsStateWithLifecycle) | ((i8 > 256 && i0Var6.g(yVar2)) || (i2 & 384) == 256) | i0Var6.i(c0Var);
        Object objU6 = i0Var6.U();
        if (zG3 || objU6 == w0Var) {
            objU6 = new WidgetLazyItemsKt$collectAsWidgetLazyItems$4$1(y2VarCollectAsStateWithLifecycle, yVar2, c0Var, null);
            i0Var6.t0(objU6);
        }
        androidx.compose.runtime.j.i(yVar2, jVar, (Function2) objU6, i0Var6);
        boolean zI = i0Var6.i(c0Var) | ((i8 > 256 && i0Var6.g(yVar2)) || (i2 & 384) == 256) | i0Var6.i(c0Var) | ((((i2 & 7168) ^ 3072) > 2048 && i0Var6.g(function2)) || (i2 & 3072) == 2048) | i0Var6.i(mapC) | ((((458752 & i2) ^ 196608) > 131072 && i0Var6.g(function3)) || (i2 & 196608) == 131072);
        Object objU7 = i0Var6.U();
        if (zI || objU7 == w0Var) {
            objU7 = new WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1(c0Var, yVar2, c0Var, function2, mapC, function3, null);
            i0Var6.t0(objU7);
        }
        androidx.compose.runtime.j.i(yVar2, jVar, (Function2) objU7, i0Var6);
        return jVar;
    }
}
