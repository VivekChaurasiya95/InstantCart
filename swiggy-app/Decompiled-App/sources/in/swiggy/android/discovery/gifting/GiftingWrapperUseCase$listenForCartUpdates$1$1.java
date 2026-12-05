package in.swiggy.android.discovery.gifting;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCartUpdates$1$1", f = "GiftingWrapperUseCase.kt", l = {147}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingWrapperUseCase$listenForCartUpdates$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41956a;
    public final /* synthetic */ in.swiggy.android.giftingCart.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f41957c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCartUpdates$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCartUpdates$1$1$1", f = "GiftingWrapperUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/giftingCartKit/operations/f;", "cartOps", "", "<anonymous>", "(Lin/swiggy/android/giftingCartKit/operations/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.giftingCartKit.operations.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41958a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.giftingCart.d f41959c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, in.swiggy.android.giftingCart.d dVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.b = fVar;
            this.f41959c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f41959c, dVar);
            anonymousClass1.f41958a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.giftingCartKit.operations.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.giftingCartKit.operations.f fVar = (in.swiggy.android.giftingCartKit.operations.f) this.f41958a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            f fVar2 = this.b;
            fVar2.a().O1(fVar);
            boolean z = false;
            if (((fVar instanceof in.swiggy.android.giftingCartKit.operations.b) || (fVar instanceof in.swiggy.android.giftingCartKit.operations.a)) && this.f41959c.e() == 0) {
                z = true;
            }
            boolean z2 = z;
            boolean z3 = !z2;
            fVar2.c().n(new in.swiggy.android.overlays.trackCrouton.f(z2, z2, z2, "gifting", true, true, false, z3, z3, false));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingWrapperUseCase$listenForCartUpdates$1$1(f fVar, in.swiggy.android.giftingCart.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f41957c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingWrapperUseCase$listenForCartUpdates$1$1(this.f41957c, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingWrapperUseCase$listenForCartUpdates$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41956a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.giftingCart.d dVar = this.b;
            kotlinx.coroutines.flow.d0 d0VarA = dVar.a();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f41957c, dVar, null);
            this.f41956a = 1;
            if (i.h(d0VarA, anonymousClass1, this) == coroutineSingletons) {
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
