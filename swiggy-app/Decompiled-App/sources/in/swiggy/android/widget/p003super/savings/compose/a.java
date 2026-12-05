package in.swiggy.android.widget.p003super.savings.compose;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.restaurant.model.m;
import in.swiggy.android.tejas.feature.restaurant.model.n;
import in.swiggy.android.widget.compose.kit.b;
import in.swiggy.android.widget.compose.kit.o;
import kotlin.jvm.functions.Function0;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78761a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f78763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f78764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f78765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f78766g;

    public a(m mVar, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, int i2, Function0 function0) {
        aVar.getClass();
        this.f78761a = aVar;
        this.b = analyticsData;
        this.f78762c = i2;
        this.f78763d = function0;
        n nVarA = mVar.a();
        this.f78764e = nVarA;
        RequestContextMetadata contextMetadata = mVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        this.f78766g = i.d(i.a(new b("SuperPlanValidity".concat(requestId == null ? "" : requestId), nVarA.c(), x.t(x.t(nVarA.g(), "<del>", "<strike>", false), "</del>", "</strike>", false), nVarA.b(), nVarA.f(), nVarA.a().toString(), nVarA.e(), nVarA.d())));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78766g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(b bVar) {
        bVar.getClass();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() throws JSONException {
        if (((Boolean) this.f78763d.invoke()).booleanValue() && !this.f78765f) {
            this.f78765f = true;
            AnalyticsData analyticsData = this.b;
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
            JSONObject jSONObject = new JSONObject();
            n nVar = this.f78764e;
            jSONObject.put("state", nVar.c());
            jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, nVar.g());
            this.f78761a.a(this.f78761a.s(screenName, impressionObjectName, v.q(jSONObject), this.f78762c, "-", analyticsData != null ? analyticsData.getExtraData() : null));
        }
    }
}
