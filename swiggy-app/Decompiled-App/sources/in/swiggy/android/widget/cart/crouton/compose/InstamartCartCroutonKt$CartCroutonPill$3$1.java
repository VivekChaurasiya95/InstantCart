package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.InstamartCartCroutonKt$CartCroutonPill$3$1", f = "InstamartCartCrouton.kt", l = {350, 351, 352, 359, 362}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonKt$CartCroutonPill$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69085a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f69086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f69087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonKt$CartCroutonPill$3$1(boolean z, f fVar, androidx.compose.ui.unit.d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = z;
        this.f69086c = fVar;
        this.f69087d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonKt$CartCroutonPill$3$1(this.b, this.f69086c, this.f69087d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonKt$CartCroutonPill$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r15.f(r0, r14) == r5) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ce, code lost:
    
        if (r4.a(r7, r14) == r5) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.animation.core.b bVar;
        Float f2;
        f fVar = this.f69086c;
        h1 h1Var = fVar.f69145f;
        h1 h1Var2 = fVar.f69146g;
        h1 h1Var3 = fVar.f69148i;
        a aVar = fVar.f69149j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69085a;
        androidx.compose.ui.unit.d dVar = this.f69087d;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                bVar = aVar.f69122i;
                f2 = new Float(1.0f);
                this.f69085a = 2;
                if (bVar.f(f2, this) != coroutineSingletons) {
                    androidx.compose.animation.core.b bVar2 = aVar.f69123j;
                    Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f69085a = 3;
                }
                return coroutineSingletons;
            }
            if (i2 == 2) {
                kotlin.l.b(obj);
                androidx.compose.animation.core.b bVar3 = aVar.f69123j;
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f69085a = 3;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        kotlin.l.b(obj);
                        ((w2) h1Var3).setValue(Boolean.TRUE);
                        this.f69085a = 5;
                    } else {
                        if (i2 != 5) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    ((w2) h1Var2).setValue(Boolean.FALSE);
                    return Unit.f87273a;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (!this.b) {
            if (((Boolean) ((w2) fVar.f69147h).getValue()).booleanValue() && !((Boolean) ((w2) h1Var).getValue()).booleanValue()) {
                Boolean bool = Boolean.TRUE;
                ((w2) h1Var).setValue(bool);
                ((w2) h1Var2).setValue(bool);
                fVar.e(true);
                this.f69085a = 4;
                if (aVar.b(dVar, this) != coroutineSingletons) {
                    ((w2) h1Var3).setValue(Boolean.TRUE);
                    this.f69085a = 5;
                }
            } else if (!((Boolean) ((w2) h1Var3).getValue()).booleanValue()) {
                ((w2) h1Var3).setValue(Boolean.TRUE);
            }
            return Unit.f87273a;
        }
        ((w2) h1Var2).setValue(Boolean.FALSE);
        ((w2) h1Var3).setValue(Boolean.TRUE);
        androidx.compose.animation.core.b bVar4 = aVar.f69121h;
        Float f5 = new Float(1.0f);
        this.f69085a = 1;
        if (bVar4.f(f5, this) != coroutineSingletons) {
            bVar = aVar.f69122i;
            f2 = new Float(1.0f);
            this.f69085a = 2;
            if (bVar.f(f2, this) != coroutineSingletons) {
                androidx.compose.animation.core.b bVar5 = aVar.f69123j;
                Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f69085a = 3;
            }
        }
        return coroutineSingletons;
    }
}
