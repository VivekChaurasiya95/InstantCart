package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1", f = "LandingCollectionFtueOverlay.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f33988a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f33989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f33990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f33991e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1(com.airbnb.lottie.compose.l lVar, Function0 function0, Function0 function1, com.airbnb.lottie.compose.f fVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33988a = lVar;
        this.b = function0;
        this.f33989c = function1;
        this.f33990d = fVar;
        this.f33991e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1(this.f33988a, this.b, this.f33989c, this.f33990d, this.f33991e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Throwable thB = this.f33988a.b();
        Function0 function0 = this.b;
        if (thB != null) {
            function0.invoke();
        } else {
            int i2 = w5.b;
            com.airbnb.lottie.compose.f fVar = this.f33990d;
            float fFloatValue = ((Number) fVar.getValue()).floatValue();
            androidx.compose.runtime.h1 h1Var = this.f33991e;
            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !((Boolean) h1Var.getValue()).booleanValue()) {
                h1Var.setValue(Boolean.TRUE);
                this.f33989c.invoke();
            } else if (((Boolean) h1Var.getValue()).booleanValue() && ((Number) fVar.getValue()).floatValue() >= 1.0f) {
                function0.invoke();
            }
        }
        return Unit.f87273a;
    }
}
