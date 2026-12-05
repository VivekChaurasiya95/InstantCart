package in.swiggy.android.compose.screen.host.usecase;

import android.text.Html;
import defpackage.w;
import in.swiggy.android.analytics.gtm.d;
import in.swiggy.android.analytics.gtm.e;
import in.swiggy.android.commonapp.search.compose.result.r;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.compose.screen.host.i3;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import in.swiggy.android.tejas.feature.restaurant.model.o;
import in.swiggy.android.tejas.superV2.collection.g;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35745a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f35746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f35747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f35748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f35750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f35752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f35753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f35754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f35755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f35756m;
    public g n;
    public String o;
    public final String p;

    public c(in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.analytics.impl.a aVar2, String str2, e eVar, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.repositories.interfaces.a aVar3, b2 b2Var, i3 i3Var) {
        aVar.getClass();
        str.getClass();
        aVar2.getClass();
        eVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        b2Var.getClass();
        i3Var.getClass();
        this.f35745a = aVar;
        this.b = str;
        this.f35746c = aVar2;
        this.f35747d = eVar;
        this.f35748e = bVar;
        this.f35749f = aVar3;
        this.f35750g = b2Var;
        this.f35751h = i3Var.o;
        this.f35752i = i3Var.p;
        this.f35753j = i3Var.x;
        this.f35754k = i.a(null);
        this.o = "";
        this.p = i3Var.v;
    }

    public static String j(String str) {
        return Html.fromHtml(x.t(x.t(str, "<del>", "<strike>", false), "</del>", "</strike>", false), 63).toString();
    }

    public final void a(g gVar) {
        o oVar;
        CTA ctaC;
        gVar.getClass();
        String str = this.o;
        if (str == null) {
            str = "";
        }
        g("click-join-one-expanded", str);
        in.swiggy.android.analytics.impl.a aVar = this.f35746c;
        aVar.getClass();
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).a();
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        if (!((f) this.f35749f).T() || (oVar = this.f35756m) == null || (ctaC = oVar.c()) == null) {
            return;
        }
        o oVar2 = this.f35756m;
        this.f35750g.f69854a.a(new e1(gVar, ctaC, oVar2 != null ? oVar2.b() : null, this.p));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        ArrayList<g> arrayListI;
        q0 q0Var = this.f35754k;
        in.swiggy.android.compose.screen.host.model.b bVar = (in.swiggy.android.compose.screen.host.model.b) q0Var.getValue();
        if (bVar == null) {
            return;
        }
        in.swiggy.android.analytics.impl.a aVar = this.f35746c;
        aVar.getClass();
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).b();
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        Object priceCommSubtitle = null;
        in.swiggy.android.compose.screen.host.model.b bVarA = in.swiggy.android.compose.screen.host.model.b.a(bVar, null, null, null, null, true, null, 959);
        q0Var.getClass();
        q0Var.l(null, bVarA);
        g("click-join-one-collapsed", j(bVar.f35286e) + " " + bVar.f35287f);
        o oVar = this.f35756m;
        i("impression-offer-callout", com.google.android.play.core.appupdate.b.v0(p.f(oVar != null ? oVar.j() : null)) ? "with_offer_callout" : "without_offer_callout");
        i("impression-swiggy-one-plan-half-card", "-");
        o oVar2 = this.f35756m;
        ArrayList arrayList = new ArrayList();
        if (oVar2 != null && (arrayListI = oVar2.i()) != null) {
            for (g gVar : arrayListI) {
                arrayList.add(p0.g(new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, gVar.getId()), new Pair("isRecommended", Boolean.valueOf(gVar.getIsRecommended())), new Pair("planPricePerMonth", gVar.getPriceComPerMonth()), new Pair("planTotalPrice", gVar.getPriceCommSubtitle())));
            }
        }
        String strC = m.t().c(o0.b(new Pair("plans", arrayList)));
        strC.getClass();
        i("impression-swiggy-one-plan-half-card-item", strC);
        in.swiggy.android.compose.screen.host.model.b bVar2 = (in.swiggy.android.compose.screen.host.model.b) q0Var.getValue();
        if (bVar2 != null) {
            o oVar3 = this.f35756m;
            String strK = oVar3 != null ? oVar3.k() : null;
            String str = strK == null ? "" : strK;
            o oVar4 = this.f35756m;
            String strL = oVar4 != null ? oVar4.l() : null;
            String str2 = strL == null ? "" : strL;
            o oVar5 = this.f35756m;
            String strE = oVar5 != null ? oVar5.e() : null;
            String str3 = strE == null ? "" : strE;
            g gVar2 = this.n;
            priceCommSubtitle = gVar2 != null ? gVar2.getPriceCommSubtitle() : null;
            priceCommSubtitle = in.swiggy.android.compose.screen.host.model.b.a(bVar2, str, str2, str3, priceCommSubtitle == null ? "" : priceCommSubtitle, true, null, 905);
        }
        q0Var.k(priceCommSubtitle);
    }

    public final void c(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.p) {
            in.swiggy.android.tejas.feature.restaurant.model.p pVar = (in.swiggy.android.tejas.feature.restaurant.model.p) listingCardEntity;
            CtaBehaviourType ctaBehaviourTypeA = pVar.a().a();
            if (ctaBehaviourTypeA == null) {
                ctaBehaviourTypeA = CtaBehaviourType.CTA_BEHAVIOUR_INVALID;
            }
            if (ctaBehaviourTypeA != CtaBehaviourType.CTA_BEHAVIOUR_INVALID) {
                return;
            }
            o oVarA = pVar.a();
            String str = this.f35751h;
            if (str == null) {
                str = this.f35752i;
            }
            in.swiggy.android.analytics.impl.a aVar = this.f35746c;
            aVar.getClass();
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).n(str);
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = pVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = pVar.getWidgetId();
            aVar2.getClass();
            this.f35755l = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            this.f35756m = pVar.a();
            String strJ = oVarA.j();
            String strG = oVarA.g();
            String strH = oVarA.h();
            ArrayList<g> arrayListI = oVarA.i();
            ArrayList arrayList = new ArrayList(b0.q(arrayListI, 10));
            for (g gVar : arrayListI) {
                String priceComm = gVar.getPriceComm();
                List listSplit$default = priceComm != null ? StringsKt__StringsKt.split$default(x.t(priceComm, "</del>", "", false), new String[]{"<del>"}, false, 0, 6, null) : null;
                String str2 = listSplit$default != null ? (String) CollectionsKt.W(0, listSplit$default) : null;
                String str3 = str2 == null ? "" : str2;
                String str4 = listSplit$default != null ? (String) CollectionsKt.W(1, listSplit$default) : null;
                String str5 = str4 == null ? "" : str4;
                String badgeText = gVar.getBadgeText();
                String str6 = badgeText == null ? "" : badgeText;
                String duration = gVar.getDuration();
                String str7 = duration == null ? "" : duration;
                String planFooter = gVar.getPlanFooter();
                String str8 = planFooter == null ? "" : planFooter;
                String planOfferHeaderText = gVar.getPlanOfferHeaderText();
                String str9 = planOfferHeaderText == null ? "" : planOfferHeaderText;
                String planOfferHeaderTextColor = gVar.getPlanOfferHeaderTextColor();
                String str10 = planOfferHeaderTextColor == null ? "" : planOfferHeaderTextColor;
                String planOfferHeaderBgColor = gVar.getPlanOfferHeaderBgColor();
                String str11 = planOfferHeaderBgColor == null ? "" : planOfferHeaderBgColor;
                boolean zV0 = com.google.android.play.core.appupdate.b.v0(gVar.getPlanOfferHeaderText());
                String badgeType = gVar.getBadgeType();
                arrayList.add(new in.swiggy.android.compose.screen.host.model.a(str6, str7, str3, str5, str8, str9, str10, str11, zV0, badgeType == null ? "" : badgeType, new r(7, this, gVar)));
            }
            in.swiggy.android.compose.screen.host.model.b bVar = new in.swiggy.android.compose.screen.host.model.b(strJ, strG, strH, arrayList, oVarA.f(), oVarA.d(), false, null, new PlanSelectorUseCase$handleEntity$2(0, this, c.class, "onButtonClick", "onButtonClick()V", 0), new PlanSelectorUseCase$handleEntity$3(0, this, c.class, "onOutsidePressed", "onOutsidePressed()V", 0));
            q0 q0Var = this.f35754k;
            q0Var.getClass();
            q0Var.l(null, bVar);
            if (this.f35753j) {
                f();
                b();
                return;
            }
            i("impression-join-one-collapsed", j(oVarA.f()) + " " + oVarA.d());
        }
    }

    public final void d() {
        this.n = null;
        q0 q0Var = this.f35754k;
        in.swiggy.android.compose.screen.host.model.b bVar = (in.swiggy.android.compose.screen.host.model.b) q0Var.getValue();
        if (bVar == null) {
            return;
        }
        o oVar = this.f35756m;
        String strG = oVar != null ? oVar.g() : null;
        if (strG == null) {
            strG = "";
        }
        o oVar2 = this.f35756m;
        String strH = oVar2 != null ? oVar2.h() : null;
        if (strH == null) {
            strH = "";
        }
        o oVar3 = this.f35756m;
        String strD = oVar3 != null ? oVar3.d() : null;
        String str = strD == null ? "" : strD;
        o oVar4 = this.f35756m;
        String strF = oVar4 != null ? oVar4.f() : null;
        in.swiggy.android.compose.screen.host.model.b bVarA = in.swiggy.android.compose.screen.host.model.b.a(bVar, strG, strH, strF == null ? "" : strF, str, false, null, 777);
        q0Var.getClass();
        q0Var.l(null, bVarA);
    }

    public final void e(g gVar) {
        in.swiggy.android.compose.screen.host.model.b bVarA;
        ArrayList arrayListI;
        String planOfferHeaderText = gVar.getPlanOfferHeaderText();
        if (planOfferHeaderText != null && planOfferHeaderText.length() != 0) {
            i("impression-half-card-header", "-");
        }
        this.n = gVar;
        o oVar = this.f35756m;
        int iIndexOf = (oVar == null || (arrayListI = oVar.i()) == null) ? 0 : arrayListI.indexOf(gVar);
        q0 q0Var = this.f35754k;
        in.swiggy.android.compose.screen.host.model.b bVar = (in.swiggy.android.compose.screen.host.model.b) q0Var.getValue();
        if (bVar != null) {
            String priceCommSubtitle = gVar.getPriceCommSubtitle();
            bVarA = in.swiggy.android.compose.screen.host.model.b.a(bVar, null, null, null, priceCommSubtitle == null ? "" : priceCommSubtitle, false, Integer.valueOf(iIndexOf), 863);
        } else {
            bVarA = null;
        }
        q0Var.k(bVarA);
        in.swiggy.android.compose.screen.host.model.b bVar2 = (in.swiggy.android.compose.screen.host.model.b) q0Var.getValue();
        if (bVar2 == null) {
            return;
        }
        g gVar2 = this.n;
        Pair pair = new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, gVar2 != null ? gVar2.getId() : null);
        g gVar3 = this.n;
        String strC = m.t().c(p0.g(pair, new Pair("planPrice", gVar3 != null ? gVar3.getPriceCommSubtitle() : null), new Pair("ctaText", w.m(j(bVar2.f35286e), " ", bVar2.f35287f))));
        this.o = strC;
        if (strC == null) {
            strC = "";
        }
        i("impression-join-one-expanded", strC);
        if (this.f35753j) {
            return;
        }
        String str = this.o;
        g("click-swiggy-one-plan-half-card-item", str != null ? str : "");
    }

    public final void f() {
        ArrayList arrayListI;
        o oVar = this.f35756m;
        g gVar = null;
        Object obj = null;
        gVar = null;
        if (oVar != null && (arrayListI = oVar.i()) != null) {
            for (Object obj2 : arrayListI) {
                if (((g) obj2).getIsRecommended()) {
                    obj = obj2;
                    break;
                }
            }
            gVar = (g) obj;
        }
        if (gVar != null) {
            e(gVar);
        }
    }

    public final void g(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarQ;
        HashMap map = this.f35755l;
        if (map == null || map.isEmpty()) {
            str3 = str;
            cVarQ = this.f35745a.q(this.b, str3, "-", "-", str2);
        } else {
            cVarQ = this.f35745a.i(this.b, str, "-", "-", str2, this.f35755l);
            str3 = str;
        }
        this.f35745a.d(cVarQ);
        h(str3, cVarQ);
    }

    public final void h(String str, in.swiggy.android.analytics.gtm.c cVar) {
        if (cVar != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -794835790) {
                if (iHashCode != 1417247170) {
                    if (iHashCode != 1463938110 || !str.equals("impression-swiggy-one-plan-half-card-item")) {
                        return;
                    }
                } else if (!str.equals("impression-swiggy-one-plan-half-card")) {
                    return;
                }
            } else if (!str.equals("click-join-one-collapsed")) {
                return;
            }
            HashMap map = new HashMap();
            Map mapA = this.f35747d.a(cVar);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapA.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(entry2.getKey(), String.valueOf(entry2.getValue())));
            }
            map.putAll(p0.n(arrayList));
            this.f35748e.a(str, map);
        }
    }

    public final void i(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarQ;
        HashMap map = this.f35755l;
        if (map == null || map.isEmpty()) {
            str3 = str;
            cVarQ = this.f35745a.q(this.b, str3, "-", "-", str2);
        } else {
            cVarQ = this.f35745a.i(this.b, str, "-", "-", str2, this.f35755l);
            str3 = str;
        }
        this.f35745a.a(cVarQ);
        h(str3, cVarQ);
    }
}
