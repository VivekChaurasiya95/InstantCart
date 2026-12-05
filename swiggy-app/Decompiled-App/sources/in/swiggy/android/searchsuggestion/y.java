package in.swiggy.android.searchsuggestion;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.searchsuggestion.utils.NudgeCategory;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.mvvm.recyclerview.adapter.f {
    public final ObservableField A;
    public final ObservableField B;
    public final String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestionnudge.model.b f64218a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f64219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f64220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f64221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f64223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f64224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnalyticsData f64225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestionnudge.model.a f64226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f64227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f64228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f64229m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableBoolean r;
    public final Lazy s;
    public final ObservableInt t;
    public final ObservableInt u;
    public final ObservableField v;
    public final ObservableField w;
    public String x;
    public String y;
    public SearchEntryPoint z;

    public y(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar, int i2, BusinessLine businessLine) {
        bVar.getClass();
        businessLine.getClass();
        this.f64218a = bVar;
        this.b = i2;
        this.f64219c = businessLine;
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVarA = bVar.a();
        this.f64226j = aVarA;
        this.f64227k = aVarA.g();
        this.f64228l = aVarA.a();
        this.f64229m = p0.e(new Pair("widgetId", bVar.getWidgetId()));
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.n = new ObservableField(textColor);
        this.o = new ObservableField(textColor);
        this.p = new ObservableInt();
        this.q = new ObservableInt();
        this.r = new ObservableBoolean(false);
        this.s = LazyKt.lazy(new q(this, 1));
        this.t = new ObservableInt();
        this.u = new ObservableInt();
        this.v = new ObservableField();
        this.w = new ObservableField();
        this.x = "";
        this.y = "";
        this.z = SearchEntryPoint.FOOD;
        this.A = new ObservableField("");
        this.B = new ObservableField();
        this.C = "SearchSuggestionNudgeViewModel";
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01b5 A[Catch: Exception -> 0x01bb, TRY_LEAVE, TryCatch #3 {Exception -> 0x01bb, blocks: (B:49:0x0175, B:51:0x0179, B:57:0x0193, B:58:0x01b1, B:60:0x01b5, B:54:0x0180), top: B:86:0x0175, inners: #0 }] */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String str;
        g gVar;
        String upperCase;
        in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVar = this.f64226j;
        String strD = aVar.d();
        Object objB = null;
        if (strD != null) {
            this.p.f(com.facebook.appevents.internal.e.Q(strD, 0));
            in.swiggy.android.mvvm.services.k kVar = this.f64220d;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            this.q.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            this.r.f(true);
        }
        String strF = aVar.f();
        if (strF != null) {
            this.o.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
        }
        in.swiggy.android.mvvm.services.k kVar2 = this.f64220d;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
        this.u.f(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.t.f(i.bg_search_nudge_suggestion_result);
        String strE = aVar.e();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f64221e;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        BusinessLine businessLine = this.f64219c;
        HashMap map = this.f64229m;
        this.v.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).y(iN, iN, strE, false, businessLine, map));
        in.swiggy.android.mvvm.services.k kVar3 = this.f64220d;
        if (kVar3 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f64221e;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.w.f(((in.swiggy.android.commons.utils.contextservice.b) cVar2).y(iN2, iN2, aVar.b(), false, this.f64219c, map));
        int i2 = this.b;
        new in.swiggy.android.analytics.attribution.b("presearch", "NUDGE_CARD", this.y, "auto_suggest", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(i2), null, null, this.x, null, null, null, null, null, null, null, null, 16347), 32);
        String str2 = this.x;
        ObservableField observableField = this.A;
        String str3 = "";
        try {
            str = str2;
            try {
                String str4 = this.y;
                String str5 = (String) observableField.b;
                String str6 = str5 == null ? "" : str5;
                String strName = this.z.name();
                String str7 = (String) observableField.b;
                String str8 = str7 == null ? "" : str7;
                RequestContextMetadata contextMetadata = this.f64218a.getContextMetadata();
                String strQ = in.swiggy.android.dish.dishviewmodels.h0.q(new in.swiggy.android.searchsuggestion.commons.e(str4, str, str6, strName, null, str8, contextMetadata != null ? contextMetadata.getRequestId() : null, null, null, null, 912));
                String strA = aVar.a();
                if (strA != null) {
                    upperCase = strA.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                } else {
                    upperCase = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(strQ);
                    jSONObject.put("nudgeBU", upperCase);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str3 = string;
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
                    str3 = strQ;
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = str2;
        }
        this.f64225i = new AnalyticsData("presearch", str, str3, "impressions-nudge-card", "click-nudge-card", Integer.valueOf(i2 + 1), null, null, 128, null);
        IFeatureFlags iFeatureFlags = this.f64224h;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("android_nudge_suggestion_lottie");
        try {
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            if (value == null || StringsKt.T(value)) {
                gVar = (g) objB;
                if (gVar == null) {
                    gVar = new g();
                }
            } else {
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    objB = rVar2.b(value, g.Companion.serializer());
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                }
                gVar = (g) objB;
                if (gVar == null) {
                    gVar = new g();
                }
            }
        } catch (Exception unused3) {
            gVar = new g();
        }
        NudgeCategory.Companion.getClass();
        this.B.f(x.f64217a[in.swiggy.android.searchsuggestion.utils.a.a(this.f64228l).ordinal()] == 1 ? gVar.b : gVar.f64181a);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f64222f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f64225i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String link;
        CTA ctaC = this.f64226j.c();
        if (ctaC != null) {
            super.onClick();
            String link2 = ctaC.getLink();
            String link3 = ctaC.getLink();
            if ((link3 != null && StringsKt.K(link3, "swiggy://search", false)) || ((link = ctaC.getLink()) != null && StringsKt.K(link, "swiggy://explore", false))) {
                if (link2 == null) {
                    link2 = "";
                }
                link2 = defpackage.w.m(link2, StringsKt.K(link2, "?", false) ? "&" : "?", "submitAction=AS_NUDGE_CARD");
            }
            in.swiggy.android.listingkit.interfaces.k kVar = this.f64223g;
            if (kVar != null) {
                in.swiggy.android.listingkit.interfaces.k.v(kVar, ctaC.getType(), link2, null, 4);
            } else {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
        }
    }
}
