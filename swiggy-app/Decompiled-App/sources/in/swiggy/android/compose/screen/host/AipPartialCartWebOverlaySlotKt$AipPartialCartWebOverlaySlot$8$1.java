package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1", f = "AipPartialCartWebOverlaySlot.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.partialcart.z f33859a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f33860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f33861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1(in.swiggy.android.partialcart.z zVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.y2 y2Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33859a = zVar;
        this.b = h1Var;
        this.f33860c = y2Var;
        this.f33861d = y2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1(this.f33859a, this.b, this.f33860c, this.f33861d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (!Intrinsics.e((q7) this.b.getValue(), n7.f35304a)) {
            return Unit.f87273a;
        }
        a1 a1Var = (a1) this.f33860c.getValue();
        in.swiggy.android.partialcart.z zVar = this.f33859a;
        if (a1Var != null) {
            zVar.b(a1Var.f34618a, a1Var.b);
        }
        in.swiggy.android.partialcart.b0 b0Var = (in.swiggy.android.partialcart.b0) this.f33861d.getValue();
        if (b0Var != null) {
            zVar.j(b0Var);
        }
        return Unit.f87273a;
    }
}
