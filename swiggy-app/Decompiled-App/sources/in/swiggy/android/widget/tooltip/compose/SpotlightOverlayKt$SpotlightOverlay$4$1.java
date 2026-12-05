package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.tooltip.compose.SpotlightOverlayKt$SpotlightOverlay$4$1", f = "SpotlightOverlay.kt", l = {127, 128, 132}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SpotlightOverlayKt$SpotlightOverlay$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78840a;
    public final /* synthetic */ in.swiggy.android.widget.tooltip.compose.kit.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f78841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f78842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f78843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightOverlayKt$SpotlightOverlay$4$1(in.swiggy.android.widget.tooltip.compose.kit.e eVar, androidx.compose.animation.core.b bVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f78841c = bVar;
        this.f78842d = h1Var;
        this.f78843e = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SpotlightOverlayKt$SpotlightOverlay$4$1(this.b, this.f78841c, this.f78842d, this.f78843e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotlightOverlayKt$SpotlightOverlay$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (androidx.compose.animation.core.b.c(r11.f78841c, r1, r0, null, null, r11, 12) == r7) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0093, code lost:
    
        if (androidx.compose.animation.core.b.c(r11.f78841c, r2, r0, null, null, r11, 12) == r7) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78840a;
        h1 h1Var = this.f78843e;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                Float f2 = new Float(1.0f);
                w1 w1VarI = androidx.compose.animation.core.c.i(500, 500, null, 4);
                this.f78840a = 2;
            } else if (i2 == 2) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                float f3 = n.b;
                h1Var.setValue(null);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        h1 h1Var2 = this.f78842d;
        in.swiggy.android.widget.tooltip.compose.kit.e eVar = this.b;
        if (eVar == null) {
            float f4 = n.b;
            if (((in.swiggy.android.widget.tooltip.compose.kit.e) h1Var.getValue()) != null && ((SpotlightDismissReason) h1Var2.getValue()) == null) {
                Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI2 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                this.f78840a = 3;
            }
            return Unit.f87273a;
        }
        float f6 = n.b;
        h1Var2.setValue(null);
        h1Var.setValue(eVar);
        Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f78840a = 1;
        if (this.f78841c.f(f7, this) != coroutineSingletons) {
            Float f8 = new Float(1.0f);
            w1 w1VarI3 = androidx.compose.animation.core.c.i(500, 500, null, 4);
            this.f78840a = 2;
        }
        return coroutineSingletons;
    }
}
