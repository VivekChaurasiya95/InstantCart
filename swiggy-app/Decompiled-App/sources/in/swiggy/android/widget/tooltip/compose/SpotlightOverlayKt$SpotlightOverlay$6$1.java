package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.runtime.h1;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.tooltip.compose.SpotlightOverlayKt$SpotlightOverlay$6$1", f = "SpotlightOverlay.kt", l = {148}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SpotlightOverlayKt$SpotlightOverlay$6$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78849a;
    public final /* synthetic */ in.swiggy.android.widget.tooltip.compose.kit.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f78850c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightOverlayKt$SpotlightOverlay$6$1(in.swiggy.android.widget.tooltip.compose.kit.e eVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f78850c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SpotlightOverlayKt$SpotlightOverlay$6$1(this.b, this.f78850c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotlightOverlayKt$SpotlightOverlay$6$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78849a;
        h1 h1Var = this.f78850c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            float f2 = n.b;
            if (((SpotlightDismissReason) h1Var.getValue()) != null) {
                return Unit.f87273a;
            }
            long j2 = this.b.f78927g;
            this.f78849a = 1;
            if (kotlinx.coroutines.n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        SpotlightDismissReason spotlightDismissReason = SpotlightDismissReason.AUTO_DISMISS;
        float f3 = n.b;
        h1Var.setValue(spotlightDismissReason);
        return Unit.f87273a;
    }
}
