package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1", f = "PayBillDineoutViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45423a;
    public final /* synthetic */ in.swiggy.android.docamerapaybill.repository.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f45424c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1(in.swiggy.android.docamerapaybill.repository.c cVar, e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f45424c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1 payBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1 = new PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1(this.b, this.f45424c, dVar);
        payBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1.f45423a = obj;
        return payBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.docamerapaybill.repository.c cVar = this.b;
        boolean z = cVar instanceof in.swiggy.android.docamerapaybill.repository.b;
        e eVar = this.f45424c;
        if (z) {
            e.T3(eVar, (in.swiggy.android.docamerapaybill.repository.b) cVar, false);
        } else {
            if (!Intrinsics.e(cVar, in.swiggy.android.docamerapaybill.repository.a.f45395a)) {
                p.j();
                return null;
            }
            eVar.p4();
        }
        return Unit.f87273a;
    }
}
