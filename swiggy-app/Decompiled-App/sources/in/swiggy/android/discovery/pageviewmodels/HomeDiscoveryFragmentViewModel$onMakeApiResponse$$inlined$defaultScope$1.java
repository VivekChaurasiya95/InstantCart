package in.swiggy.android.discovery.pageviewmodels;

import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42167a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f42168c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1(kotlin.coroutines.d dVar, c0 c0Var, in.swiggy.android.tejas.f fVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f42168c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1 homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1 = new HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1(dVar, this.b, this.f42168c);
        homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1.f42167a = obj;
        return homeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.tejas.f fVar = this.f42168c;
        this.b.getClass();
        try {
            kotlin.k kVar = Result.b;
            if (kotlin.jvm.internal.m.f87445d == null) {
                in.swiggy.android.commons.utils.gson.b bVar = new in.swiggy.android.commons.utils.gson.b();
                bVar.f31976a = new GsonBuilder().setPrettyPrinting().create();
                kotlin.jvm.internal.m.f87445d = bVar;
            }
            kotlin.jvm.internal.m.f87445d.c(fVar);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        return Unit.f87273a;
    }
}
