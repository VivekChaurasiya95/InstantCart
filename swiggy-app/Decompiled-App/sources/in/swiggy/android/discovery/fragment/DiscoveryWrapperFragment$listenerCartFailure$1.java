package in.swiggy.android.discovery.fragment;

import in.swiggy.android.discovery.usecases.c1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$listenerCartFailure$1", f = "DiscoveryWrapperFragment.kt", l = {485}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryWrapperFragment$listenerCartFailure$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41895a;
    public final /* synthetic */ DiscoveryWrapperFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$listenerCartFailure$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$listenerCartFailure$1$1", f = "DiscoveryWrapperFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/commons/utils/l;", "", "it", "", "<anonymous>", "(Lin/swiggy/android/commons/utils/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.commons.utils.l, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41896a;
        public final /* synthetic */ DiscoveryWrapperFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = discoveryWrapperFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f41896a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.commons.utils.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) this.f41896a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            Boolean bool = (Boolean) lVar.a();
            DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
            if (discoveryWrapperFragment.L1()) {
                if (Intrinsics.e(bool, Boolean.TRUE)) {
                    DiscoveryWrapperFragment.A1(discoveryWrapperFragment);
                }
                u1 u1Var = ((c1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42255e.b).f42798d;
                if (u1Var != null) {
                    u1Var.e(null);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryWrapperFragment$listenerCartFailure$1(DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = discoveryWrapperFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryWrapperFragment$listenerCartFailure$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryWrapperFragment$listenerCartFailure$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41895a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            DiscoveryWrapperFragment discoveryWrapperFragment = this.b;
            j0 j0Var = ((c1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42255e.b).f42797c;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryWrapperFragment, null);
            this.f41895a = 1;
            if (kotlinx.coroutines.flow.i.h(j0Var, anonymousClass1, this) == coroutineSingletons) {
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
