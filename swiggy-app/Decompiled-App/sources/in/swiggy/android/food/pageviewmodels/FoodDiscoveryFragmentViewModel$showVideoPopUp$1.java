package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$showVideoPopUp$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {3396}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$showVideoPopUp$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f50907a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50908c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$showVideoPopUp$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50908c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$showVideoPopUp$1(this.f50908c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$showVideoPopUp$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        y yVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        y yVar2 = this.f50908c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = y.B6;
            in.swiggy.android.feature.home.c cVarI4 = yVar2.I4();
            if (cVarI4 != null) {
                boolean zY5 = yVar2.Y5();
                int iC = yVar2.W4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                this.f50907a = yVar2;
                this.b = 1;
                obj = cVarI4.p(zY5, iC, BusinessLine.Food, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                yVar = yVar2;
            } else {
                zBooleanValue = false;
                yVar = yVar2;
            }
            yVar.h6 = zBooleanValue;
            yVar2.f6 = false;
            yVar2.g6 = false;
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yVar = this.f50907a;
        kotlin.l.b(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        yVar.h6 = zBooleanValue;
        yVar2.f6 = false;
        yVar2.g6 = false;
        return Unit.f87273a;
    }
}
