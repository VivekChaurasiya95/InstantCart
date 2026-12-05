package in.swiggy.android.nux.loginsignup.giftreveal.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import defpackage.e;
import in.swiggy.android.nux.loginsignup.giftreveal.navigation.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment$registerForObservable$1", f = "GiftIntrigueFragment.kt", l = {129}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftIntrigueFragment$registerForObservable$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60666a;
    public final /* synthetic */ GiftIntrigueFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment$registerForObservable$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment$registerForObservable$1$1", f = "GiftIntrigueFragment.kt", l = {130}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60667a;
        public final /* synthetic */ GiftIntrigueFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment$registerForObservable$1$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment$registerForObservable$1$1$1", f = "GiftIntrigueFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/nux/loginsignup/giftreveal/navigation/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/nux/loginsignup/giftreveal/navigation/f;)V"}, k = 3, mv = {2, 2, 0})
        final class C01001 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f60668a;
            public final /* synthetic */ GiftIntrigueFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01001(GiftIntrigueFragment giftIntrigueFragment, d dVar) {
                super(2, dVar);
                this.b = giftIntrigueFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                C01001 c01001 = new C01001(this.b, dVar);
                c01001.f60668a = obj;
                return c01001;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01001) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                f fVar = (f) this.f60668a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                if (Intrinsics.e(fVar, in.swiggy.android.nux.loginsignup.giftreveal.navigation.d.f60676a)) {
                    int i2 = GiftIntrigueFragment.A1;
                    this.b.A1();
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GiftIntrigueFragment giftIntrigueFragment, d dVar) {
            super(2, dVar);
            this.b = giftIntrigueFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f60667a;
            if (i2 == 0) {
                l.b(obj);
                GiftIntrigueFragment giftIntrigueFragment = this.b;
                kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) giftIntrigueFragment.u1()).E;
                C01001 c01001 = new C01001(giftIntrigueFragment, null);
                this.f60667a = 1;
                if (i.h(d0Var, c01001, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftIntrigueFragment$registerForObservable$1(GiftIntrigueFragment giftIntrigueFragment, d dVar) {
        super(2, dVar);
        this.b = giftIntrigueFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new GiftIntrigueFragment$registerForObservable$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftIntrigueFragment$registerForObservable$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60666a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            GiftIntrigueFragment giftIntrigueFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(giftIntrigueFragment, null);
            this.f60666a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(giftIntrigueFragment, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
