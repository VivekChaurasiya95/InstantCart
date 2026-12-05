package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import in.swiggy.android.imCart.q;
import in.swiggy.android.imCart.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$listenCartUpdates$2", f = "SplitPageOverlayViewModel.kt", l = {612}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplitPageOverlayViewModel$listenCartUpdates$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55081a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f55082c;

    /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$listenCartUpdates$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$listenCartUpdates$2$1", f = "SplitPageOverlayViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/q;", "ops", "", "<anonymous>", "(Lin/swiggy/android/imCart/q;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<q, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f55083a;
        public final /* synthetic */ d0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h f55084c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d0 d0Var, h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = d0Var;
            this.f55084c = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f55084c, dVar);
            anonymousClass1.f55083a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((q) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            q qVar = (q) this.f55083a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (!n.u(this.b)) {
                return Unit.f87273a;
            }
            in.swiggy.android.discovery.interfaces.g gVar = this.f55084c.c1;
            if (gVar != null) {
                gVar.F3(qVar, "VIEW_CONTEXT_HALF_CARD");
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPageOverlayViewModel$listenCartUpdates$2(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f55082c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SplitPageOverlayViewModel$listenCartUpdates$2 splitPageOverlayViewModel$listenCartUpdates$2 = new SplitPageOverlayViewModel$listenCartUpdates$2(this.f55082c, dVar);
        splitPageOverlayViewModel$listenCartUpdates$2.b = obj;
        return splitPageOverlayViewModel$listenCartUpdates$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitPageOverlayViewModel$listenCartUpdates$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55081a;
        if (i2 == 0) {
            l.b(obj);
            h hVar = this.f55082c;
            dagger.a aVar = hVar.D;
            if (aVar == null) {
                Intrinsics.l("instamartNativeCart");
                throw null;
            }
            j0 j0VarU = ((y) aVar.get()).u();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(d0Var, hVar, null);
            this.b = null;
            this.f55081a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarU, anonymousClass1, this) == coroutineSingletons) {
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
