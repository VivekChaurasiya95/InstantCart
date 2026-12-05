package in.swiggy.android.commonapp.search.compose.result;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.dagger.w9;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w9 f31568a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.d f31569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.veg.b f31570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f31571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.accounts.instamart.a f31572f;

    public i0(w9 w9Var, SharedPreferences sharedPreferences, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.commonapp.search.compose.result.veg.b bVar, in.swiggy.android.searchcommons.emoji.a aVar, IFeatureFlags iFeatureFlags) {
        w9Var.getClass();
        sharedPreferences.getClass();
        dVar.getClass();
        bVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        SearchResultRequestAssemblerImpl$2 searchResultRequestAssemblerImpl$2 = new SearchResultRequestAssemblerImpl$2(1, aVar, in.swiggy.android.searchcommons.emoji.a.class, "decorate", "decorate(Ljava/lang/String;)Ljava/lang/String;", 0);
        in.swiggy.android.accounts.instamart.a aVar2 = new in.swiggy.android.accounts.instamart.a(2, iFeatureFlags);
        this.f31568a = w9Var;
        this.b = sharedPreferences;
        this.f31569c = dVar;
        this.f31570d = bVar;
        this.f31571e = searchResultRequestAssemblerImpl$2;
        this.f31572f = aVar2;
    }

    /* JADX WARN: Not initialized variable reg: 35, insn: 0x01ac: RETURN (r35 I:in.swiggy.android.compose.search.result.b0) A[SYNTHETIC] (LINE:1048), block:B:117:? */
    public final in.swiggy.android.compose.search.result.b0 a(in.swiggy.android.compose.search.result.g0 g0Var, in.swiggy.android.compose.search.result.b0 b0Var) {
        in.swiggy.android.compose.search.result.b0 b0Var2;
        String strC;
        Map mapO;
        String str;
        String str2;
        SharedPreferences sharedPreferences = this.b;
        in.swiggy.android.apputils.bottombar.d dVar = this.f31569c;
        g0Var.getClass();
        String str3 = g0Var.f36865c;
        SearchResultDeeplinkData searchResultDeeplinkData = g0Var.f36867e;
        SearchSubmitSource searchSubmitSource = g0Var.f36866d;
        if (str3 != null) {
            String str4 = !StringsKt.T(str3) ? str3 : null;
            if (str4 != null) {
                boolean z = searchSubmitSource == SearchSubmitSource.Route || searchResultDeeplinkData != null;
                String str5 = z ? g0Var.f36864a : g0Var.b;
                if (StringsKt.T(str5)) {
                    if ((b0Var != null ? b0Var.B : null) != null) {
                    }
                }
                try {
                    try {
                        in.swiggy.android.compose.search.contract.n nVarA = this.f31568a.a();
                        ListBuilder listBuilderB = kotlin.collections.z.b();
                        MarketPlaces marketPlaces = MarketPlaces.FOOD;
                        listBuilderB.add(k0.d(marketPlaces));
                        if (dVar.g()) {
                            listBuilderB.add(k0.d(MarketPlaces.INSTAMART));
                        }
                        if (dVar.f()) {
                            listBuilderB.add(k0.d(MarketPlaces.DINEOUT));
                        }
                        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                        String string = sharedPreferences.getString("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                        if (string == null) {
                            string = "";
                        }
                        List listJ = (com.facebook.appevents.j.O(string, false) && in.swiggy.android.accounts.utils.b.f29710f) ? kotlin.collections.a0.j(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID, OrderInfo.JOB_TYPE_INSTAMART) : EmptyList.f87280a;
                        boolean z2 = sharedPreferences.getBoolean("SWIGGY_DASH_AVAILABLE", false);
                        in.swiggy.android.clusterwidget.usecase.a aVar = this.f31570d.f31706f;
                        String strB = aVar.b(true);
                        String strC2 = aVar.c(true);
                        String str6 = aVar.f31295f;
                        try {
                            aVar.f31295f = null;
                            try {
                                if (b0Var != null) {
                                    return in.swiggy.android.compose.search.result.b0.a(b0Var, null, nVarA, z2, listJ, listBuilderA, null, null, null, null, null, null, null, false, strB, strC2, str6, null, false, 2029644571);
                                }
                                String str7 = (String) ((SearchResultRequestAssemblerImpl$2) this.f31571e).invoke(str5);
                                String str8 = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34578i : null;
                                String str9 = str8 == null ? "" : str8;
                                if (searchResultDeeplinkData == null || (strC = searchResultDeeplinkData.b) == null) {
                                    strC = k0.c(searchSubmitSource);
                                }
                                String str10 = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34572c : null;
                                String string2 = UUID.randomUUID().toString();
                                string2.getClass();
                                List listC = kotlin.collections.z.c(k0.d(marketPlaces));
                                String str11 = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34573d : null;
                                String str12 = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34574e : null;
                                String str13 = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34575f : null;
                                if (z) {
                                    Map mapC = searchResultDeeplinkData != null ? searchResultDeeplinkData.f34576g : null;
                                    if (mapC == null) {
                                        mapC = kotlin.collections.p0.c();
                                    }
                                    mapO = kotlin.collections.p0.o(mapC);
                                } else {
                                    mapO = null;
                                }
                                return new in.swiggy.android.compose.search.result.b0(str7, str9, nVarA, str4, strC, str10, z2, string2, true, listJ, listC, listBuilderA, str11, str12, str13, mapO, searchResultDeeplinkData != null ? searchResultDeeplinkData.f34577h : null, (searchResultDeeplinkData == null || (str2 = searchResultDeeplinkData.f34579j) == null) ? null : k0.a(str2), strB, strC2, str6, (searchResultDeeplinkData != null && searchResultDeeplinkData.f34580k) || g0Var.f36868f, (searchResultDeeplinkData == null || (str = searchResultDeeplinkData.f34581l) == null) ? null : k0.b(str), 1223688192);
                            } catch (Exception unused) {
                                return b0Var2;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    } catch (Exception unused3) {
                    }
                } catch (CancellationException e2) {
                    throw e2;
                }
            }
        }
        return null;
    }
}
