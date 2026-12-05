package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$showDynamicWidget$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {1609}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeDiscoveryFragmentViewModel$showDynamicWidget$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f42180a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42181c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$showDynamicWidget$1(c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42181c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeDiscoveryFragmentViewModel$showDynamicWidget$1(this.f42181c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$showDynamicWidget$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        c0 c0Var;
        boolean z;
        c0 c0Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            c0Var = this.f42181c;
            if (!c0Var.p && !c0Var.K4()) {
                in.swiggy.android.feature.home.c cVar = c0Var.a4;
                if (cVar != null) {
                    String str = c0Var.t;
                    c0Var.u4();
                    int iC = c0Var.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                    this.f42180a = c0Var;
                    this.b = 1;
                    Object objN = in.swiggy.android.feature.home.c.n(cVar, str, 0, iC, null, false, this, 24);
                    if (objN == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objN;
                    c0Var2 = c0Var;
                } else {
                    z = false;
                }
                c0Var.f4 = z;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        c0Var2 = this.f42180a;
        kotlin.l.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c0Var = c0Var2;
        z = zBooleanValue;
        c0Var.f4 = z;
        return Unit.f87273a;
    }
}
