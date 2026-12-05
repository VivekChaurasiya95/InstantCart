package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.discovery.usecases.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$1", f = "DiscoveryViewModel.kt", l = {2443}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$listenForCartUpdates$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42086a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$listenForCartUpdates$1$1", f = "DiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "cartUpdate", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.operations.i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42087a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f42087a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.operations.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) this.f42087a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.b;
            if (kVar.f3.isInitialized()) {
                o0 o0VarT4 = kVar.t4();
                o0VarT4.getClass();
                iVar.getClass();
                in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) o0VarT4.s2.b;
                if (sVar != null) {
                    sVar.g0(iVar);
                }
                for (in.swiggy.android.mvvm.base.a aVar : o0VarT4.f42916l) {
                    if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                        ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                    }
                }
            }
            in.swiggy.android.feature.instamart.usecase.b bVar = kVar.X;
            if (bVar == null) {
                Intrinsics.l("imLaunchUseCase");
                throw null;
            }
            if (bVar.a() || kVar.t4().w4().B.b) {
                in.swiggy.android.discovery.usecases.y yVarS4 = kVar.s4();
                if (!yVarS4.U1) {
                    yVarS4.U1 = true;
                    in.swiggy.android.discovery.overlay.a.b(yVarS4.f43016h);
                }
            }
            kVar.M5();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$listenForCartUpdates$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryViewModel$listenForCartUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$listenForCartUpdates$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42086a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            kotlinx.coroutines.flow.j0 j0VarX = ((in.swiggy.android.imCart.y) kVar.f42243e.get()).x();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(kVar, null);
            this.f42086a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarX, anonymousClass1, this) == coroutineSingletons) {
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
