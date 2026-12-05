package in.swiggy.android.mvvm.home.viewmodel;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57727a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.groupcart.c f57728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f57729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f57730e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1(kotlin.coroutines.d dVar, w wVar, in.swiggy.android.feature.groupcart.c cVar, boolean z, String str) {
        super(2, dVar);
        this.b = wVar;
        this.f57728c = cVar;
        this.f57729d = z;
        this.f57730e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1 homeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1 = new HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1(dVar, this.b, this.f57728c, this.f57729d, this.f57730e);
        homeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1.f57727a = obj;
        return homeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.b;
        dagger.a aVar = wVar.Y2;
        if (aVar == null) {
            Intrinsics.l("groupCartAnalyticsHandler");
            throw null;
        }
        in.swiggy.grouporder.analytics.a aVar2 = (in.swiggy.grouporder.analytics.a) aVar.get();
        Gson gson = new Gson();
        boolean zN5 = wVar.N5();
        boolean z = wVar.s.b;
        boolean zC = this.f57728c.c();
        boolean z2 = wVar.u3.b;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = wVar.b4;
        String json = GsonInstrumentation.toJson(gson, new in.swiggy.android.feature.groupcart.d(this.f57729d, zN5, z, zC, z2, fVar != null && fVar.a().b, this.f57730e));
        json.getClass();
        aVar2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f84381a;
        aVar3.a(aVar3.g("ux4-home-page", "group-cart-visibility-condition", json, "-"));
        return Unit.f87273a;
    }
}
