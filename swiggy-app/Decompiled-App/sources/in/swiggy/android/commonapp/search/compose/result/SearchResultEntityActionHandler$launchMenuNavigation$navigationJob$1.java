package in.swiggy.android.commonapp.search.compose.result;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1", f = "SearchResultEntityActionHandler.kt", l = {129}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31411a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f31412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f31413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f31414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItemV2Entity f31415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f31416g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1(p pVar, kotlinx.coroutines.d0 d0Var, n nVar, Function0 function0, MenuItemV2Entity menuItemV2Entity, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f31412c = d0Var;
        this.f31413d = nVar;
        this.f31414e = function0;
        this.f31415f = menuItemV2Entity;
        this.f31416g = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1(this.b, this.f31412c, this.f31413d, this.f31414e, this.f31415f, this.f31416g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31411a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            IFeatureFlags iFeatureFlags = this.b.f31668c;
            iFeatureFlags.getClass();
            long jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(500L, ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM), iFeatureFlags.getValue("delay_srp_to_menu"));
            this.f31411a = 1;
            if (kotlinx.coroutines.n.l(jU, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        boolean zA = p.a(this.b, this.f31412c, this.f31413d, this.f31414e);
        p pVar = this.b;
        if (zA) {
            kotlinx.coroutines.d0 d0Var = this.f31412c;
            n nVar = this.f31413d;
            MenuItemV2Entity menuItemV2Entity = this.f31415f;
            Map map = this.f31416g;
            Object obj2 = menuItemV2Entity.getData().getRestaurant().requestContexts;
            if (obj2 == null) {
                obj2 = EmptyList.f87280a;
            }
            HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj2));
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                mapE.put("nav_search_meta_" + str, (String) entry.getValue());
            }
            pVar.f31670e.c(mapE, "deeplink", menuItemV2Entity.getDeeplink());
            synchronized (pVar.n) {
                if (pVar.o.get(d0Var) == nVar) {
                    nVar.f31595c = false;
                }
            }
        } else {
            Object obj3 = pVar.n;
            kotlinx.coroutines.d0 d0Var2 = this.f31412c;
            n nVar2 = this.f31413d;
            synchronized (obj3) {
                if (pVar.o.get(d0Var2) == nVar2) {
                    nVar2.f31595c = false;
                }
            }
        }
        return Unit.f87273a;
    }
}
