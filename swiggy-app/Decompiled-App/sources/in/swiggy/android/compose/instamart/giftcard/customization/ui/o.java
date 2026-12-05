package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f33311a = kotlinx.coroutines.flow.i.a(Float.valueOf(1.0f));
    public static final q0 b = kotlinx.coroutines.flow.i.a(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));

    public static final p a(androidx.compose.runtime.m mVar) {
        q0 q0Var;
        q0 q0Var2;
        q0 q0Var3;
        y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(in.swiggy.android.compose.screen.host.transition.b.b, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, mVar, 0, 7);
        in.swiggy.android.compose.screen.host.transition.a aVar = (in.swiggy.android.compose.screen.host.transition.a) y2VarCollectAsStateWithLifecycle.getValue();
        q0 q0Var4 = f33311a;
        if (aVar == null || (q0Var = aVar.f35659c) == null) {
            q0Var = q0Var4;
        }
        y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(q0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, mVar, 0, 7);
        in.swiggy.android.compose.screen.host.transition.a aVar2 = (in.swiggy.android.compose.screen.host.transition.a) y2VarCollectAsStateWithLifecycle.getValue();
        if (aVar2 == null || (q0Var2 = aVar2.f35661e) == null) {
            q0Var2 = q0Var4;
        }
        y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(q0Var2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, mVar, 0, 7);
        in.swiggy.android.compose.screen.host.transition.a aVar3 = (in.swiggy.android.compose.screen.host.transition.a) y2VarCollectAsStateWithLifecycle.getValue();
        if (aVar3 == null || (q0Var3 = aVar3.f35663g) == null) {
            q0Var3 = b;
        }
        y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(q0Var3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, mVar, 0, 7);
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(y2VarCollectAsStateWithLifecycle2) | i0Var.g(y2VarCollectAsStateWithLifecycle3) | i0Var.g(y2VarCollectAsStateWithLifecycle4);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            p pVar = new p(y2VarCollectAsStateWithLifecycle2, t.h(new in.swiggy.address.requestAddress.ui.d(y2VarCollectAsStateWithLifecycle2, 2)), t.h(new in.swiggy.address.requestAddress.ui.d(y2VarCollectAsStateWithLifecycle2, 3)), t.h(new in.swiggy.android.atlas.b(y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle2, 1)), y2VarCollectAsStateWithLifecycle3);
            i0Var.t0(pVar);
            objU = pVar;
        }
        return (p) objU;
    }
}
