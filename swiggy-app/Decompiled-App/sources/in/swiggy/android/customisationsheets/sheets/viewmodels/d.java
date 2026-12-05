package in.swiggy.android.customisationsheets.sheets.viewmodels;

import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39239a;
    public final /* synthetic */ k b;

    public /* synthetic */ d(k kVar, int i2) {
        this.f39239a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws JSONException {
        String str;
        String str2;
        int i2 = this.f39239a;
        String str3 = "";
        k kVar = this.b;
        switch (i2) {
            case 0:
                String str4 = (String) obj;
                MenuItem menuItem = (MenuItem) obj2;
                str4.getClass();
                menuItem.getClass();
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar = kVar.f39254a;
                String string = kVar.b.getString(in.swiggy.android.composer.d.your_customisations);
                String str5 = menuItem.mId;
                str5.getClass();
                Restaurant restaurant = kVar.q;
                if (restaurant != null && (str = restaurant.mId) != null) {
                    str3 = str;
                }
                aVar.getClass();
                string.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(EntityTileTextContainer.TITLE, string);
                if (str4.equals("isp-explore-similar-carts-page")) {
                    jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str3);
                }
                jSONObject.put("step", RegionUtil.REGION_STRING_NA);
                aVar.f39206a.d(aVar.f39206a.q(str4, "click-close-customization-half-card", str5, "-", JSONObjectInstrumentation.toString(jSONObject)));
                break;
            default:
                String str6 = (String) obj;
                MenuItem menuItem2 = (MenuItem) obj2;
                str6.getClass();
                menuItem2.getClass();
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar2 = kVar.f39254a;
                String str7 = menuItem2.mId;
                str7.getClass();
                String string2 = kVar.b.getString(in.swiggy.android.composer.d.your_customisations);
                ArrayList arrayList = kVar.C;
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((in.swiggy.android.composer.feature.customisationsheets.data.a) it.next()).a());
                }
                List<List> listE0 = CollectionsKt.E0(arrayList2);
                Restaurant restaurant2 = kVar.q;
                if (restaurant2 != null && (str2 = restaurant2.mId) != null) {
                    str3 = str2;
                }
                aVar2.getClass();
                string2.getClass();
                listE0.getClass();
                JSONArray jSONArray = new JSONArray();
                for (List list : listE0) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put((String) it2.next());
                    }
                    jSONArray.put(jSONArray2);
                }
                JSONObject jSONObject2 = new JSONObject();
                if (str6.equals("isp-explore-similar-carts-page")) {
                    jSONObject2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str3);
                }
                jSONObject2.put(EntityTileTextContainer.TITLE, string2);
                jSONObject2.put("click", "Add new customisation");
                jSONObject2.put("step", RegionUtil.REGION_STRING_NA);
                jSONObject2.put("customization", jSONArray);
                aVar2.f39206a.d(aVar2.f39206a.q(str6, "click-customization-half-card", str7, "-", JSONObjectInstrumentation.toString(jSONObject2)));
                break;
        }
        return Unit.f87273a;
    }
}
