package in.swiggy.android.food.pageviewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {2656}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50882a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50883c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1(boolean z, y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f50883c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1(this.b, this.f50883c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objH;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50882a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean z = this.b;
            y yVar = this.f50883c;
            if (z) {
                yVar.G4().i(false);
                return Unit.f87273a;
            }
            in.swiggy.android.feature.header.e eVarG4 = yVar.G4();
            this.f50882a = 1;
            in.swiggy.android.feature.header.d dVar = eVarG4.f48918a;
            dVar.f48911g = false;
            dVar.f48910f = false;
            if (dVar.d() || (objH = dVar.h(this)) != coroutineSingletons) {
                objH = Unit.f87273a;
            }
            if (objH != coroutineSingletons) {
                objH = Unit.f87273a;
            }
            if (objH == coroutineSingletons) {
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
