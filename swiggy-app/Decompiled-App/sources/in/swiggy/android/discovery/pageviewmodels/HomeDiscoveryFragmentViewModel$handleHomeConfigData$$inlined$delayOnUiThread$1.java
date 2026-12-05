package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.mndutils.navigation.m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42140a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42141c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1(c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42141c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1 homeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1 = new HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1(this.f42141c, dVar);
        homeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1.b = obj;
        return homeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42140a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f42140a = 1;
            if (kotlinx.coroutines.n.l(150L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        c0 c0Var = this.f42141c;
        c0Var.C.setValue(new in.swiggy.android.commons.utils.l(new m0(new androidx.compose.ui.input.pointer.b0(c0Var, 4))));
        return Unit.f87273a;
    }
}
