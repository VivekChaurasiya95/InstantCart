package in.swiggy.android.discovery.usecases;

import com.payu.threeDS2.constants.LoggingConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1", f = "InstamartAppLauncherHalfCardUseCase.kt", l = {62}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42708a;
    public final /* synthetic */ b1 b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1$1", f = "InstamartAppLauncherHalfCardUseCase.kt", l = {67, 69}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", LoggingConstants.FAILURE, "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.n, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42709a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b1 f42710c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b1 b1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f42710c = b1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f42710c, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        
            if (r7.emit(r0, r6) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        
            if (r7.emit(r0, r6) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.imCart.n nVar = (in.swiggy.android.imCart.n) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f42709a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (Intrinsics.e(nVar, in.swiggy.android.imCart.k.f52372a)) {
                    b1 b1Var = this.f42710c;
                    b1Var.f42779j = true;
                    if (b1Var.f42778i) {
                        boolean z = b1Var.f42780k;
                        kotlinx.coroutines.flow.j0 j0Var = b1Var.f42776g;
                        if (z) {
                            in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(Boolean.TRUE);
                            this.b = null;
                            this.f42709a = 1;
                        } else {
                            in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(Boolean.FALSE);
                            this.b = null;
                            this.f42709a = 2;
                        }
                    }
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1(b1 b1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42708a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            b1 b1Var = this.b;
            kotlinx.coroutines.flow.j0 j0VarQ = b1Var.f42771a.q();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(b1Var, null);
            this.f42708a = 1;
            if (kotlinx.coroutines.flow.i.h(j0VarQ, anonymousClass1, this) == coroutineSingletons) {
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
