package in.swiggy.android.compose.instamart.print.composable.common;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.common.PrintUploadOverlayKt$SuccessContent$1$2$1", f = "PrintUploadOverlay.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrintUploadOverlayKt$SuccessContent$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f33524a;
    public final /* synthetic */ com.airbnb.lottie.compose.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f33525c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintUploadOverlayKt$SuccessContent$1$2$1(com.airbnb.lottie.compose.f fVar, com.airbnb.lottie.compose.l lVar, kotlin.coroutines.d dVar, Function0 function0) {
        super(2, dVar);
        this.f33524a = function0;
        this.b = lVar;
        this.f33525c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrintUploadOverlayKt$SuccessContent$1$2$1(this.f33525c, this.b, dVar, this.f33524a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintUploadOverlayKt$SuccessContent$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.b.getValue() != null && ((Number) this.f33525c.getValue()).floatValue() >= 1.0f) {
            this.f33524a.invoke();
        }
        return Unit.f87273a;
    }
}
