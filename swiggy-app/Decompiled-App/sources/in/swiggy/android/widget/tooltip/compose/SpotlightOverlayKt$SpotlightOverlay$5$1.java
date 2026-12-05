package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.tooltip.compose.SpotlightOverlayKt$SpotlightOverlay$5$1", f = "SpotlightOverlay.kt", l = {139}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SpotlightOverlayKt$SpotlightOverlay$5$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SpotlightDismissReason f78844a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f78845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f78846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f78847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f78848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotlightOverlayKt$SpotlightOverlay$5$1(androidx.compose.animation.core.b bVar, Function1 function1, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f78845c = bVar;
        this.f78846d = function1;
        this.f78847e = h1Var;
        this.f78848f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SpotlightOverlayKt$SpotlightOverlay$5$1(this.f78845c, this.f78846d, this.f78847e, this.f78848f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotlightOverlayKt$SpotlightOverlay$5$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SpotlightOverlayKt$SpotlightOverlay$5$1 spotlightOverlayKt$SpotlightOverlay$5$1;
        SpotlightDismissReason spotlightDismissReason;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            float f2 = n.b;
            SpotlightDismissReason spotlightDismissReason2 = (SpotlightDismissReason) this.f78847e.getValue();
            if (spotlightDismissReason2 == null) {
                return Unit.f87273a;
            }
            Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            w1 w1VarI = androidx.compose.animation.core.c.i(500, 0, null, 6);
            this.f78844a = spotlightDismissReason2;
            this.b = 1;
            spotlightOverlayKt$SpotlightOverlay$5$1 = this;
            if (androidx.compose.animation.core.b.c(this.f78845c, f3, w1VarI, null, null, spotlightOverlayKt$SpotlightOverlay$5$1, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
            spotlightDismissReason = spotlightDismissReason2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            spotlightDismissReason = this.f78844a;
            kotlin.l.b(obj);
            spotlightOverlayKt$SpotlightOverlay$5$1 = this;
        }
        float f4 = n.b;
        spotlightOverlayKt$SpotlightOverlay$5$1.f78848f.setValue(null);
        spotlightOverlayKt$SpotlightOverlay$5$1.f78846d.invoke(spotlightDismissReason);
        return Unit.f87273a;
    }
}
