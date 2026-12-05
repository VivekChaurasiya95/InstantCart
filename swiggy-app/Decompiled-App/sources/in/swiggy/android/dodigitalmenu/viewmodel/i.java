package in.swiggy.android.dodigitalmenu.viewmodel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f46418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f46419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mndutils.interfaces.p f46420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.scenefloatingwidget.model.d f46421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AnalyticsData f46422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f46423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f46424m;
    public in.swiggy.android.dodigitalmenu.model.contextTrigger.a n;
    public String o;
    public String p;
    public String q;
    public String r;
    public boolean s;

    public i(in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.mndutils.interfaces.p pVar) {
        CTA ctaA;
        CTA ctaA2;
        bVar.getClass();
        cVar.getClass();
        aVar.getClass();
        str.getClass();
        hVar.getClass();
        gVar.getClass();
        pVar.getClass();
        this.f46415d = cVar;
        this.f46416e = aVar;
        this.f46417f = str;
        this.f46418g = hVar;
        this.f46419h = gVar;
        this.f46420i = pVar;
        ArrayList arrayListF = bVar.a().f();
        String link = null;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = arrayListF != null ? (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) CollectionsKt.firstOrNull(arrayListF) : null;
        this.f46421j = dVar;
        this.f46422k = bVar.a().b();
        this.f46423l = (dVar == null || (ctaA2 = dVar.a()) == null) ? null : ctaA2.getAnalytics();
        if (dVar != null && (ctaA = dVar.a()) != null) {
            link = ctaA.getLink();
        }
        this.f46424m = link;
    }

    public final in.swiggy.android.dodigitalmenu.model.contextTrigger.a R3() {
        CTA ctaA;
        CTA ctaA2;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarB;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarB2;
        String strB;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarB3;
        in.swiggy.android.dodigitalmenu.model.contextTrigger.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = this.f46421j;
        String strC = (dVar == null || (cVarB3 = dVar.b()) == null) ? null : cVarB3.c();
        String strA = (dVar == null || (cVarB2 = dVar.b()) == null || (strB = cVarB2.b()) == null) ? null : ((in.swiggy.android.commons.utils.contextservice.b) this.f46415d).A(BusinessLine.Dineout, strB);
        String strB2 = (dVar == null || (cVarB = dVar.b()) == null) ? null : cVarB.b();
        in.swiggy.android.dodigitalmenu.model.contextTrigger.a aVar2 = new in.swiggy.android.dodigitalmenu.model.contextTrigger.a(strB2 != null ? new in.swiggy.android.dls.imageloading.e(strB2, this.f46418g, this.f46419h) : null, strA, strC, !(strC == null || strC.length() == 0), (dVar == null || (ctaA2 = dVar.a()) == null) ? null : ctaA2.getLink(), (dVar == null || (ctaA = dVar.a()) == null) ? null : ctaA.getText(), dVar != null ? dVar.e() : null, new DmContextTriggerViewModel$asDataModel$1$1(0, this, i.class, "onTriggerClick", "onTriggerClick()V", 0));
        this.n = aVar2;
        return aVar2;
    }

    public final String S3(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                return str == null ? "{}" : str;
            }
        }
        jSONObject.put("pin", this.q);
        jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.o);
        jSONObject.put("table_id", this.p);
        jSONObject.put("user-name", this.r);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }
}
