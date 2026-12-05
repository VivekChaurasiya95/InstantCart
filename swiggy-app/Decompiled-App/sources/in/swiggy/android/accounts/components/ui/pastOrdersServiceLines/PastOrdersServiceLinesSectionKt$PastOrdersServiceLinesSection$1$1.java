package in.swiggy.android.accounts.components.ui.pastOrdersServiceLines;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.accounts.components.ui.pastOrdersServiceLines.PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1", f = "PastOrdersServiceLinesSection.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29476a;
    public final /* synthetic */ g1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1(int i2, g1 g1Var, d dVar) {
        super(2, dVar);
        this.f29476a = i2;
        this.b = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1(this.f29476a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PastOrdersServiceLinesSectionKt$PastOrdersServiceLinesSection$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ((s2) this.b).j(this.f29476a);
        return Unit.f87273a;
    }
}
