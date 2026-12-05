package in.swiggy.android.discovery.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$initImRatingListeners$1", f = "DiscoveryFragment.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFragment$initImRatingListeners$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41864a;
    public final /* synthetic */ DiscoveryFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$initImRatingListeners$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$initImRatingListeners$1$1", f = "DiscoveryFragment.kt", l = {1617}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41865a;
        public final /* synthetic */ DiscoveryFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryFragment;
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
            int i2 = this.f41865a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryFragment discoveryFragment = this.b;
                in.swiggy.android.launchApi.consumers.b bVar = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x1;
                if (bVar == null) {
                    Intrinsics.l("feedbackViewmodel");
                    throw null;
                }
                kotlinx.coroutines.flow.d0 d0Var = bVar.r;
                n nVar = new n(discoveryFragment, 0);
                this.f41865a = 1;
                if (d0Var.f87958a.collect(nVar, this) == coroutineSingletons) {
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
    public DiscoveryFragment$initImRatingListeners$1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = discoveryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryFragment$initImRatingListeners$1 discoveryFragment$initImRatingListeners$1 = new DiscoveryFragment$initImRatingListeners$1(this.b, dVar);
        discoveryFragment$initImRatingListeners$1.f41864a = obj;
        return discoveryFragment$initImRatingListeners$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFragment$initImRatingListeners$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f41864a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(this.b, null), 3);
        return Unit.f87273a;
    }
}
