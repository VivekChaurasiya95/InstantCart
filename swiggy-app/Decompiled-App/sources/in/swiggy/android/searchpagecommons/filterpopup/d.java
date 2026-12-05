package in.swiggy.android.searchpagecommons.filterpopup;

import com.google.gson.JsonObject;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63833a = 0;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar) {
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AnalyticsData analyticsDataB;
        String string;
        String screenName;
        int i2 = this.f63833a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                n nVar = (n) obj;
                Boolean bool = (Boolean) obj3;
                bool.getClass();
                int iIntValue = ((Integer) obj4).intValue();
                if (nVar != null) {
                    AnalyticsData analyticsData = eVar.f63836d;
                    if (analyticsData != null) {
                        String strI = nVar.i();
                        strI.getClass();
                        try {
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("facetName", "Sort");
                            jsonObject.addProperty("facetValue", strI);
                            string = jsonObject.toString();
                            string.getClass();
                        } catch (JSONException e2) {
                            w.g(e2.getMessage());
                            string = "-";
                        }
                        analyticsDataB = analyticsData.copyWithModifiedValue(string);
                    } else {
                        analyticsDataB = null;
                    }
                    if (analyticsDataB == null) {
                        analyticsDataB = nVar.b();
                    }
                    if (analyticsDataB != null) {
                        eVar.b().d(eVar.b().f(iIntValue, analyticsDataB.getScreenName(), analyticsDataB.getClickObjectName(), analyticsDataB.getValue(), analyticsDataB.getContext()));
                    }
                    eVar.f63837e.invoke(nVar, eVar.f63835c, bool, Boolean.FALSE);
                }
                break;
            default:
                HashMap map = eVar.f63835c;
                n nVar2 = (n) obj;
                Facet facet = (Facet) obj2;
                Boolean bool2 = (Boolean) obj3;
                boolean zBooleanValue = bool2.booleanValue();
                ((Integer) obj4).getClass();
                if (!zBooleanValue) {
                    eVar.a();
                    in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = eVar.b;
                    if (eVar2 != null) {
                        ArrayList arrayList = new ArrayList();
                        if (facet != null) {
                            arrayList.add(facet);
                        }
                    }
                }
                if (facet != null) {
                    AnalyticsData analyticsData2 = eVar.f63836d;
                    if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
                        screenName = "";
                    }
                    AnalyticsData analyticsData3 = new AnalyticsData(screenName, facet.getId(), String.valueOf(zBooleanValue), null, null, null, null, null, 248, null);
                    eVar.b().d(eVar.b().f(9999, analyticsData3.getScreenName(), "click-one-benefit-drop-down-item", analyticsData3.getValue(), analyticsData3.getContext()));
                }
                eVar.f63837e.invoke(nVar2, map, bool2, Boolean.FALSE);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(e eVar, int i2) {
        this.b = eVar;
    }
}
