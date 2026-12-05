package in.swiggy.android.searchresults;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64094a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f64094a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value;
        int i2 = this.f64094a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o0 o0Var = (o0) obj;
                ArrayList arrayList = o0Var.f63529j;
                String entryPointName = o0Var.t.getEntryPointName();
                entryPointName.getClass();
                return new in.swiggy.android.pagination.d(arrayList, entryPointName.equals(OrderInfo.JOB_TYPE_INSTAMART) ? BusinessLine.Instamart : BusinessLine.Food, new SearchResultVMProvider$paginationDelegate$2$1(0, o0Var, o0.class, "loadMore", "loadMore()V", 0), new SearchResultVMProvider$paginationDelegate$2$2(0, o0Var, o0.class, "retryDataHandler", "retryDataHandler()V", 0), null);
            case 1:
                o0 o0Var2 = (o0) obj;
                in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e(o0Var2.j(), SearchResultVMProvider$errorViewModelFactory$2$errorViewModelFactory$1.b, new SearchResultVMProvider$errorViewModelFactory$2$errorViewModelFactory$2(0, o0Var2, o0.class, "retryDataHandler", "retryDataHandler()V", 0));
                dagger.b bVar = o0Var2.U1;
                if (bVar != null) {
                    bVar.injectMembers(eVar);
                    return eVar;
                }
                Intrinsics.l("errorViewModelFactoryMembersInjector");
                throw null;
            case 2:
                o0 o0Var3 = (o0) obj;
                int i3 = SearchResultVMProvider$giftingErrorViewModelFactory$2$errorViewModelFactory$1.b;
                in.swiggy.android.viewmodelfactoryutils.error.g gVar = new in.swiggy.android.viewmodelfactoryutils.error.g(new in.swiggy.android.searchcommons.error.c(), null, new SearchResultVMProvider$giftingErrorViewModelFactory$2$errorViewModelFactory$2(0, o0Var3, o0.class, "retryDataHandler", "retryDataHandler()V", 0), o0Var3.j());
                dagger.a aVar = o0Var3.V1;
                if (aVar != null) {
                    ((dagger.b) aVar.get()).injectMembers(gVar);
                    return gVar;
                }
                Intrinsics.l("giftingErrorVmFactoryMembersInjector");
                throw null;
            case 3:
                o0 o0Var4 = (o0) obj;
                in.swiggy.android.viewmodelfactoryutils.error.l lVar = new in.swiggy.android.viewmodelfactoryutils.error.l(o0Var4.j(), SearchResultVMProvider$toingErrorViewModelFactory$2$errorViewModelFactory$1.b, new SearchResultVMProvider$toingErrorViewModelFactory$2$errorViewModelFactory$2(0, o0Var4, o0.class, "retryDataHandler", "retryDataHandler()V", 0));
                dagger.a aVar2 = o0Var4.W1;
                if (aVar2 != null) {
                    ((dagger.b) aVar2.get()).injectMembers(lVar);
                    return lVar;
                }
                Intrinsics.l("toingErrorVmFactoryMembersInjector");
                throw null;
            case 4:
                o0 o0Var5 = (o0) obj;
                o0Var5.w.invoke(z.f64141a);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var5), null, null, new SearchResultVMProvider$subscribeForLocationChange$1(o0Var5, null), 3);
                return Unit.f87273a;
            case 5:
                o0 o0Var6 = (o0) obj;
                return Boolean.valueOf(o0Var6.E3 && (value = o0Var6.E4().getValue("srp_store_config_update")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false)));
            case 6:
                return ((o0) obj).w4();
            case 7:
                return ((o0) obj).w4();
            case 8:
                return ((o0) obj).w4();
            case 9:
                o0 o0Var7 = (o0) obj;
                if (o0Var7.W2) {
                    Object obj2 = o0Var7.K4().get();
                    obj2.getClass();
                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                    in.swiggy.android.analytics.interfaces.a aVarK = o0Var7.k();
                    String strJ = o0Var7.j();
                    String str = o0Var7.F2;
                    if (str == null) {
                        str = "";
                    }
                    o0Var7.k().d(aVarK.s(strJ, "click-ai-search-no-result-retry-button", str, 9999, "", linkedHashMapI));
                    o0Var7.t5();
                }
                return Unit.f87273a;
            case 10:
                ((o0) obj).t5();
                return Unit.f87273a;
            case 11:
                o0 o0Var8 = (o0) obj;
                in.swiggy.android.listingkit.interfaces.k kVar = o0Var8.c0;
                if (kVar != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, "login", null, kotlin.collections.p0.e(new Pair("screen_name", o0Var8.j())), 2);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 12:
                return Boolean.valueOf(com.facebook.appevents.j.O(((o0) obj).E4().getValue("wp_item_decrement_menu_redirection_bug_fix"), false));
            case 13:
                o0 o0Var9 = (o0) obj;
                o0Var9.q.y();
                o0Var9.G2 = false;
                o0Var9.b4.invoke();
                return Unit.f87273a;
            case 14:
                o0 o0Var10 = (o0) obj;
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", new q(o0Var10, 4), new q(o0Var10, 10), new q(o0Var10, 11));
                dagger.b bVar2 = o0Var10.Z;
                if (bVar2 != null) {
                    bVar2.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            default:
                HashMap map = (HashMap) obj;
                return new in.swiggy.android.searchresults.shimmer.d((map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.interfaces.c.class)) : null) != WidgetVariant.VARIANT_IM_SHIMMER_WITHOUT_FILTERS);
        }
    }
}
