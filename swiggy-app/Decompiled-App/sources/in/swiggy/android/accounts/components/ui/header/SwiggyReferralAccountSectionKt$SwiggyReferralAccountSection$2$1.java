package in.swiggy.android.accounts.components.ui.header;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.components.ui.header.SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1", f = "SwiggyReferralAccountSection.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.data.header.t f29431a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1(in.swiggy.android.accounts.components.data.header.t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29431a = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1(this.f29431a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.f29431a.f29392f.invoke();
        return Unit.f87273a;
    }
}
