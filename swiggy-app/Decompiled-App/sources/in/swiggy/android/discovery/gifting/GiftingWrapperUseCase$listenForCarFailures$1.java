package in.swiggy.android.discovery.gifting;

import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.q1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCarFailures$1", f = "GiftingWrapperUseCase.kt", l = {184}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingWrapperUseCase$listenForCarFailures$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41951a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f41952c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCarFailures$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCarFailures$1$1", f = "GiftingWrapperUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", LoggingConstants.FAILURE, "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f41953a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d0 f41954c;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCarFailures$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCarFailures$1$1$1", f = "GiftingWrapperUseCase.kt", l = {189}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00691 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41955a;
            public final /* synthetic */ f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00691(f fVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00691(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00691) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f41955a;
                if (i2 == 0) {
                    l.b(obj);
                    this.f41955a = 1;
                    if (kotlinx.coroutines.n.l(3000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                in.swiggy.android.imCart.crouton.c cVar = this.b.a().f51636e;
                cVar.b.f("");
                cVar.f52048a.f(false);
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = fVar;
            this.f41954c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f41954c, dVar);
            anonymousClass1.f41953a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            n nVar = (n) this.f41953a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (nVar instanceof m) {
                f fVar = this.b;
                in.swiggy.android.giftingCart.crouton.b bVarA = fVar.a();
                String str = ((m) nVar).f52390a;
                bVarA.getClass();
                str.getClass();
                in.swiggy.android.imCart.crouton.c cVar = bVarA.f51636e;
                cVar.getClass();
                cVar.b.f(str);
                cVar.f52048a.f(true);
                kotlinx.coroutines.n.w(this.f41954c, q1.f88180a, null, new C00691(fVar, null), 2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingWrapperUseCase$listenForCarFailures$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41952c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GiftingWrapperUseCase$listenForCarFailures$1 giftingWrapperUseCase$listenForCarFailures$1 = new GiftingWrapperUseCase$listenForCarFailures$1(this.f41952c, dVar);
        giftingWrapperUseCase$listenForCarFailures$1.b = obj;
        return giftingWrapperUseCase$listenForCarFailures$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingWrapperUseCase$listenForCarFailures$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41951a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = this.f41952c;
            j0 j0VarQ = fVar.f41973a.f51641a.q();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(fVar, d0Var, null);
            this.b = null;
            this.f41951a = 1;
            if (i.h(j0VarQ, anonymousClass1, this) == coroutineSingletons) {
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
