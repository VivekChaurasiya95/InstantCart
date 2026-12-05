package in.swiggy.android.commonapp.search.compose.suggestion;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.compose.search.core.SearchSubmitSource;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31745a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f31746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f31747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f31748e;

    public a(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, a0 a0Var) {
        aVar.getClass();
        b2Var.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        a0Var.getClass();
        this.f31745a = aVar;
        this.b = b2Var;
        this.f31746c = sharedPreferences;
        this.f31747d = bVar;
        this.f31748e = a0Var;
    }

    public static String a(String str, String str2, String str3) {
        return StringsKt.K(str, "swiggy://stores/go", false) ? str : b(str, str2, str3);
    }

    public static String b(String str, String str2, String str3) {
        return com.airbnb.lottie.compose.a.n(str, StringsKt.K(str, "?", false) ? "&" : "?", str2, "=", str3);
    }

    public final void c(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar, q qVar) {
        String link;
        String link2;
        String strB;
        CTA ctaC = bVar.a().c();
        if (ctaC == null) {
            return;
        }
        d(bVar, qVar, false);
        a0 a0Var = this.f31748e;
        this.f31745a.k(new in.swiggy.android.analytics.attribution.b(a0Var.f31750c, "NUDGE_CARD", qVar.b, "auto_suggest", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(qVar.f31799e), null, null, qVar.f31796a, null, null, null, null, null, null, null, null, 16347), 32));
        String str = a0Var.f31750c;
        str.getClass();
        if ((str.equals("explore") || str.equals("presearch")) && (((link = ctaC.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = ctaC.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
            String link3 = ctaC.getLink();
            if (link3 == null) {
                link3 = "";
            }
            strB = b(link3, "submitAction", "AS_NUDGE_CARD");
        } else {
            strB = ctaC.getLink();
        }
        this.b.f69854a.a(new h1(ctaC.getType(), strB, null, null, null, null, null, null, 252));
    }

    public final void d(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar, q qVar, boolean z) {
        String upperCase;
        String str = qVar.f31797c;
        a0 a0Var = this.f31748e;
        String str2 = a0Var.f31750c;
        String str3 = z ? "impressions-nudge-card" : "click-nudge-card";
        String str4 = qVar.f31796a;
        int i2 = qVar.f31799e + 1;
        String str5 = "";
        try {
            String str6 = qVar.b;
            String strName = a0Var.b.name();
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            String strQ = h0.q(new in.swiggy.android.searchsuggestion.commons.e(str6, str4, str, strName, null, str, contextMetadata != null ? contextMetadata.getRequestId() : null, null, null, null, 912));
            String strA = bVar.a().a();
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
                str5 = string;
            } catch (JSONException e2) {
                in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
                str5 = strQ;
            }
        } catch (Exception unused) {
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f31745a.s(str2, str3, str4, i2, str5, p0.c());
        in.swiggy.android.analytics.interfaces.a aVar = this.f31745a;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    public final void e(in.swiggy.android.tejas.feature.restaurant.model.a aVar, q qVar, boolean z) {
        a0 a0Var = this.f31748e;
        String str = a0Var.f31750c;
        String str2 = z ? "impression-show-all-cta" : "click-show-all-cta";
        String strD = aVar.d();
        StringBuilder sb = new StringBuilder();
        Iterator it = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, strD, "{{", "}}").iterator();
        while (it.hasNext()) {
            sb.append(((in.swiggy.android.tejas.feature.listing.removefilter.model.h) it.next()).a());
        }
        in.swiggy.android.analytics.gtm.c cVarF = this.f31745a.f(9999, str, str2, sb.toString(), in.swiggy.android.searchutils.c.b(in.swiggy.android.searchutils.c.m("{}", "categoryPage", a0Var.b.name()), "asTab", qVar.f31797c));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f31745a;
        if (z) {
            aVar2.a(cVarF);
        } else {
            aVar2.d(cVarF);
        }
    }

    public final void f(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar, q qVar, boolean z) {
        a0 a0Var = this.f31748e;
        in.swiggy.android.analytics.gtm.c cVarF = this.f31745a.f(9999, a0Var.f31750c, z ? "impression-as-tooltip" : "click-as-tooltip", aVar.b(), h0.q(new in.swiggy.android.searchsuggestion.commons.e(qVar.b, qVar.f31796a, null, a0Var.b.name(), null, qVar.f31797c, null, null, null, null, 960)));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f31745a;
        if (z) {
            aVar2.a(cVarF);
        } else {
            aVar2.d(cVarF);
        }
    }

    public final void g(in.swiggy.android.tejas.feature.search.suggestions.model.b bVar, q qVar, SRPSourceScreen sRPSourceScreen) {
        String link;
        String link2;
        String strM = bVar.M();
        if (strM == null) {
            strM = "NULL";
        }
        com.facebook.appevents.internal.e.P(this.f31746c, "SEARCH_TYPE", strM);
        CTA ctaP = bVar.p();
        if (ctaP == null) {
            Function1 function1 = qVar.f31800f;
            String strS = bVar.S();
            String str = strS == null ? "" : strS;
            String strS2 = bVar.S();
            function1.invoke(new a1(str, StringsKt.u0(strS2 != null ? strS2 : "").toString(), sRPSourceScreen == SRPSourceScreen.ENTER ? SearchSubmitSource.Ime : SearchSubmitSource.Suggestion, qVar.b, false));
            return;
        }
        String type = ctaP.getType();
        SuggestionsType suggestionsTypeT = bVar.T();
        String str2 = qVar.b;
        String link3 = ctaP.getLink();
        String strA = link3 != null ? link3 : "";
        if (StringsKt.K(strA, "swiggy://stores/instamart?v=1", false)) {
            strA = a(strA, "entryId", str2);
        } else if (StringsKt.K(strA, "swiggydiners://", false)) {
            this.f31747d.k("do_page_load_rn_srp_load", p0.i(new Pair("source", "native_suggestions")));
            strA = a(strA, "randomTrackingId", str2);
        } else {
            String str3 = this.f31748e.f31750c;
            str3.getClass();
            if ((str3.equals("explore") || str3.equals("presearch")) && (((link = ctaP.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = ctaP.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
                strA = a(strA, "randomTrackingId", str2);
                if (suggestionsTypeT == SuggestionsType.SUGGESTION_TYPE_DINEOUT_RESTAURANT || suggestionsTypeT == SuggestionsType.SUGGESTION_TYPE_DINEOUT_OTHER) {
                    strA = a(strA, "submitAction", "SUGGESTION");
                } else if (sRPSourceScreen == SRPSourceScreen.ENTER) {
                    strA = a(strA, "submitAction", "ENTER");
                }
            }
        }
        this.b.f69854a.a(new h1(type, strA, null, null, null, null, null, null, 244));
    }
}
