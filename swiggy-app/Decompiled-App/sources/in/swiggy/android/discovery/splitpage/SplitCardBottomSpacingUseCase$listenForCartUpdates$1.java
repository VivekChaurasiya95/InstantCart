package in.swiggy.android.discovery.splitpage;

import in.swiggy.android.imCart.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.z;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardBottomSpacingUseCase$listenForCartUpdates$1", f = "SplitCardBottomSpacingUseCase.kt", l = {45}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SplitCardBottomSpacingUseCase$listenForCartUpdates$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42476a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f42477c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.splitpage.SplitCardBottomSpacingUseCase$listenForCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardBottomSpacingUseCase$listenForCartUpdates$1$1", f = "SplitCardBottomSpacingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/dls/im/componentkit/croutons/cart/a;", "offers", "Lin/swiggy/android/imCart/operations/i;", "cartOps", "Lkotlin/Pair;", "<anonymous>", "(Lin/swiggy/dls/im/componentkit/croutons/cart/a;Lin/swiggy/android/imCart/operations/i;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ in.swiggy.dls.im.componentkit.croutons.cart.a f42478a;
        public /* synthetic */ in.swiggy.android.imCart.operations.i b;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f42478a = (in.swiggy.dls.im.componentkit.croutons.cart.a) obj;
            anonymousClass1.b = (in.swiggy.android.imCart.operations.i) obj2;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.f42478a;
            in.swiggy.android.imCart.operations.i iVar = this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return new Pair(aVar, iVar);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.discovery.splitpage.SplitCardBottomSpacingUseCase$listenForCartUpdates$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardBottomSpacingUseCase$listenForCartUpdates$1$2", f = "SplitCardBottomSpacingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Pair;", "Lin/swiggy/dls/im/componentkit/croutons/cart/a;", "Lin/swiggy/android/imCart/operations/i;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends in.swiggy.dls.im.componentkit.croutons.cart.a, ? extends in.swiggy.android.imCart.operations.i>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42479a;
        public final /* synthetic */ b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d0 f42480c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(b bVar, d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f42480c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f42480c, dVar);
            anonymousClass2.f42479a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Pair) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.f42479a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.dls.im.componentkit.croutons.cart.a aVar = (in.swiggy.dls.im.componentkit.croutons.cart.a) pair.f87263a;
            boolean z = !(((in.swiggy.android.imCart.operations.i) pair.b) instanceof in.swiggy.android.imCart.operations.d);
            boolean z2 = aVar != null;
            b bVar = this.b;
            u1 u1Var = bVar.f42515h;
            if (u1Var != null) {
                u1Var.e(null);
            }
            bVar.f42515h = kotlinx.coroutines.n.w(this.f42480c, null, null, new SplitCardBottomSpacingUseCase$checkForCartExist$1(bVar, z, z2, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitCardBottomSpacingUseCase$listenForCartUpdates$1(b bVar, d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f42477c = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SplitCardBottomSpacingUseCase$listenForCartUpdates$1(this.b, this.f42477c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitCardBottomSpacingUseCase$listenForCartUpdates$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar = this.b;
        dagger.a aVar = bVar.f42509a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42476a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            z zVar = new z((kotlinx.coroutines.flow.g) ((y) aVar.get()).D(), (kotlinx.coroutines.flow.g) ((y) aVar.get()).x(), (kotlin.jvm.functions.c) new AnonymousClass1(3, null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(bVar, this.f42477c, null);
            this.f42476a = 1;
            if (kotlinx.coroutines.flow.i.h(zVar, anonymousClass2, this) == coroutineSingletons) {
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
