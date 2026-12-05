package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.ReferralProgressCardViewKt$ReferralProgressCardView$2$1", f = "ReferralProgressCardView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralProgressCardViewKt$ReferralProgressCardView$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f38328a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.o0 f38330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralProgressCardViewKt$ReferralProgressCardView$2$1(h1 h1Var, int i2, int i3, in.swiggy.android.composer.feature.referral.data.o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38328a = h1Var;
        this.b = i2;
        this.f38329c = i3;
        this.f38330d = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralProgressCardViewKt$ReferralProgressCardView$2$1(this.f38328a, this.b, this.f38329c, this.f38330d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralProgressCardViewKt$ReferralProgressCardView$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.f38328a.setValue(new Float(this.b / this.f38329c));
        this.f38330d.f38268h.invoke();
        return Unit.f87273a;
    }
}
