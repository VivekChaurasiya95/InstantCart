package in.swiggy.android.widget.supersavings.card.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.restaurant.model.q;
import in.swiggy.android.tejas.feature.restaurant.model.r;
import in.swiggy.android.tejas.feature.restaurant.model.s;
import in.swiggy.android.tejas.feature.restaurant.model.t;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f78795a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f78797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f78798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f78799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f78800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f78802i;

    public f(q qVar, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, int i2, AnalyticsData analyticsData, Function0 function0) {
        String str;
        String text;
        String string;
        b2Var.getClass();
        aVar.getClass();
        this.f78795a = b2Var;
        this.b = aVar;
        this.f78796c = i2;
        this.f78797d = analyticsData;
        this.f78798e = function0;
        t tVarA = qVar.a();
        this.f78799f = tVarA;
        CTA ctaB = tVarA.b();
        this.f78801h = (ctaB == null || (text = ctaB.getText()) == null || (string = StringsKt.u0(text).toString()) == null) ? "" : string;
        t tVarA2 = qVar.a();
        String widgetId = qVar.getWidgetId();
        RequestContextMetadata contextMetadata = qVar.getContextMetadata();
        b bVar = null;
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String strO = l.o(widgetId, requestId != null ? requestId : "");
        String strH = tVarA2.h();
        String strF = tVarA2.f();
        String strA = tVarA2.a();
        String strI = tVarA2.i();
        String strG = tVarA2.g();
        String strD = tVarA2.d();
        String strE = tVarA2.e();
        CTA ctaB2 = tVarA2.b();
        String text2 = ctaB2 != null ? ctaB2.getText() : null;
        s sVarC = tVarA2.c();
        if (sVarC != null) {
            String strA2 = sVarC.a();
            List listB = sVarC.b();
            List list = listB == null ? EmptyList.f87280a : listB;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r rVar = (r) it.next();
                arrayList.add(new c(rVar.c(), rVar.a(), rVar.d(), rVar.b()));
                it = it;
                strH = strH;
            }
            str = strH;
            bVar = new b(strA2, arrayList);
        } else {
            str = strH;
        }
        this.f78802i = i.d(i.a(new e(strO, new d(str, strF, strA, strI, strG, strD, strE, text2, bVar))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78802i;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        t tVar;
        CTA ctaB;
        String type;
        bVar.getClass();
        if (bVar instanceof a) {
            Function0 function0 = this.f78798e;
            if (!((Boolean) function0.invoke()).booleanValue() || (ctaB = (tVar = this.f78799f).b()) == null || (type = ctaB.getType()) == null) {
                return;
            }
            AnalyticsData analyticsData = this.f78797d;
            this.b.d(this.b.s(analyticsData != null ? analyticsData.getScreenName() : null, "click-savings-one-view-details-button", "-", this.f78796c, w.k("cta_text=", this.f78801h), analyticsData != null ? analyticsData.getExtraData() : null));
            CTA ctaB2 = tVar.b();
            this.f78795a.f69854a.a(new h1(type, ctaB2 != null ? ctaB2.getLink() : null, null, null, null, null, null, function0, 124));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() throws JSONException {
        List<r> listB;
        if (((Boolean) this.f78798e.invoke()).booleanValue() && !this.f78800g) {
            this.f78800g = true;
            JSONObject jSONObject = new JSONObject();
            t tVar = this.f78799f;
            s sVarC = tVar.c();
            if (sVarC != null && (listB = sVarC.b()) != null) {
                for (r rVar : listB) {
                    jSONObject.put("Savings_Breakup", m.t().c(kotlin.collections.p0.g(new Pair("Title", rVar.c()), new Pair("SubTitle", rVar.a()))));
                }
            }
            AnalyticsData analyticsData = this.f78797d;
            this.b.a(this.b.s(analyticsData != null ? analyticsData.getScreenName() : null, analyticsData != null ? analyticsData.getImpressionObjectName() : null, w.m(tVar.h(), "  ", tVar.f()), this.f78796c, v.q(jSONObject), analyticsData != null ? analyticsData.getExtraData() : null));
        }
    }
}
