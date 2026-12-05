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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42155a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a f42157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f42158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42159f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1(kotlin.coroutines.d dVar, c0 c0Var, in.swiggy.android.tejas.feature.home.model.configs.a aVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f42156c = c0Var;
        this.f42157d = aVar;
        this.f42158e = eVar;
        this.f42159f = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 = new HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1(dVar, this.f42156c, this.f42157d, this.f42158e, this.f42159f);
        homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1.b = obj;
        return homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42155a;
        in.swiggy.android.tejas.feature.home.model.configs.a aVar = this.f42157d;
        c0 c0Var = this.f42156c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.tejas.feature.discovery.homev2.b bVar = c0Var.F;
            if (bVar == null) {
                Intrinsics.l("discoveryManager");
                throw null;
            }
            this.b = null;
            this.f42155a = 1;
            obj = bVar.b(aVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$0$$inlined$uiScope$1(null, c0Var, (in.swiggy.android.tejas.f) obj, this.f42158e, aVar, this.f42159f), 2);
        return Unit.f87273a;
    }
}
