package in.swiggy.android.widget.dynamic.banner.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicBannerEntity f71083a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f71084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f71085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f71086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f71087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f71089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f71090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f71091j;

    public a(DynamicBannerEntity dynamicBannerEntity, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str, in.swiggy.android.analytics.interfaces.a aVar3, j jVar, i iVar, b2 b2Var, Function0 function0) {
        String link;
        dynamicBannerEntity.getClass();
        aVar3.getClass();
        jVar.getClass();
        iVar.getClass();
        b2Var.getClass();
        function0.getClass();
        this.f71083a = dynamicBannerEntity;
        this.b = aVar3;
        this.f71084c = jVar;
        this.f71085d = iVar;
        this.f71086e = b2Var;
        this.f71087f = function0;
        CTA action = dynamicBannerEntity.getAction();
        boolean z = false;
        if (action != null && (link = action.getLink()) != null && link.length() > 0) {
            z = true;
        }
        this.f71088g = z;
        Lazy lazy = LazyKt.lazy(new s(this, 13));
        this.f71090i = lazy;
        this.f71091j = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.dynamic.banner.compose.kit.b(str, aVar, aVar2, (in.swiggy.dls.componentkit.eatapp.datamodel.a) lazy.getF87262a())));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f71091j;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        CTA action;
        String link;
        bVar.getClass();
        if (!((Boolean) this.f71087f.invoke()).booleanValue() || !(bVar instanceof in.swiggy.android.widget.dynamic.banner.compose.kit.a) || (action = this.f71083a.getAction()) == null || (link = action.getLink()) == null) {
            return;
        }
        if (StringsKt.T(link)) {
            link = null;
        }
        String str = link;
        if (str != null) {
            this.f71086e.f69854a.a(new h1("deeplink", str, null, null, null, null, null, this.f71087f, 124));
        }
    }

    public final e g(String str) {
        return new e(str, j.b(this.f71084c, false, null, null, false, false, 511), i.c(this.f71085d, 0, false, null, false, 31));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        String name;
        String context;
        if (this.f71089h) {
            return;
        }
        this.f71089h = true;
        DynamicBannerEntity dynamicBannerEntity = this.f71083a;
        String str = "";
        try {
            AnalyticsData analyticsData = dynamicBannerEntity.getAnalyticsData();
            JSONObject jSONObject = (analyticsData == null || (context = analyticsData.getContext()) == null) ? null : new JSONObject(context);
            if (jSONObject != null) {
                jSONObject.put("ctaAvailable", String.valueOf(this.f71088g));
            }
            String string = jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null;
            if (string != null) {
                str = string;
            }
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        String str2 = str;
        AnalyticsData analyticsData2 = dynamicBannerEntity.getAnalyticsData();
        String screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        AnalyticsData analyticsData3 = dynamicBannerEntity.getAnalyticsData();
        String impressionObjectName = analyticsData3 != null ? analyticsData3.getImpressionObjectName() : null;
        AnalyticsData analyticsData4 = dynamicBannerEntity.getAnalyticsData();
        this.b.a(this.b.q(screenName, impressionObjectName, "", String.valueOf(analyticsData4 != null ? analyticsData4.getPosition() : null), str2));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
    }
}
