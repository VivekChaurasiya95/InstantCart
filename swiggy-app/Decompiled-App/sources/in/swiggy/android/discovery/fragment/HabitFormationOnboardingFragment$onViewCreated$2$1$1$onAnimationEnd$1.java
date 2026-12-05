package in.swiggy.android.discovery.fragment;

import in.swiggy.android.commonapp.databinding.p5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1", f = "HabitFormationOnboardingFragment.kt", l = {115}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41903a;
    public final /* synthetic */ p5 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HabitFormationOnboardingFragment f41904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f41905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1(p5 p5Var, HabitFormationOnboardingFragment habitFormationOnboardingFragment, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p5Var;
        this.f41904c = habitFormationOnboardingFragment;
        this.f41905d = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1(this.b, this.f41904c, this.f41905d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41903a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b.x.k();
            this.f41903a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        HabitFormationOnboardingFragment.u1(this.f41904c, this.f41905d);
        return Unit.f87273a;
    }
}
