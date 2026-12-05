package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$showVideoPopUp$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {1595}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeDiscoveryFragmentViewModel$showVideoPopUp$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f42184a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42185c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$showVideoPopUp$1(c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42185c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeDiscoveryFragmentViewModel$showVideoPopUp$1(this.f42185c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$showVideoPopUp$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        c0 c0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        c0 c0Var2 = this.f42185c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!c0Var2.K4()) {
                in.swiggy.android.feature.home.c cVar = c0Var2.a4;
                if (cVar != null) {
                    boolean zN4 = c0Var2.N4();
                    int iC = c0Var2.u4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                    this.f42184a = c0Var2;
                    this.b = 1;
                    obj = cVar.p(zN4, iC, BusinessLine.Food, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c0Var = c0Var2;
                } else {
                    zBooleanValue = false;
                    c0Var = c0Var2;
                }
                c0Var.e4 = zBooleanValue;
                c0Var2.c4 = false;
                c0Var2.d4 = false;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        c0Var = this.f42184a;
        kotlin.l.b(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        c0Var.e4 = zBooleanValue;
        c0Var2.c4 = false;
        c0Var2.d4 = false;
        return Unit.f87273a;
    }
}
