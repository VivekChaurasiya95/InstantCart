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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1", f = "PayBillDineoutViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45437a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f45439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1(kotlin.coroutines.d dVar, int i2, e eVar) {
        super(2, dVar);
        this.f45438c = i2;
        this.f45439d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1 payBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1 = new PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1(dVar, this.f45438c, this.f45439d);
        payBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1.b = obj;
        return payBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$startTakingLongerTimer$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45437a;
        if (i2 == 0) {
            l.b(obj);
            long j2 = ((long) this.f45438c) * 1000;
            this.b = null;
            this.f45437a = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        e eVar = this.f45439d;
        n.w(ViewModelKt.getViewModelScope(eVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$startTakingLongerTimer$lambda$1$$inlined$uiScope$1(null, eVar), 2);
        return Unit.f87273a;
    }
}
