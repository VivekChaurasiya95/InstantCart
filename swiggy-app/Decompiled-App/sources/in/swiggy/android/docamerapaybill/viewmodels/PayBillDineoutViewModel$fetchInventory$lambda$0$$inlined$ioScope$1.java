package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1", f = "PayBillDineoutViewModel.kt", l = {163}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45410a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f45411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f45412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1(e eVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45411c = eVar;
        this.f45412d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1 payBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1 = new PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1(this.f45411c, this.f45412d, dVar);
        payBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1.b = obj;
        return payBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$fetchInventory$lambda$0$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45410a;
        if (i2 == 0) {
            l.b(obj);
            e eVar = this.f45411c;
            in.swiggy.android.docamerapaybill.repository.d dVar = eVar.f45447e;
            String str = this.f45412d;
            String str2 = eVar.L;
            String str3 = eVar.J;
            String str4 = eVar.F;
            String str5 = eVar.G;
            String str6 = eVar.H;
            dVar.getClass();
            str.getClass();
            str2.getClass();
            str3.getClass();
            in.swiggy.android.tejas.feature.common.a aVar = new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b);
            boolean zG = ((in.swiggy.android.dependencyconfig.d) dVar.b).g();
            in.swiggy.android.dineout.api.d dVar2 = dVar.f45397a;
            n nVarD = r.d(r.INSTANCE, zG ? dVar2.c(str, str2, str3, str4, str5, str6, aVar) : dVar2.b(str, str2, str3, str4, str5, str6, aVar), dVar.f45399d, dVar.f45398c, dVar.f45400e, dVar.f45401f, null, 66);
            this.b = null;
            this.f45410a = 1;
            obj = kotlinx.coroutines.flow.i.k(nVarD, this);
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
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f45411c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$fetchInventory$lambda$0$0$$inlined$uiScope$1(null, (in.swiggy.android.tejas.f) obj, this.f45411c), 2);
        return Unit.f87273a;
    }
}
