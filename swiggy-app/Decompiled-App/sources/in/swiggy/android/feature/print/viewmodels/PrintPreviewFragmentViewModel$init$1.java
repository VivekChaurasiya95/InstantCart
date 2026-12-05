package in.swiggy.android.feature.print.viewmodels;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.print.viewmodels.PrintPreviewFragmentViewModel$init$1", f = "PrintPreviewFragmentViewModel.kt", l = {231}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrintPreviewFragmentViewModel$init$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49760a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f49761c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintPreviewFragmentViewModel$init$1(z zVar, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = zVar;
        this.f49761c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrintPreviewFragmentViewModel$init$1(this.b, this.f49761c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintPreviewFragmentViewModel$init$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49760a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List list = this.f49761c;
            this.f49760a = 1;
            if (z.S3(this.b, list, this, 6) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
