package in.swiggy.android.compose.instamart.print.composable.common;

import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.compose.instamart.print.viewmodel.v;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.common.PrintUploadOverlayKt$PrintUploadErrorDialog$1$1", f = "PrintUploadOverlay.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrintUploadOverlayKt$PrintUploadErrorDialog$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f33522a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33523c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintUploadOverlayKt$PrintUploadErrorDialog$1$1(y yVar, v vVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33522a = yVar;
        this.b = vVar;
        this.f33523c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrintUploadOverlayKt$PrintUploadErrorDialog$1$1(this.f33522a, this.b, this.f33523c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintUploadOverlayKt$PrintUploadErrorDialog$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        y yVar = this.f33522a;
        yVar.getClass();
        String str = this.f33523c;
        str.getClass();
        String strF = com.google.common.util.concurrent.c.f(this.b);
        if (strF != null) {
            yVar.g4(EventType.IMPRESSION, "impression-error-popup", yVar.X3(strF, str));
        }
        return Unit.f87273a;
    }
}
