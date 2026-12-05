package androidx.lifecycle.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\r\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0010\u001aI\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"T", "Lkotlinx/coroutines/flow/p0;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "Lkotlin/coroutines/CoroutineContext;", LogCategory.CONTEXT, "Landroidx/compose/runtime/y2;", "collectAsStateWithLifecycle", "(Lkotlinx/coroutines/flow/p0;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/m;II)Landroidx/compose/runtime/y2;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "(Lkotlinx/coroutines/flow/p0;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/m;II)Landroidx/compose/runtime/y2;", "Lkotlinx/coroutines/flow/g;", "initialValue", "(Lkotlinx/coroutines/flow/g;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/m;II)Landroidx/compose/runtime/y2;", "(Lkotlinx/coroutines/flow/g;Ljava/lang/Object;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/m;II)Landroidx/compose/runtime/y2;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowExtKt {
    @NotNull
    public static final <T> y2 collectAsStateWithLifecycle(@NotNull kotlinx.coroutines.flow.g<? extends T> gVar, T t, @NotNull Lifecycle lifecycle, Lifecycle.State state, CoroutineContext coroutineContext, m mVar, int i2, int i3) {
        if ((i3 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i3 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        Object[] objArr = {gVar, lifecycle, state2, coroutineContext2};
        i0 i0Var = (i0) mVar;
        boolean zI = i0Var.i(lifecycle) | ((((i2 & 7168) ^ 3072) > 2048 && i0Var.e(state2.ordinal())) || (i2 & 3072) == 2048) | i0Var.i(coroutineContext2) | i0Var.i(gVar);
        Object objU = i0Var.U();
        if (zI || objU == l.f6605a) {
            FlowExtKt$collectAsStateWithLifecycle$1$1 flowExtKt$collectAsStateWithLifecycle$1$1 = new FlowExtKt$collectAsStateWithLifecycle$1$1(lifecycle, state2, coroutineContext2, gVar, null);
            i0Var.t0(flowExtKt$collectAsStateWithLifecycle$1$1);
            objU = flowExtKt$collectAsStateWithLifecycle$1$1;
        }
        return t.t(t, objArr, (Function2) objU, i0Var);
    }

    @NotNull
    public static final <T> y2 collectAsStateWithLifecycle(@NotNull p0 p0Var, @NotNull Lifecycle lifecycle, Lifecycle.State state, CoroutineContext coroutineContext, m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i3 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        int i4 = i2 << 3;
        return collectAsStateWithLifecycle(p0Var, p0Var.getValue(), lifecycle, state2, coroutineContext2, mVar, (i2 & 14) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
    }

    @NotNull
    public static final <T> y2 collectAsStateWithLifecycle(@NotNull kotlinx.coroutines.flow.g<? extends T> gVar, T t, LifecycleOwner lifecycleOwner, Lifecycle.State state, CoroutineContext coroutineContext, m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            lifecycleOwner = (LifecycleOwner) ((i0) mVar).k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        if ((i3 & 4) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i3 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        return collectAsStateWithLifecycle(gVar, t, lifecycleOwner.getLifecycle(), state2, coroutineContext, mVar, (i2 & 14) | (((i2 >> 3) & 8) << 3) | (i2 & 112) | (i2 & 7168) | (57344 & i2), 0);
    }

    @NotNull
    public static final <T> y2 collectAsStateWithLifecycle(@NotNull p0 p0Var, LifecycleOwner lifecycleOwner, Lifecycle.State state, CoroutineContext coroutineContext, m mVar, int i2, int i3) {
        if ((i3 & 1) != 0) {
            lifecycleOwner = (LifecycleOwner) ((i0) mVar).k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        if ((i3 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle.State state2 = state;
        if ((i3 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        int i4 = i2 << 3;
        return collectAsStateWithLifecycle(p0Var, p0Var.getValue(), lifecycleOwner.getLifecycle(), state2, coroutineContext, mVar, (i2 & 14) | (i4 & 7168) | (i4 & 57344), 0);
    }
}
