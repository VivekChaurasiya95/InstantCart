package in.swiggy.android.widget.loud.offer.compose.factory;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import in.swiggy.android.widget.loud.offer.compose.kit.d;
import in.swiggy.android.widget.loud.offer.compose.kit.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.offer.model.c f74814a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f74816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f74817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f74818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.concurrent.futures.q f74819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.offer.model.b f74820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f74821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f74822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LoudOfferComposeViewModel$TimerMode f74825m;
    public final q0 n;
    public u1 o;
    public boolean p;
    public final e0 q;

    public a(in.swiggy.android.tejas.feature.menu.offer.model.c cVar, q qVar, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, k kVar, long j2, int i2, f2 f2Var, e2 e2Var) {
        LoudOfferComposeViewModel$TimerMode loudOfferComposeViewModel$TimerMode;
        String strValueOf;
        cVar.getClass();
        aVar.getClass();
        b2Var.getClass();
        kVar.getClass();
        this.f74814a = cVar;
        this.b = qVar;
        this.f74815c = aVar;
        this.f74816d = b2Var;
        this.f74817e = kVar;
        this.f74818f = j2;
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.f74819g = n.a(g.c(w1VarD, m.f88127a.f87714d));
        in.swiggy.android.tejas.feature.menu.offer.model.b bVarA = cVar.a();
        this.f74820h = bVarA;
        String strQ = bVarA.q();
        strQ = StringsKt.T(strQ) ? null : strQ;
        if (strQ == null) {
            String strO = bVarA.o();
            strO = strO == null ? "" : strO;
            String str = StringsKt.T(strO) ? null : strO;
            strQ = str == null ? "" : str;
        }
        this.f74821i = strQ;
        this.f74822j = !StringsKt.T(bVarA.b()) && bVarA.d() <= 0;
        this.f74823k = bVarA.d();
        if (bVarA.r() && this.f74823k > 0) {
            loudOfferComposeViewModel$TimerMode = LoudOfferComposeViewModel$TimerMode.New;
        } else if (bVarA.r()) {
            loudOfferComposeViewModel$TimerMode = LoudOfferComposeViewModel$TimerMode.None;
        } else {
            long j3 = this.f74823k;
            loudOfferComposeViewModel$TimerMode = (1 > j3 || j3 > j2) ? LoudOfferComposeViewModel$TimerMode.None : LoudOfferComposeViewModel$TimerMode.Legacy;
        }
        this.f74825m = loudOfferComposeViewModel$TimerMode;
        q0 q0VarA = i.a(h());
        this.n = q0VarA;
        String str2 = (String) CollectionsKt.firstOrNull(bVarA.j());
        str2 = str2 == null ? "" : str2;
        String strI = StringsKt.T(str2) ? androidx.compose.ui.unit.a.i(qVar.b, bVarA.p(), "-loud-offer-") : str2;
        String strO2 = o6.o(bVarA.e());
        if (strO2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = strO2.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                strValueOf = CharsKt.d(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            sb.append(strO2.substring(1));
            strO2 = sb.toString();
        }
        String str3 = strO2;
        String strK = bVarA.k();
        this.q = i.d(i.a(new d(strI, f2Var, e2Var, str3, strK == null ? "" : strK, i.d(q0VarA), qVar.b, i2)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        g1 g1Var = (g1) this.f74819g.b.get(a0.b);
        if (g1Var != null) {
            g1Var.e(null);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String clickObjectName;
        String strO;
        String strValueOf;
        Integer position;
        q qVar = this.b;
        in.swiggy.android.widget.compose.kit.m mVar = qVar.f69942a;
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.loud.offer.compose.kit.a.f74829a)) {
            in.swiggy.android.tejas.feature.menu.offer.model.c cVar = this.f74814a;
            OfferHalfCardInfo offerHalfCardInfoB = cVar.b();
            in.swiggy.android.tejas.feature.menu.offer.model.b bVar2 = this.f74820h;
            if (offerHalfCardInfoB != null) {
                mVar.f69926a.p.invoke(new in.swiggy.android.widget.loud.offer.compose.kit.e(OfferHalfCardInfo.a(offerHalfCardInfoB, BusinessLine.Food)));
            } else {
                CTA cta = cVar.getCta();
                String link = cta != null ? cta.getLink() : null;
                if (link == null || StringsKt.T(link)) {
                    Function1 function1 = mVar.f69926a.p;
                    ArrayList arrayListJ = bVar2.j();
                    String strN = bVar2.n();
                    String strO2 = bVar2.o();
                    if (strO2 == null) {
                        strO2 = "";
                    }
                    if (!StringsKt.T(strO2)) {
                        strO2 = strO2.concat(" ");
                    }
                    function1.invoke(new f(new PostableOfferRequest(arrayListJ, strN, strO2, bVar2.p())));
                } else {
                    CTA cta2 = cVar.getCta();
                    String link2 = cta2 != null ? cta2.getLink() : null;
                    if (link2 == null) {
                        link2 = "";
                    }
                    this.f74816d.f69854a.a(new n1(link2));
                }
            }
            AnalyticsData analyticsDataA = bVar2.a();
            String strI = i();
            if (analyticsDataA == null || (clickObjectName = analyticsDataA.getClickObjectName()) == null) {
                clickObjectName = "click-bxgy-coupon";
            }
            String str = clickObjectName;
            String str2 = ((analyticsDataA == null || (strO = analyticsDataA.getValue()) == null) && (strO = bVar2.o()) == null) ? "" : strO;
            int iIntValue = (analyticsDataA == null || (position = analyticsDataA.getPosition()) == null) ? qVar.b + 1 : position.intValue();
            if (analyticsDataA == null || (strValueOf = analyticsDataA.getContext()) == null) {
                strValueOf = String.valueOf(bVar2.d());
            }
            String str3 = strValueOf;
            HashMap mapG = g();
            in.swiggy.android.analytics.interfaces.a aVar = this.f74815c;
            aVar.d(aVar.s(strI, str, str2, iIntValue, str3, mapG));
        }
    }

    public final HashMap g() {
        String requestId;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        in.swiggy.android.widget.compose.kit.m mVar = this.b.f69942a;
        if (i().equals("menu")) {
            AnalyticsData analyticsData = this.f74814a.getAnalyticsData();
            if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
                return new LinkedHashMap(extraData2);
            }
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = mVar.b.getContextMetadata();
            requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = mVar.b.getWidgetId();
            aVar.getClass();
            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata2 = mVar.b.getContextMetadata();
        requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        String widgetId2 = mVar.b.getWidgetId();
        aVar2.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2);
        mapC.putAll(mVar.f69927c);
        AnalyticsData analyticsDataA = this.f74820h.a();
        if (analyticsDataA != null && (extraData = analyticsDataA.getExtraData()) != null) {
            mapC.putAll(extraData);
        }
        return mapC;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    public final in.swiggy.android.widget.loud.offer.compose.kit.b h() {
        String string;
        long j2;
        boolean z = this.f74824l;
        String string2 = "";
        in.swiggy.android.tejas.feature.menu.offer.model.b bVar = this.f74820h;
        LoudOfferComposeViewModel$TimerMode loudOfferComposeViewModel$TimerMode = this.f74825m;
        k kVar = this.f74817e;
        if (z && loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.New) {
            string = kVar.getString(c.loud_offer_new_expired);
        } else if (z && loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.Legacy) {
            string = kVar.getString(c.loud_offer_expired);
        } else if (loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.New) {
            String strO = bVar.o();
            string = kVar.d((strO == null || StringsKt.T(strO)) ? c.loud_offer_new_expiry : c.loud_offer_new_expiry_with_divider, Long.valueOf(this.f74823k / 3600), Long.valueOf((this.f74823k % 3600) / 60), Long.valueOf(this.f74823k % 60));
        } else if (loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.Legacy) {
            string = kVar.d(c.loud_offer_legacy_expiry, Long.valueOf(this.f74823k / 3600), Long.valueOf((this.f74823k % 3600) / 60), Long.valueOf(this.f74823k % 60));
        } else if (!bVar.r()) {
            long j3 = this.f74818f + 1;
            long j4 = this.f74823k;
            if (j3 <= j4 && j4 < 86400) {
                string = kVar.getString(c.loud_offer_expires_today);
            } else if (bVar.r()) {
                string = "";
            } else {
                j2 = this.f74823k;
                if (86401 <= j2 || j2 >= 172800) {
                    string = "";
                } else {
                    string = kVar.getString(c.loud_offer_expires_in_one_day);
                }
            }
        } else if (bVar.r()) {
            j2 = this.f74823k;
            if (86401 <= j2) {
                string = "";
            } else {
                string = "";
            }
        } else {
            string = "";
        }
        boolean z2 = this.f74822j;
        String str = this.f74821i;
        String strK = z2 ? !StringsKt.T(str) ? w.k(" | ", bVar.b()) : bVar.b() : "";
        StringBuilder sb = new StringBuilder();
        if (!StringsKt.T(str)) {
            sb.append(str);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        sb.append(string);
        sb.append(strK);
        String string3 = StringsKt.w0(sb.toString()).toString();
        boolean z3 = this.f74824l;
        if (z3 && loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.New) {
            string2 = kVar.getString(c.loud_offer_ended_accessibility);
        } else if (z3 && loudOfferComposeViewModel$TimerMode == LoudOfferComposeViewModel$TimerMode.Legacy) {
            string2 = kVar.getString(c.loud_offer_expired_accessibility);
        }
        String strB = bVar.b();
        if (!z2) {
            strB = null;
        }
        ArrayList arrayListS = CollectionsKt.S(kotlin.collections.a0.j(str, strB, string2));
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new in.swiggy.android.widget.loud.offer.compose.kit.b(string3, CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
    }

    public final String i() {
        String screenName;
        AnalyticsData analyticsDataA = this.f74820h.a();
        if (analyticsDataA != null && (screenName = analyticsDataA.getScreenName()) != null) {
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName != null) {
                return screenName;
            }
        }
        String str = this.b.f69942a.f69926a.f69878c;
        String str2 = StringsKt.T(str) ? null : str;
        return str2 == null ? "menu" : str2;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.f74825m == LoudOfferComposeViewModel$TimerMode.None) {
            return;
        }
        this.o = n.w(this.f74819g, null, null, new LoudOfferComposeViewModel$init$1(this, null), 3);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        String strO;
        String strValueOf;
        Integer position;
        if (this.p) {
            return;
        }
        this.p = true;
        in.swiggy.android.tejas.feature.menu.offer.model.b bVar = this.f74820h;
        AnalyticsData analyticsDataA = bVar.a();
        String strI = i();
        if (analyticsDataA == null || (impressionObjectName = analyticsDataA.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-bxgy-coupon";
        }
        String str = impressionObjectName;
        if ((analyticsDataA == null || (strO = analyticsDataA.getValue()) == null) && (strO = bVar.o()) == null) {
            strO = "";
        }
        String str2 = strO;
        int iIntValue = (analyticsDataA == null || (position = analyticsDataA.getPosition()) == null) ? 1 + this.b.b : position.intValue();
        if (analyticsDataA == null || (strValueOf = analyticsDataA.getContext()) == null) {
            strValueOf = String.valueOf(bVar.d());
        }
        String str3 = strValueOf;
        HashMap mapG = g();
        in.swiggy.android.analytics.interfaces.a aVar = this.f74815c;
        aVar.a(aVar.s(strI, str, str2, iIntValue, str3, mapG));
    }
}
