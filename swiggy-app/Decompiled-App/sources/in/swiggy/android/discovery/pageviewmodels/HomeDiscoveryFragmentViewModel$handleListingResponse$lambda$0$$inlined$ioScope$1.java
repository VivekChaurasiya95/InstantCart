package in.swiggy.android.discovery.pageviewmodels;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42147a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42148c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.feature.listing.l lVar, c0 c0Var) {
        super(2, dVar);
        this.b = lVar;
        this.f42148c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1 = new HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1(dVar, this.b, this.f42148c);
        homeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1.f42147a = obj;
        return homeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.b.i().isEmpty()) {
            c0 c0Var = this.f42148c;
            in.swiggy.android.analytics.interfaces.a aVarP4 = c0Var.p4();
            in.swiggy.android.mvvm.services.k kVar = c0Var.f42192e;
            String string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
            String string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
            String str = c0Var.t;
            String str2 = c0Var.u;
            str.getClass();
            str2.getClass();
            aVarP4.a(aVarP4.s(str, "impression-error-card", "-", 9999, in.swiggy.android.logging.error.b.a(string, string2, "miscellaneous_error", str2, null), null));
            in.swiggy.android.analytics.newrelic.b bVarT4 = c0Var.t4();
            HashMap map = new HashMap();
            map.put("error_type", "empty_home_page_cards");
            bVarT4.a("app_launch_apis_call_event", map);
        }
        return Unit.f87273a;
    }
}
