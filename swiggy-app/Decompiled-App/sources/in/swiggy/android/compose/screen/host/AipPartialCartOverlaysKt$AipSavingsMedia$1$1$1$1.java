package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1", f = "AipPartialCartOverlays.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.j f33853a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f33854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f33855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f33856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1(com.airbnb.lottie.j jVar, Function0 function0, com.airbnb.lottie.compose.l lVar, Function0 function1, com.airbnb.lottie.compose.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33853a = jVar;
        this.b = function0;
        this.f33854c = lVar;
        this.f33855d = function1;
        this.f33856e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1(this.f33853a, this.b, this.f33854c, this.f33855d, this.f33856e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AipPartialCartOverlaysKt$AipSavingsMedia$1$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        com.airbnb.lottie.compose.f fVar = this.f33856e;
        com.airbnb.lottie.j jVar = this.f33853a;
        if (jVar != null && ((Number) fVar.getValue()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.b.invoke();
        }
        if (this.f33854c.d() || (jVar != null && ((Number) fVar.getValue()).floatValue() >= 1.0f)) {
            this.f33855d.invoke();
        }
        return Unit.f87273a;
    }
}
