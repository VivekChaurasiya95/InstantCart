package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$handleHomeConfigData$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {6232, 6238}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$handleHomeConfigData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50851a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f50852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f50853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$handleHomeConfigData$1(y yVar, List list, ApiSource apiSource, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f50852c = list;
        this.f50853d = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$handleHomeConfigData$1(this.b, this.f50852c, this.f50853d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$handleHomeConfigData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6.h(r5.f50852c, r1, r3, r5) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50851a;
        y yVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f50851a = 1;
            obj = y.T3(yVar, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        if (((Boolean) obj).booleanValue() || yVar.A4 || yVar.B4) {
            yVar.G4().j(true);
            yVar.G4().i(yVar.A4);
        }
        in.swiggy.android.feature.header.e eVarG4 = yVar.G4();
        BusinessLine businessLine = BusinessLine.Food;
        boolean zX = in.swiggy.android.menu.header.s.x(this.f50853d);
        this.f50851a = 2;
    }
}
