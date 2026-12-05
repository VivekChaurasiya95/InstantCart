package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42131a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f42132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f42133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f42134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42136g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.f fVar, c0 c0Var, w wVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar) {
        super(2, dVar);
        this.f42132c = fVar;
        this.f42133d = c0Var;
        this.f42134e = wVar;
        this.f42135f = eVar;
        this.f42136g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1 homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1 = new HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1(dVar, this.f42132c, this.f42133d, this.f42134e, this.f42135f, this.f42136g);
        homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1.b = obj;
        return homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42131a;
        in.swiggy.android.tejas.f fVar = this.f42132c;
        c0 c0Var = this.f42133d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.splashcommon.b bVar = c0Var.f42200m;
                if (bVar.f64514f) {
                    kotlinx.coroutines.t tVar = bVar.f64511c;
                    this.b = null;
                    this.f42131a = 1;
                    if (tVar.w(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                in.swiggy.android.mndutils.g gVarK4 = c0Var.k4();
                gVarK4.b = null;
                gVarK4.f57128c = null;
                gVarK4.f57129d = null;
                ApiSource apiSource = ApiSource.Others;
                in.swiggy.koordinates.core.e eVar = c0Var.d3;
                if (eVar != null) {
                    c0Var.O4(eVar, apiSource);
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        this.f42134e.invoke();
        c0Var.V4(fVar, this.f42135f, this.f42136g, ApiSource.Others);
        c0.R3(c0Var);
        in.swiggy.android.mndutils.g gVarK5 = c0Var.k4();
        gVarK5.b = null;
        gVarK5.f57128c = null;
        gVarK5.f57129d = null;
        return Unit.f87273a;
    }
}
