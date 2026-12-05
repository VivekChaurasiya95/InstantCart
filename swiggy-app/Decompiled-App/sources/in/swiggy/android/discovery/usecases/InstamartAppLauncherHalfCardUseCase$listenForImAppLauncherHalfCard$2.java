package in.swiggy.android.discovery.usecases;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2", f = "InstamartAppLauncherHalfCardUseCase.kt", l = {77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42711a;
    public final /* synthetic */ b1 b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2$1", f = "InstamartAppLauncherHalfCardUseCase.kt", l = {83, 88}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/commons/utils/l;", "", "imAppLauncherHalfCardClmSegment", "", "<anonymous>", "(Lin/swiggy/android/commons/utils/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.commons.utils.l, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42712a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b1 f42713c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b1 b1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f42713c = b1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f42713c, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.commons.utils.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            if (r1.emit(r9, r8) == r3) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
        
            if (r1.emit(r9, r8) == r3) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            return r3;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b1 b1Var = this.f42713c;
            kotlinx.coroutines.flow.j0 j0Var = b1Var.f42776g;
            in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f42712a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Boolean bool = (Boolean) lVar.a();
                b1Var.f42778i = true;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(bool, bool2)) {
                    b1Var.f42780k = true;
                    if (b1Var.f42779j) {
                        in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(bool2);
                        this.b = null;
                        this.f42712a = 1;
                    }
                } else {
                    b1Var.f42780k = false;
                    if (b1Var.f42779j) {
                        in.swiggy.android.commons.utils.l lVar3 = new in.swiggy.android.commons.utils.l(Boolean.FALSE);
                        this.b = null;
                        this.f42712a = 2;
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
    public InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2(b1 b1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartAppLauncherHalfCardUseCase$listenForImAppLauncherHalfCard$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42711a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            b1 b1Var = this.b;
            kotlinx.coroutines.flow.j0 j0Var = b1Var.f42774e.f68093g;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(b1Var, null);
            this.f42711a = 1;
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
