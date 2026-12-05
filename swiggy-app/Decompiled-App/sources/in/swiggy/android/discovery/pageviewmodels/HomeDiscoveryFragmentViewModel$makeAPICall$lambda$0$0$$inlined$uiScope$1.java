package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42160a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f42162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, c0 c0Var, in.swiggy.android.tejas.f fVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar, ApiSource apiSource) {
        super(2, dVar);
        this.f42161c = c0Var;
        this.f42162d = fVar;
        this.f42163e = eVar;
        this.f42164f = aVar;
        this.f42165g = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1 = new HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(dVar, this.f42161c, this.f42162d, this.f42163e, this.f42164f, this.f42165g);
        homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1.b = obj;
        return homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42160a;
        c0 c0Var = this.f42161c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.splashcommon.b bVar = c0Var.f42200m;
            if (bVar.f64514f) {
                kotlinx.coroutines.t tVar = bVar.f64511c;
                this.b = null;
                this.f42160a = 1;
                if (tVar.w(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        c0Var.V4(this.f42162d, this.f42163e, this.f42164f, this.f42165g);
        c0.R3(c0Var);
        return Unit.f87273a;
    }
}
