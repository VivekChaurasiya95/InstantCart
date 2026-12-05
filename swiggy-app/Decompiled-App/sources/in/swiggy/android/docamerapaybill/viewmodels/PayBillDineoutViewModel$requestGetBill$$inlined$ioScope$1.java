package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1", f = "PayBillDineoutViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45419a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f45420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f45422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1(kotlin.coroutines.d dVar, e eVar, String str, boolean z) {
        super(2, dVar);
        this.f45420c = eVar;
        this.f45421d = str;
        this.f45422e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1 payBillDineoutViewModel$requestGetBill$$inlined$ioScope$1 = new PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1(dVar, this.f45420c, this.f45421d, this.f45422e);
        payBillDineoutViewModel$requestGetBill$$inlined$ioScope$1.b = obj;
        return payBillDineoutViewModel$requestGetBill$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$requestGetBill$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45419a;
        e eVar = this.f45420c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.docamerapaybill.repository.d dVar = eVar.f45447e;
            String str = eVar.F;
            String str2 = eVar.G;
            this.b = null;
            this.f45419a = 1;
            obj = dVar.a(this.f45421d, str, str2, this.f45422e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        n.w(ViewModelKt.getViewModelScope(eVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$requestGetBill$lambda$0$$inlined$uiScope$1((in.swiggy.android.docamerapaybill.repository.c) obj, eVar, null), 2);
        return Unit.f87273a;
    }
}
