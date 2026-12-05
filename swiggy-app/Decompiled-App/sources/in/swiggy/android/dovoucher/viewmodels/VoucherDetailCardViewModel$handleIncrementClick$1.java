package in.swiggy.android.dovoucher.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$handleIncrementClick$1", f = "VoucherDetailCardViewModel.kt", l = {733}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherDetailCardViewModel$handleIncrementClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47504a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SkuData f47505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$handleIncrementClick$1(p pVar, SkuData skuData, DealInformation dealInformation, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f47505c = skuData;
        this.f47506d = dealInformation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherDetailCardViewModel$handleIncrementClick$1(this.b, this.f47505c, this.f47506d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$handleIncrementClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47504a;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final p pVar = this.b;
            in.swiggy.android.dovoucher.usecase.d dVarC4 = pVar.c4();
            ObservableInt observableInt = pVar.M;
            final int i4 = 0;
            final DealInformation dealInformation = this.f47506d;
            Function1 function1 = new Function1() { // from class: in.swiggy.android.dovoucher.viewmodels.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i4;
                    String str = null;
                    DealInformation dealInformation2 = dealInformation;
                    p pVar2 = pVar;
                    switch (i5) {
                        case 0:
                            if (dealInformation2 != null) {
                                kotlin.reflect.k[] kVarArr = p.U;
                                pVar2.getClass();
                                String maxWarning = dealInformation2.getMaxWarning();
                                if (maxWarning != null && !StringsKt.T(maxWarning)) {
                                    str = maxWarning;
                                }
                            }
                            pVar2.N.f(str);
                            break;
                        default:
                            if (dealInformation2 != null) {
                                kotlin.reflect.k[] kVarArr2 = p.U;
                                pVar2.getClass();
                                String minWarning = dealInformation2.getMinWarning();
                                if (minWarning != null && !StringsKt.T(minWarning)) {
                                    str = minWarning;
                                }
                            }
                            pVar2.O.f(str);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            Function1 function2 = new Function1() { // from class: in.swiggy.android.dovoucher.viewmodels.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i3;
                    String str = null;
                    DealInformation dealInformation2 = dealInformation;
                    p pVar2 = pVar;
                    switch (i5) {
                        case 0:
                            if (dealInformation2 != null) {
                                kotlin.reflect.k[] kVarArr = p.U;
                                pVar2.getClass();
                                String maxWarning = dealInformation2.getMaxWarning();
                                if (maxWarning != null && !StringsKt.T(maxWarning)) {
                                    str = maxWarning;
                                }
                            }
                            pVar2.N.f(str);
                            break;
                        default:
                            if (dealInformation2 != null) {
                                kotlin.reflect.k[] kVarArr2 = p.U;
                                pVar2.getClass();
                                String minWarning = dealInformation2.getMinWarning();
                                if (minWarning != null && !StringsKt.T(minWarning)) {
                                    str = minWarning;
                                }
                            }
                            pVar2.O.f(str);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            this.f47504a = 1;
            if (dVarC4.f(observableInt, this.f47505c, dealInformation, function1, function2, this) == coroutineSingletons) {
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
