package in.swiggy.android.composer.feature.referral.ui;

import in.swiggy.android.composer.feature.referral.data.a1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1", f = "SecondaryLinkBtnWidget.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f38355a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1(a1 a1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38355a = a1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1(this.f38355a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        a1 a1Var = this.f38355a;
        String str = a1Var != null ? a1Var.f38143i : null;
        if (Intrinsics.e(str, "ContactAccess")) {
            a1Var.f38139e.invoke();
        } else if (Intrinsics.e(str, "ReferralLink")) {
            a1Var.f38141g.invoke();
        }
        return Unit.f87273a;
    }
}
