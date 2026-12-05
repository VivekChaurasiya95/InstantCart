package in.swiggy.android.food.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {3428}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f50905a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50906c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50906c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1(this.f50906c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y yVar;
        boolean z;
        y yVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            yVar = this.f50906c;
            if (!yVar.i6) {
                in.swiggy.android.feature.home.c cVarI4 = yVar.I4();
                if (cVarI4 != null) {
                    this.f50905a = yVar;
                    this.b = 1;
                    Object objO = cVarI4.o(this);
                    if (objO == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objO;
                    yVar2 = yVar;
                } else {
                    z = false;
                }
                yVar.i6 = z;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yVar2 = this.f50905a;
        kotlin.l.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        yVar = yVar2;
        z = zBooleanValue;
        yVar.i6 = z;
        return Unit.f87273a;
    }
}
