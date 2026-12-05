package in.swiggy.android.composer.feature.referral.ui.toing;

import androidx.compose.runtime.y2;
import in.swiggy.android.composer.feature.referral.data.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ToingReferralFlowKt$UpdateToolBarVisibility$1$1", f = "ToingReferralFlow.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ToingReferralFlowKt$UpdateToolBarVisibility$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f38624a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f38625c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingReferralFlowKt$UpdateToolBarVisibility$1$1(n0 n0Var, Function1 function1, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38624a = n0Var;
        this.b = function1;
        this.f38625c = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ToingReferralFlowKt$UpdateToolBarVisibility$1$1(this.f38624a, this.b, this.f38625c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingReferralFlowKt$UpdateToolBarVisibility$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        int i2 = t.f38711a[this.f38624a.b.ordinal()];
        boolean zBooleanValue = true;
        if (i2 == 1) {
            zBooleanValue = false;
        } else if (i2 != 2) {
            zBooleanValue = ((Boolean) this.f38625c.getValue()).booleanValue();
        }
        this.b.invoke(Boolean.valueOf(zBooleanValue));
        return Unit.f87273a;
    }
}
