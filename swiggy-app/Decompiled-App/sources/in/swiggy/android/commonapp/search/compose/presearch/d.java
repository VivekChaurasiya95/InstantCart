package in.swiggy.android.commonapp.search.compose.presearch;

import com.facebook.appevents.j;
import com.google.android.gms.ads.y;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.presearchquery.compose.factory.f;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f31401a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f31402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31403d;

    public d(in.swiggy.android.web.intentChooser.b bVar, k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar2) {
        kVar.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        this.f31401a = bVar;
        this.b = kVar;
        this.f31402c = iFeatureFlags;
        this.f31403d = kVar2;
    }

    public final h0 a(in.swiggy.android.compose.search.presearch.a aVar) throws JSONException {
        String str;
        String value;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar;
        List list = aVar.f36455a;
        IFeatureFlags iFeatureFlags = this.f31402c;
        int i2 = y.H(iFeatureFlags).b;
        String strG = androidx.compose.ui.unit.a.g();
        JSONObject jSONObjectPut = new JSONObject().put("flag", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
        string.getClass();
        try {
            JSONObject jSONObject = new JSONObject(string);
            jSONObject.put("trackingId", strG);
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            str = string2;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            str = string;
        }
        List list2 = list;
        if (i2 < 0) {
            i2 = 0;
        }
        List listW0 = CollectionsKt.w0(list2, i2);
        ArrayList arrayList = new ArrayList(b0.q(listW0, 10));
        int i3 = 0;
        for (Object obj : listW0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.compose.search.presearch.b bVar2 = (in.swiggy.android.compose.search.presearch.b) obj;
            String str2 = bVar2.f36456a;
            String str3 = bVar2.f36456a;
            str3.getClass();
            arrayList.add(new PreSearchQueryItem(str2, "Restaurant", false, new CTA(defpackage.w.k("swiggy://search?query=", URLEncoder.encode(str3)), bVar2.f36456a, "deeplink", null, null, null, null, null, null, null, null, null, 4088, null), new AnalyticsData("presearch", bVar2.f36456a, str, "impression-recent-search-widget", "click-recent-search-suggestion", Integer.valueOf(i3), null, null, 192, null), null, null, null, 224, null));
            i3 = i4;
        }
        if (arrayList.isEmpty()) {
            bVar = null;
        } else {
            if (j.O(iFeatureFlags.getValue("xp_food_ai_search"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                value = this.f31403d.getString(m.recently_searched_restaurants);
            } else {
                value = iFeatureFlags.getValue("recent_searches_title");
                if (value == null) {
                    value = "RECENTLY SEARCHED RESTAURANTS";
                }
            }
            bVar = new in.swiggy.android.tejas.feature.listing.presearchquery.model.b(new in.swiggy.android.tejas.feature.listing.presearchquery.model.a("search_recent", value, PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES, arrayList.size(), 1, arrayList, null, null, true, null, null, null, 0, 7872), "null");
        }
        if (bVar != null) {
            h hVar = new h(0, 1, "presearch", false, o0.b(new Pair(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class), "VARIANT_V2")), null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554408);
            l0 l0Var = new l0(22);
            in.swiggy.android.web.intentChooser.b bVar3 = this.f31401a;
            in.swiggy.android.widget.presearchquery.compose.factory.c cVarA = f.a(bVar, hVar, (in.swiggy.android.widget.presearchquery.compose.factory.k) bVar3.f68557c, (in.swiggy.android.analytics.interfaces.a) bVar3.b, this.b, null, null, l0Var, null, 192);
            if (cVarA != null) {
                return new h0(cVarA.p, new b(cVarA, 1), new FoodPreSearchRecentWidgetFactory$create$2(0, cVarA, in.swiggy.android.widget.presearchquery.compose.factory.c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
            }
        }
        return null;
    }
}
