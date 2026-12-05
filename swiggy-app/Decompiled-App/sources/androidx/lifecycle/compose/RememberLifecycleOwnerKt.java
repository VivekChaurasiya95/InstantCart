package androidx.lifecycle.compose;

import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/Lifecycle$State;", "maxLifecycle", "Landroidx/lifecycle/LifecycleOwner;", "parent", "rememberLifecycleOwner", "(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/LifecycleOwner;Landroidx/compose/runtime/m;II)Landroidx/lifecycle/LifecycleOwner;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RememberLifecycleOwnerKt {
    @NotNull
    public static final LifecycleOwner rememberLifecycleOwner(Lifecycle.State state, final LifecycleOwner lifecycleOwner, m mVar, int i2, int i3) {
        if ((i3 & 1) != 0) {
            state = Lifecycle.State.RESUMED;
        }
        if ((i3 & 2) != 0) {
            lifecycleOwner = (LifecycleOwner) ((i0) mVar).k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(lifecycleOwner);
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (zG || objU == w0Var) {
            objU = new ComposeLifecycleOwner();
            i0Var.t0(objU);
        }
        final ComposeLifecycleOwner composeLifecycleOwner = (ComposeLifecycleOwner) objU;
        boolean zI = i0Var.i(composeLifecycleOwner) | i0Var.i(lifecycleOwner);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new Function1() { // from class: androidx.lifecycle.compose.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RememberLifecycleOwnerKt.rememberLifecycleOwner$lambda$1$0(lifecycleOwner, composeLifecycleOwner, (d0) obj);
                }
            };
            i0Var.t0(objU2);
        }
        j.d(composeLifecycleOwner, lifecycleOwner, (Function1) objU2, i0Var);
        boolean zI2 = i0Var.i(composeLifecycleOwner) | ((((i2 & 14) ^ 6) > 4 && i0Var.e(state.ordinal())) || (i2 & 6) == 4);
        Object objU3 = i0Var.U();
        if (zI2 || objU3 == w0Var) {
            objU3 = new RememberLifecycleOwnerKt$rememberLifecycleOwner$2$1(composeLifecycleOwner, state, null);
            i0Var.t0(objU3);
        }
        j.i(composeLifecycleOwner, state, (Function2) objU3, i0Var);
        return composeLifecycleOwner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 rememberLifecycleOwner$lambda$1$0(final LifecycleOwner lifecycleOwner, final ComposeLifecycleOwner composeLifecycleOwner, d0 d0Var) {
        Lifecycle lifecycle;
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.lifecycle.compose.g
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                composeLifecycleOwner.handleLifecycleEvent(event);
            }
        };
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(lifecycleEventObserver);
        }
        if (lifecycleOwner == null) {
            composeLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        return new c0() { // from class: androidx.lifecycle.compose.RememberLifecycleOwnerKt$rememberLifecycleOwner$lambda$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.c0
            public void dispose() {
                Lifecycle lifecycle2;
                LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                if (lifecycleOwner2 != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle2.removeObserver(lifecycleEventObserver);
                }
                composeLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
        };
    }
}
