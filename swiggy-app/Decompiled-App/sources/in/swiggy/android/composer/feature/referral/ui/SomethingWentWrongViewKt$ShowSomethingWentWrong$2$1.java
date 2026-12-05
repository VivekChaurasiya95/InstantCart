package in.swiggy.android.composer.feature.referral.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1", f = "SomethingWentWrongView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.l f38356a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1(in.swiggy.android.composer.feature.referral.data.l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38356a = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1(this.f38356a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.f38356a.f38248d.invoke();
        return Unit.f87273a;
    }
}
