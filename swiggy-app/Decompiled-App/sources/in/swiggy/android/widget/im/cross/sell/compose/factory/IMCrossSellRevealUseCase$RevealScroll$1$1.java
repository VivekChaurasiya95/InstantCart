package in.swiggy.android.widget.im.cross.sell.compose.factory;

import androidx.compose.foundation.lazy.grid.y;
import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.im.cross.sell.compose.factory.IMCrossSellRevealUseCase$RevealScroll$1$1", f = "IMCrossSellRevealUseCase.kt", l = {34}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellRevealUseCase$RevealScroll$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f73448a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f73449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f73450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellRevealUseCase$RevealScroll$1$1(k kVar, y yVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f73449c = yVar;
        this.f73450d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellRevealUseCase$RevealScroll$1$1(this.b, this.f73449c, this.f73450d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellRevealUseCase$RevealScroll$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f73448a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            kotlinx.coroutines.flow.d0 d0Var = ((g) kVar.f73499a).f73490e;
            j jVar = new j(kVar, this.f73449c, this.f73450d);
            this.f73448a = 1;
            if (d0Var.f87958a.collect(jVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        p.e();
        return null;
    }
}
