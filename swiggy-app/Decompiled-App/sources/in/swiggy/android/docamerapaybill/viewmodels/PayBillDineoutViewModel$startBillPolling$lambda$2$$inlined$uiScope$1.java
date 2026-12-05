package in.swiggy.android.docamerapaybill.viewmodels;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1", f = "PayBillDineoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45436a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1(kotlin.coroutines.d dVar, e eVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1 payBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1 = new PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1(dVar, this.b);
        payBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1.f45436a = obj;
        return payBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        e eVar = this.b;
        eVar.y1 = false;
        u1 u1Var = eVar.x1;
        if (u1Var != null) {
            p.c(u1Var);
        }
        eVar.e4().X3(GenerateBillWidgetState.Retry, null);
        return Unit.f87273a;
    }
}
