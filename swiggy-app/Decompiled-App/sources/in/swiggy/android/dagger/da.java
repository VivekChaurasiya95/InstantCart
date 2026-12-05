package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes4.dex */
public abstract class da implements dagger.internal.e {
    public static in.swiggy.android.tejas.commons.transformers.c a(fa faVar) {
        faVar.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).f40075g.get();
        com.facebook.appevents.internal.e.i(cVar);
        return cVar;
    }

    public static in.swiggy.android.tejas.commons.transformers.c b(fa faVar) {
        faVar.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).N.get();
        com.facebook.appevents.internal.e.i(cVar);
        return cVar;
    }

    public static in.swiggy.android.mvvm.h c(i iVar) {
        iVar.getClass();
        in.swiggy.android.mvvm.h hVar = new in.swiggy.android.mvvm.h();
        hVar.f57550a = iVar;
        return hVar;
    }

    public static Map d(fa faVar) {
        faVar.getClass();
        in.swiggy.android.tejas.feature.listing.o oVarQ = ((o6) faVar).Q();
        in.swiggy.android.tejas.feature.listing.error.b bVar = new in.swiggy.android.tejas.feature.listing.error.b();
        in.swiggy.android.tejas.e eVar = new in.swiggy.android.tejas.e();
        in.swiggy.android.tejas.feature.listing.r.Companion.getClass();
        return kotlin.collections.p0.g(new Pair("ListingTransformer", oVarQ), new Pair(in.swiggy.android.tejas.feature.listing.error.b.TAG, bVar), new Pair(in.swiggy.android.tejas.e.TAG, eVar));
    }

    public static IFeatureFlags e(u6 u6Var) {
        Object obj = u6Var.f40391a.get();
        obj.getClass();
        return (IFeatureFlags) obj;
    }

    public static in.swiggy.android.commonapp.search.compose.result.filters.b f(Context context, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.smart_filters.repository.a aVar2) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        context.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        jVar.getClass();
        com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(jVar, sharedPreferences, cVar, context);
        return new in.swiggy.android.commonapp.search.compose.result.filters.b(aVar, kVar, cVar, sharedPreferences, jVar, context, iVar, new in.swiggy.android.commonapp.search.compose.result.filters.e(aVar2, iVar));
    }

    public static SearchEntryPoint g(SearchRoute searchRoute) {
        searchRoute.getClass();
        in.swiggy.android.searchutils.a aVar = SearchEntryPoint.Companion;
        String str = searchRoute.b;
        aVar.getClass();
        SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str);
        com.facebook.appevents.internal.e.i(searchEntryPointA);
        return searchEntryPointA;
    }

    public static w9 h(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        return new w9(bVar, 1);
    }

    public static in.swiggy.android.commonapp.search.compose.suggestion.w i() {
        return new in.swiggy.android.commonapp.search.compose.suggestion.w(new in.swiggy.android.commonapp.search.compose.suggestion.u(in.swiggy.android.viewmodelfactoryutils.h.error_generic, in.swiggy.android.commonsui.ui.n.misc_error_title, in.swiggy.android.commonsui.ui.n.misc_error_message), new in.swiggy.android.commonapp.search.compose.suggestion.u(in.swiggy.android.commonsui.ui.h.error_descriptive, in.swiggy.android.commonsui.ui.n.connection_error_title, in.swiggy.android.commonsui.ui.n.network_not_available_message), in.swiggy.android.commonsui.ui.f.v3_error_color, new in.swiggy.android.commonapp.search.compose.suggestion.v(in.swiggy.android.commonsui.ui.n.retry, in.swiggy.android.commonsui.ui.f.error_button_color), new in.swiggy.android.commonapp.search.compose.suggestion.t());
    }

    public static in.swiggy.android.commonapp.search.compose.suggestion.z j() {
        return new in.swiggy.android.commonapp.search.compose.suggestion.z(kotlin.collections.z.c(MarketPlaces.FOOD.getMarketplace()));
    }

    public static in.swiggy.android.dodineoutwidgets.analytics.a k(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        return new in.swiggy.android.dodineoutwidgets.analytics.a(str, str2, str3, (in.swiggy.android.dataencryption.c) null);
    }
}
