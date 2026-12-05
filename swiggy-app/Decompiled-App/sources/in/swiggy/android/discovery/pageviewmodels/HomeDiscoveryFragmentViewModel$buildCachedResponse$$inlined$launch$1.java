package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42121a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Response f42122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f42123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1(kotlin.coroutines.d dVar, c0 c0Var, Response response, w wVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f42122c = response;
        this.f42123d = wVar;
        this.f42124e = eVar;
        this.f42125f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1 homeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1 = new HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1(dVar, this.b, this.f42122c, this.f42123d, this.f42124e, this.f42125f);
        homeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1.f42121a = obj;
        return homeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c0 c0Var = this.b;
        in.swiggy.android.commons.utils.p.c(c0Var.l3);
        c0Var.l3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$buildCachedResponse$lambda$0$$inlined$ioScope$1(null, c0Var, this.f42122c, this.f42123d, this.f42124e, this.f42125f), 2);
        return Unit.f87273a;
    }
}
