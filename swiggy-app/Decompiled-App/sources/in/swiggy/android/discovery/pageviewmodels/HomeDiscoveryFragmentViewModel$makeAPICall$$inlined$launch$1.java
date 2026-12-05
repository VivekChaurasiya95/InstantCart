package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42152a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42154d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1(kotlin.coroutines.d dVar, c0 c0Var, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.b = c0Var;
        this.f42153c = eVar;
        this.f42154d = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1 homeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1 = new HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1(dVar, this.b, this.f42153c, this.f42154d);
        homeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1.f42152a = obj;
        return homeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c0 c0Var = this.b;
        in.swiggy.android.commons.utils.p.c(c0Var.k3);
        in.swiggy.koordinates.core.e eVar = this.f42153c;
        eVar.getClass();
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        String str = c0Var.j3.f61615l;
        long jA = c0Var.j4().a();
        in.swiggy.android.mndutils.e eVar2 = c0Var.C1;
        if (eVar2 == null) {
            Intrinsics.l("cacheClearHandler");
            throw null;
        }
        boolean zB = eVar2.b();
        String str2 = in.swiggy.android.apputils.x.f30426a;
        in.swiggy.android.mndutils.locationintelligence.a aVar = c0Var.i2;
        if (aVar != null) {
            c0Var.k3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1(null, c0Var, new in.swiggy.android.tejas.feature.home.model.configs.a(d2, d3, str, jA, zB, aVar.a(), c0Var.d4().b(c0Var.m3), c0Var.d4().c(c0Var.m3), c0Var.w4().f42293g ? "enabled" : "disabled"), this.f42153c, this.f42154d), 2);
            return Unit.f87273a;
        }
        Intrinsics.l("locationIntelligenceUseCase");
        throw null;
    }
}
