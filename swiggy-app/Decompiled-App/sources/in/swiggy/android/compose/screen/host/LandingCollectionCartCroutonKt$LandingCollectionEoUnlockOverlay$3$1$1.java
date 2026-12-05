package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1", f = "LandingCollectionCartCrouton.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f33974a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m5 f33975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f33976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1(com.airbnb.lottie.compose.l lVar, com.airbnb.lottie.j jVar, m5 m5Var, com.airbnb.lottie.compose.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33974a = lVar;
        this.b = jVar;
        this.f33975c = m5Var;
        this.f33976d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1(this.f33974a, this.b, this.f33975c, this.f33976d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f33974a.d() || (this.b != null && ((Number) this.f33976d.getValue()).floatValue() >= 1.0f)) {
            this.f33975c.e();
        }
        return Unit.f87273a;
    }
}
