package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42126a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Response f42127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f42128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1(kotlin.coroutines.d dVar, c0 c0Var, Response response, w wVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f42127c = response;
        this.f42128d = wVar;
        this.f42129e = eVar;
        this.f42130f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1 = new HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1(dVar, this.b, this.f42127c, this.f42128d, this.f42129e, this.f42130f);
        homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1.f42126a = obj;
        return homeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c0 c0Var = this.b;
        c0Var.k4();
        in.swiggy.android.tejas.feature.discovery.homev2.b bVar = c0Var.F;
        if (bVar == null) {
            Intrinsics.l("discoveryManager");
            throw null;
        }
        Response response = this.f42127c;
        response.getClass();
        in.swiggy.android.tejas.f fVarC = bVar.c(response);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$0$$inlined$uiScope$1(null, fVarC, c0Var, this.f42128d, this.f42129e, this.f42130f), 2);
        return Unit.f87273a;
    }
}
