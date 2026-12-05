package in.swiggy.android.discovery.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1", f = "DiscoveryWrapperFragment.kt", l = {in.swiggy.android.tejas.r.ERROR_CODE_UNPROCESSABLE_CONTENT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryWrapperFragment$initImRatingListeners$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41888a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DiscoveryWrapperFragment f41889c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$1", f = "DiscoveryWrapperFragment.kt", l = {423}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41890a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41890a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f41890a = 1;
                if (kotlinx.coroutines.n.l(3000L, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$2", f = "DiscoveryWrapperFragment.kt", l = {in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41891a;
        public final /* synthetic */ DiscoveryWrapperFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryWrapperFragment;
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
            int i2 = this.f41891a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
                kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().n;
                s sVar = new s(discoveryWrapperFragment, 0);
                this.f41891a = 1;
                if (d0Var.f87958a.collect(sVar, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$3", f = "DiscoveryWrapperFragment.kt", l = {439}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41892a;
        public final /* synthetic */ DiscoveryWrapperFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$3$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$3$1", f = "DiscoveryWrapperFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f41893a;
            public final /* synthetic */ DiscoveryWrapperFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryWrapperFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
                anonymousClass1.f41893a = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((Boolean) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Boolean bool = (Boolean) this.f41893a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                if (bool != null && bool.equals(Boolean.TRUE)) {
                    DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
                    ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().w = null;
                    in.swiggy.android.launchApi.consumers.b.i(((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3());
                    discoveryWrapperFragment.H1().j();
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryWrapperFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass3(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41892a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
                kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().p;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryWrapperFragment, null);
                this.f41892a = 1;
                if (kotlinx.coroutines.flow.i.h(d0Var, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$initImRatingListeners$1$4", f = "DiscoveryWrapperFragment.kt", l = {449}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41894a;
        public final /* synthetic */ DiscoveryWrapperFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryWrapperFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass4(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            j0 j0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41894a;
            int i3 = 1;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
                in.swiggy.android.services.c cVar = (in.swiggy.android.services.c) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).X3().f55404j.getF87262a();
                if (cVar == null || (j0Var = cVar.f64350d) == null) {
                    return Unit.f87273a;
                }
                s sVar = new s(discoveryWrapperFragment, i3);
                this.f41894a = 1;
                if (j0.l(j0Var, sVar, this) == coroutineSingletons) {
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
    public DiscoveryWrapperFragment$initImRatingListeners$1(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41889c = discoveryWrapperFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryWrapperFragment$initImRatingListeners$1 discoveryWrapperFragment$initImRatingListeners$1 = new DiscoveryWrapperFragment$initImRatingListeners$1(this.f41889c, dVar);
        discoveryWrapperFragment$initImRatingListeners$1.b = obj;
        return discoveryWrapperFragment$initImRatingListeners$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryWrapperFragment$initImRatingListeners$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41888a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
            this.b = d0Var;
            this.f41888a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        DiscoveryWrapperFragment discoveryWrapperFragment = this.f41889c;
        discoveryWrapperFragment.H1().m();
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(discoveryWrapperFragment, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass3(discoveryWrapperFragment, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass4(discoveryWrapperFragment, null), 3);
        return Unit.f87273a;
    }
}
