package in.swiggy.android.food.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.food.pageviewmodels.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.fragment.FoodDiscoveryFragment$subscribeToVegToggleStatus$1", f = "FoodDiscoveryFragment.kt", l = {614}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragment$subscribeToVegToggleStatus$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50821a;
    public final /* synthetic */ FoodDiscoveryFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.food.fragment.FoodDiscoveryFragment$subscribeToVegToggleStatus$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.fragment.FoodDiscoveryFragment$subscribeToVegToggleStatus$1$1", f = "FoodDiscoveryFragment.kt", l = {615}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50822a;
        public final /* synthetic */ FoodDiscoveryFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.food.fragment.FoodDiscoveryFragment$subscribeToVegToggleStatus$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.fragment.FoodDiscoveryFragment$subscribeToVegToggleStatus$1$1$1", f = "FoodDiscoveryFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/vegmode/g;", "state", "", "<anonymous>", "(Lin/swiggy/android/vegmode/g;)V"}, k = 3, mv = {2, 2, 0})
        final class C00741 extends SuspendLambda implements Function2<in.swiggy.android.vegmode.g, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f50823a;
            public final /* synthetic */ FoodDiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00741(FoodDiscoveryFragment foodDiscoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = foodDiscoveryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00741 c00741 = new C00741(this.b, dVar);
                c00741.f50823a = obj;
                return c00741;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00741) create((in.swiggy.android.vegmode.g) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.android.vegmode.g gVar = (in.swiggy.android.vegmode.g) this.f50823a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                if (Intrinsics.e(gVar, in.swiggy.android.vegmode.f.f68137a)) {
                    ((y) this.b.u1()).G5();
                    q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
                    in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FoodDiscoveryFragment foodDiscoveryFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = foodDiscoveryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f50822a;
            if (i2 == 0) {
                l.b(obj);
                e0 e0Var = in.swiggy.android.vegmode.e.f68135d;
                C00741 c00741 = new C00741(this.b, null);
                this.f50822a = 1;
                if (i.h(e0Var, c00741, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragment$subscribeToVegToggleStatus$1(FoodDiscoveryFragment foodDiscoveryFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = foodDiscoveryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragment$subscribeToVegToggleStatus$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragment$subscribeToVegToggleStatus$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50821a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            FoodDiscoveryFragment foodDiscoveryFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(foodDiscoveryFragment, null);
            this.f50821a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(foodDiscoveryFragment, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
