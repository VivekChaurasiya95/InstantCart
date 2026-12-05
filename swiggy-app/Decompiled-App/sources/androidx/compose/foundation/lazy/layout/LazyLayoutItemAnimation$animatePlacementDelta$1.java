package androidx.compose.foundation.lazy.layout;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", l = {141, 148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.animation.core.b0 f3909a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f3910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b0 f3911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animatePlacementDelta$1(d0 d0Var, androidx.compose.animation.core.b0 b0Var, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3910c = d0Var;
        this.f3911d = b0Var;
        this.f3912e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.f3910c, this.f3911d, this.f3912e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animatePlacementDelta$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (androidx.compose.animation.core.b.c(r0, r1, r10, null, r11, r12, 4) == r8) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.animation.core.b0 b0Var;
        d0 d0Var = this.f3910c;
        androidx.compose.animation.core.b bVar = d0Var.o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        int i3 = 0;
        long j2 = this.f3912e;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    b0Var = this.f3909a;
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                d0Var.g(false);
                d0Var.f3960g = false;
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            boolean zE = bVar.e();
            androidx.compose.animation.core.b0 b0Var2 = this.f3911d;
            if (zE) {
                b0Var2 = b0Var2 instanceof androidx.compose.animation.core.x0 ? (androidx.compose.animation.core.x0) b0Var2 : e0.f3970a;
            }
            b0Var = b0Var2;
            if (bVar.e()) {
                long jC = androidx.compose.ui.unit.k.c(((androidx.compose.ui.unit.k) bVar.d()).f8732a, j2);
                androidx.compose.animation.core.b bVar2 = d0Var.o;
                androidx.compose.animation.core.b0 b0Var3 = b0Var;
                androidx.compose.ui.unit.k kVar = new androidx.compose.ui.unit.k(jC);
                c0 c0Var = new c0(d0Var, jC, i3);
                this.f3909a = null;
                this.b = 2;
            } else {
                androidx.compose.ui.unit.k kVar2 = new androidx.compose.ui.unit.k(j2);
                this.f3909a = b0Var;
                this.b = 1;
                if (bVar.f(kVar2, this) == coroutineSingletons) {
                }
            }
            return coroutineSingletons;
            d0Var.f3956c.invoke();
            long jC2 = androidx.compose.ui.unit.k.c(((androidx.compose.ui.unit.k) bVar.d()).f8732a, j2);
            androidx.compose.animation.core.b bVar3 = d0Var.o;
            androidx.compose.animation.core.b0 b0Var4 = b0Var;
            androidx.compose.ui.unit.k kVar3 = new androidx.compose.ui.unit.k(jC2);
            c0 c0Var2 = new c0(d0Var, jC2, i3);
            this.f3909a = null;
            this.b = 2;
        } catch (CancellationException unused) {
        }
    }
}
