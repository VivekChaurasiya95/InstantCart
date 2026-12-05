package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", l = {551, 560}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class DefaultButtonElevation$elevation$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5375a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f5377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f5378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.k f5379f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultButtonElevation$elevation$2$1(androidx.compose.animation.core.b bVar, float f2, boolean z, l0 l0Var, androidx.compose.foundation.interaction.k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f5376c = f2;
        this.f5377d = z;
        this.f5378e = l0Var;
        this.f5379f = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DefaultButtonElevation$elevation$2$1(this.b, this.f5376c, this.f5377d, this.f5378e, this.f5379f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultButtonElevation$elevation$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r14.f(r1, r13) == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e1, code lost:
    
        if (r13 == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.interaction.k fVar;
        Object objF;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5375a;
        androidx.compose.animation.core.w1 w1Var = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.animation.core.b bVar = this.b;
            float f2 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) bVar.f2474e).getValue()).f8729a;
            float f3 = this.f5376c;
            if (!androidx.compose.ui.unit.g.c(f2, f3)) {
                if (this.f5377d) {
                    float f4 = ((androidx.compose.ui.unit.g) ((androidx.compose.runtime.w2) bVar.f2474e).getValue()).f8729a;
                    l0 l0Var = this.f5378e;
                    if (androidx.compose.ui.unit.g.c(f4, l0Var.b)) {
                        fVar = new androidx.compose.foundation.interaction.n(0L);
                    } else if (androidx.compose.ui.unit.g.c(f4, l0Var.f5720d)) {
                        fVar = new androidx.compose.foundation.interaction.i();
                    } else {
                        fVar = androidx.compose.ui.unit.g.c(f4, l0Var.f5721e) ? new androidx.compose.foundation.interaction.f() : null;
                    }
                    this.f5375a = 2;
                    androidx.compose.animation.core.w1 w1Var2 = d1.b;
                    androidx.compose.animation.core.w1 w1Var3 = d1.f5513a;
                    androidx.compose.foundation.interaction.k kVar = this.f5379f;
                    if (kVar != null) {
                        if ((kVar instanceof androidx.compose.foundation.interaction.n) || (kVar instanceof androidx.compose.foundation.interaction.b) || (kVar instanceof androidx.compose.foundation.interaction.i) || (kVar instanceof androidx.compose.foundation.interaction.f)) {
                            w1Var = w1Var3;
                        }
                    } else if (fVar != null) {
                        if ((fVar instanceof androidx.compose.foundation.interaction.n) || (fVar instanceof androidx.compose.foundation.interaction.b)) {
                            w1Var = w1Var2;
                        } else if (fVar instanceof androidx.compose.foundation.interaction.i) {
                            w1Var = d1.f5514c;
                        } else if (fVar instanceof androidx.compose.foundation.interaction.f) {
                            w1Var = w1Var2;
                        }
                    }
                    androidx.compose.animation.core.w1 w1Var4 = w1Var;
                    androidx.compose.animation.core.b bVar2 = this.b;
                    if (w1Var4 != null) {
                        objF = androidx.compose.animation.core.b.c(bVar2, new androidx.compose.ui.unit.g(f3), w1Var4, null, null, this, 12);
                        if (objF != coroutineSingletons) {
                            objF = Unit.f87273a;
                        }
                    } else {
                        objF = bVar2.f(new androidx.compose.ui.unit.g(f3), this);
                        if (objF != coroutineSingletons) {
                            objF = Unit.f87273a;
                        }
                    }
                } else {
                    androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(f3);
                    this.f5375a = 1;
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
