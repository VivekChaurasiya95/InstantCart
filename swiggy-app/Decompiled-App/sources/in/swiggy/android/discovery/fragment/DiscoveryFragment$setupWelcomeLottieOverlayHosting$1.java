package in.swiggy.android.discovery.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1", f = "DiscoveryFragment.kt", l = {1239}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFragment$setupWelcomeLottieOverlayHosting$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41884a;
    public final /* synthetic */ DiscoveryFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1", f = "DiscoveryFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41885a;
        public final /* synthetic */ DiscoveryFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1$1", f = "DiscoveryFragment.kt", l = {1241}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00681 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41886a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00681(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00681(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00681) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f41886a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    DiscoveryFragment discoveryFragment = this.b;
                    e0 e0Var = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4().f48577i;
                    n nVar = new n(discoveryFragment, 5);
                    this.f41886a = 1;
                    if (e0Var.f87960a.collect(nVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                androidx.work.impl.model.p.e();
                return null;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$setupWelcomeLottieOverlayHosting$1$1$2", f = "DiscoveryFragment.kt", l = {1252}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41887a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f41887a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    DiscoveryFragment discoveryFragment = this.b;
                    e0 e0Var = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4().f48580l;
                    n nVar = new n(discoveryFragment, 6);
                    this.f41887a = 1;
                    if (e0Var.f87960a.collect(nVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                androidx.work.impl.model.p.e();
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f41885a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.f41885a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            DiscoveryFragment discoveryFragment = this.b;
            kotlinx.coroutines.n.w(d0Var, null, null, new C00681(discoveryFragment, null), 3);
            kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(discoveryFragment, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFragment$setupWelcomeLottieOverlayHosting$1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = discoveryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFragment$setupWelcomeLottieOverlayHosting$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFragment$setupWelcomeLottieOverlayHosting$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41884a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            DiscoveryFragment discoveryFragment = this.b;
            LifecycleOwner viewLifecycleOwner = discoveryFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryFragment, null);
            this.f41884a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
