package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.instamart.print.viewmodel.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1", f = "InstamartPrintPreviewScreen.kt", l = {208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33501a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.print.viewmodel.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.compose.r f33502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f33503d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, androidx.activity.compose.r rVar, y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f33502c = rVar;
        this.f33503d = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1(this.b, this.f33502c, this.f33503d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33501a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.F;
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(6, this.f33502c, this.f33503d);
            this.f33501a = 1;
            if (d0Var.f87958a.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
