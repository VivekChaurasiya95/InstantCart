package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final y0 Companion = new y0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.scenefloatingwidget.model.b f46515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f46516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f46517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f46519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f46520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f46522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f46523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f46524m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public z0(in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.analytics.interfaces.a aVar) {
        ?? arrayList;
        bVar.getClass();
        businessLine.getClass();
        cVar.getClass();
        hVar.getClass();
        gVar.getClass();
        pVar.getClass();
        aVar.getClass();
        this.f46515d = bVar;
        this.f46516e = hVar;
        this.f46517f = gVar;
        this.f46518g = aVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f46520i = mutableLiveData;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.a aVarA = bVar.a();
        String strE = aVarA.e();
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarD = aVarA.d();
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.a aVar2 = cVarD != null ? new in.swiggy.dls.do_component_kit.toptoolbarwidget.model.a(cVarD.b(), cVarD.a()) : null;
        ArrayList<in.swiggy.android.tejas.feature.scenefloatingwidget.model.d> arrayListF = aVarA.f();
        if (arrayListF != null) {
            arrayList = new ArrayList(kotlin.collections.b0.q(arrayListF, 10));
            for (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar : arrayListF) {
                String strC = dVar.c();
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.e eVarF = dVar.f();
                String strD = (eVarF == null || (strD = eVarF.a()) == null) ? dVar.d() : strD;
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarB = dVar.b();
                arrayList.add(new in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d(strC, strD, cVarB != null ? new in.swiggy.dls.do_component_kit.toptoolbarwidget.model.a(cVarB.b(), cVarB.a()) : null));
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        mutableLiveData.postValue(new in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c(strE, aVar2, arrayList, this.f46516e, this.f46517f, new w0(this, 0), new x0(this, 0), new w0(this, 1), new x0(this, 1), new w0(this, 2)));
        S3();
    }

    public final String R3(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                return str == null ? "{}" : str;
            }
        }
        jSONObject.put("pin", this.f46521j);
        jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.f46523l);
        jSONObject.put("table_id", this.f46522k);
        jSONObject.put("user-name", this.f46524m);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final void S3() {
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar = this.f46515d;
        try {
            in.swiggy.android.analytics.interfaces.a aVar = this.f46518g;
            AnalyticsData analyticsDataB = bVar.a().b();
            String screenName = analyticsDataB != null ? analyticsDataB.getScreenName() : null;
            AnalyticsData analyticsData = bVar.getAnalyticsData();
            String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
            AnalyticsData analyticsDataB2 = bVar.a().b();
            String value = analyticsDataB2 != null ? analyticsDataB2.getValue() : null;
            AnalyticsData analyticsDataB3 = bVar.a().b();
            this.f46518g.a(aVar.f(1, screenName, impressionObjectName, value, R3(analyticsDataB3 != null ? analyticsDataB3.getContext() : null)));
        } catch (Exception unused) {
        }
    }
}
