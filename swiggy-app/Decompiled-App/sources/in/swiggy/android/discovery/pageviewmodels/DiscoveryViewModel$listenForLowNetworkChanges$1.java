package in.swiggy.android.discovery.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1", f = "DiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$listenForLowNetworkChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42098a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$1", f = "DiscoveryViewModel.kt", l = {1302}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42099a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f42099a;
            int i3 = 1;
            if (i2 == 0) {
                kotlin.l.b(obj);
                k kVar = this.b;
                kotlinx.coroutines.flow.g gVarC = kVar.E4().a().c();
                i iVar = new i(kVar, i3);
                this.f42099a = 1;
                if (gVarC.collect(iVar, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$2", f = "DiscoveryViewModel.kt", l = {1311}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42100a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f42100a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                k kVar = this.b;
                kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(new coil.compose.h(((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) kVar.I4().get())).f85010f, 7));
                i iVar = new i(kVar, 2);
                this.f42100a = 1;
                if (gVarI.collect(iVar, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForLowNetworkChanges$1$3", f = "DiscoveryViewModel.kt", l = {1320}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42103a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass3(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f42103a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                k kVar = this.b;
                q0 q0Var = ((in.swiggy.android.discovery.datamanager.c) kVar.N4()).A;
                i iVar = new i(kVar, 3);
                this.f42103a = 1;
                if (q0Var.collect(iVar, this) == coroutineSingletons) {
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
    public DiscoveryViewModel$listenForLowNetworkChanges$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryViewModel$listenForLowNetworkChanges$1 discoveryViewModel$listenForLowNetworkChanges$1 = new DiscoveryViewModel$listenForLowNetworkChanges$1(this.b, dVar);
        discoveryViewModel$listenForLowNetworkChanges$1.f42098a = obj;
        return discoveryViewModel$listenForLowNetworkChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$listenForLowNetworkChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f42098a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        k kVar = this.b;
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(kVar, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(kVar, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass3(kVar, null), 3);
        return Unit.f87273a;
    }
}
