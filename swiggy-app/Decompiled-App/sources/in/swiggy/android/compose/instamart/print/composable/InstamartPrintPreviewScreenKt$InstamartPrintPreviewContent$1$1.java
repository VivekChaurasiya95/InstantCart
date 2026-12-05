package in.swiggy.android.compose.instamart.print.composable;

import androidx.compose.material.k0;
import androidx.compose.material.q3;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1", f = "InstamartPrintPreviewScreen.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33499a;
    public final /* synthetic */ in.swiggy.android.compose.instamart.print.viewmodel.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q3 f33500c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1(in.swiggy.android.compose.instamart.print.viewmodel.k kVar, q3 q3Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f33500c = q3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1(this.b, this.f33500c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33499a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.d0 d0Var = this.b.J;
            k0 k0Var = new k0(this.f33500c, 13);
            this.f33499a = 1;
            if (d0Var.f87958a.collect(k0Var, this) == coroutineSingletons) {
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
