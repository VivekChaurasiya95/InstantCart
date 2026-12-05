package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$5", f = "InstamartWrapperUseCase.kt", l = {296}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartWrapperUseCase$listenForCartUpdates$5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42730a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f42731c;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$5$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$5$1", f = "InstamartWrapperUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/e0;", "cartState", "", "<anonymous>", "(Lin/swiggy/android/imCart/e0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.e0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42732a;
        public final /* synthetic */ h1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.d0 f42733c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h1 h1Var, kotlinx.coroutines.d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = h1Var;
            this.f42733c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f42733c, dVar);
            anonymousClass1.f42732a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.e0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            h1 h1Var = this.b;
            MutableLiveData mutableLiveData = h1Var.H;
            in.swiggy.android.imCart.e0 e0Var = (in.swiggy.android.imCart.e0) this.f42732a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.imCart.c0 c0Var = e0Var instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) e0Var : null;
            List list = c0Var != null ? c0Var.f52017a.b : null;
            if (list == null || list.isEmpty()) {
                h1Var.B = false;
                h1Var.k(true);
                h1Var.j(this.f42733c);
                mutableLiveData.setValue(Boolean.TRUE);
            } else {
                h1Var.B = true;
                kotlinx.coroutines.u1 u1Var = h1Var.M;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                h1Var.k(false);
                mutableLiveData.setValue(Boolean.FALSE);
                h1Var.r = false;
                h1Var.l();
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartWrapperUseCase$listenForCartUpdates$5(h1 h1Var, kotlinx.coroutines.d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f42731c = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartWrapperUseCase$listenForCartUpdates$5(this.b, this.f42731c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartWrapperUseCase$listenForCartUpdates$5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42730a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h1 h1Var = this.b;
            kotlinx.coroutines.flow.q0 q0VarF = h1Var.f42830a.F();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(h1Var, this.f42731c, null);
            this.f42730a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarF, anonymousClass1, this) == coroutineSingletons) {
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
