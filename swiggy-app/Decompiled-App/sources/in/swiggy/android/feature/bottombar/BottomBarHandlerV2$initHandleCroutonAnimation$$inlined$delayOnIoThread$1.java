package in.swiggy.android.feature.bottombar;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.bottombar.BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1", f = "BottomBarHandlerV2.kt", l = {145, 156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47753a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f47754c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47754c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1 bottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1 = new BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1(this.f47754c, dVar);
        bottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1.b = obj;
        return bottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BottomBarHandlerV2$initHandleCroutonAnimation$$inlined$delayOnIoThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (kotlinx.coroutines.n.D(r9, r0, r8) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47753a;
        if (i2 == 0) {
            l.b(obj);
            this.b = d0Var;
            this.f47753a = 1;
            if (n.l(500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        BottomBarHandlerV2$initHandleCroutonAnimation$1$1 bottomBarHandlerV2$initHandleCroutonAnimation$1$1 = new BottomBarHandlerV2$initHandleCroutonAnimation$1$1(this.f47754c, null);
        this.b = null;
        this.f47753a = 2;
    }
}
