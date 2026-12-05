package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.compose.DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1", f = "DMTooltipBox.kt", l = {66, 67, 74, 78}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46132a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f46133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f46133c = bVar2;
        this.f46134d = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1(this.b, this.f46133c, this.f46134d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DMTooltipBoxKt$DMTooltipBox$1$1$tooltipPlaceable$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (androidx.compose.animation.core.b.c(r13.f46133c, r1, r2, null, null, r13, 12) == r7) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Float f2;
        w1 w1VarI;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46132a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f46132a = 1;
            if (n.l(500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                kotlin.l.b(obj);
                f2 = new Float(this.f46134d * (-3.0f));
                w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                this.f46132a = 3;
                if (androidx.compose.animation.core.b.c(this.f46133c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI2 = androidx.compose.animation.core.c.i(120, 0, null, 6);
                    this.f46132a = 4;
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI3 = androidx.compose.animation.core.c.i(120, 0, null, 6);
                this.f46132a = 4;
            } else {
                if (i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        return Unit.f87273a;
        Float f5 = new Float(1.0f);
        w1 w1VarI4 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, a0.f2462a, 2);
        this.f46132a = 2;
        if (androidx.compose.animation.core.b.c(this.b, f5, w1VarI4, null, null, this, 12) != coroutineSingletons) {
            f2 = new Float(this.f46134d * (-3.0f));
            w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
            this.f46132a = 3;
            if (androidx.compose.animation.core.b.c(this.f46133c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI5 = androidx.compose.animation.core.c.i(120, 0, null, 6);
                this.f46132a = 4;
            }
        }
        return coroutineSingletons;
    }
}
