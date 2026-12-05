package in.swiggy.android.dovoucher.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$clearCartItemOnExpiry$1", f = "VoucherDetailCardViewModel.kt", l = {774}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherDetailCardViewModel$clearCartItemOnExpiry$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47492a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SkuData f47493c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$clearCartItemOnExpiry$1(p pVar, SkuData skuData, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f47493c = skuData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherDetailCardViewModel$clearCartItemOnExpiry$1(this.b, this.f47493c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$clearCartItemOnExpiry$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47492a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            p pVar = this.b;
            in.swiggy.android.dovoucher.usecase.d dVarC4 = pVar.c4();
            ObservableInt observableInt = pVar.M;
            this.f47492a = 1;
            if (dVarC4.a(observableInt, this.f47493c, this) == coroutineSingletons) {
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
