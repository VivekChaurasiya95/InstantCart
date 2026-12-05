package in.swiggy.android.compose.instamart.print;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.InstamartPrintPreviewNavEntry$Content$2$1", f = "InstamartPrintPreviewNavEntry.kt", l = {64}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintPreviewNavEntry$Content$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33488a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f33489c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewNavEntry$Content$2$1(y yVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = yVar;
        this.f33489c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintPreviewNavEntry$Content$2$1(this.b, this.f33489c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintPreviewNavEntry$Content$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33488a;
        if (i2 == 0) {
            l.b(obj);
            y yVar = this.b;
            kotlinx.coroutines.flow.d0 d0Var = yVar.u;
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(5, this.f33489c, yVar);
            this.f33488a = 1;
            if (d0Var.f87958a.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
