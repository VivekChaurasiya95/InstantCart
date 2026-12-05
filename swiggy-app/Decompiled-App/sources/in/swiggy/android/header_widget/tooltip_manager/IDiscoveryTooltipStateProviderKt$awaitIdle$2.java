package in.swiggy.android.header_widget.tooltip_manager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.tooltip_manager.IDiscoveryTooltipStateProviderKt$awaitIdle$2", f = "IDiscoveryTooltipStateProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lin/swiggy/android/header_widget/tooltip_manager/DiscoveryTooltipState;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IDiscoveryTooltipStateProviderKt$awaitIdle$2 extends SuspendLambda implements Function2<DiscoveryTooltipState, d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51820a;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        IDiscoveryTooltipStateProviderKt$awaitIdle$2 iDiscoveryTooltipStateProviderKt$awaitIdle$2 = new IDiscoveryTooltipStateProviderKt$awaitIdle$2(2, dVar);
        iDiscoveryTooltipStateProviderKt$awaitIdle$2.f51820a = obj;
        return iDiscoveryTooltipStateProviderKt$awaitIdle$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IDiscoveryTooltipStateProviderKt$awaitIdle$2) create((DiscoveryTooltipState) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DiscoveryTooltipState discoveryTooltipState = (DiscoveryTooltipState) this.f51820a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return Boolean.valueOf(discoveryTooltipState == DiscoveryTooltipState.IDLE);
    }
}
