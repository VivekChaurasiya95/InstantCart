package in.swiggy.android.track.v4.viewmodels.crosssell;

import defpackage.e;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q1;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2", f = "TrackCrossSellCartCroutonHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
final class TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2 extends SuspendLambda implements Function2<d0, d<? super g1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67470a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f67471c;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.crosssell.TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2$1", f = "TrackCrossSellCartCroutonHandler.kt", l = {136}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67472a;
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.b = aVar;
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
            int i2 = this.f67472a;
            if (i2 == 0) {
                l.b(obj);
                this.f67472a = 1;
                if (kotlinx.coroutines.n.l(3000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            in.swiggy.android.imCart.crouton.c cVar = this.b.f67489j;
            cVar.b.f("");
            cVar.f52048a.f(false);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2(a aVar, n nVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f67471c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2 trackCrossSellCartCroutonHandler$handleCartOpsFailure$2 = new TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2(this.b, this.f67471c, dVar);
        trackCrossSellCartCroutonHandler$handleCartOpsFailure$2.f67470a = obj;
        return trackCrossSellCartCroutonHandler$handleCartOpsFailure$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackCrossSellCartCroutonHandler$handleCartOpsFailure$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f67470a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        in.swiggy.android.imCart.crouton.c cVar = aVar.f67489j;
        String str = ((m) this.f67471c).f52390a;
        cVar.getClass();
        str.getClass();
        cVar.b.f(str);
        cVar.f52048a.f(true);
        q1 q1Var = q1.f88180a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        q1Var.getClass();
        return kotlinx.coroutines.n.v(d0Var, q1Var, coroutineStart, anonymousClass1);
    }
}
