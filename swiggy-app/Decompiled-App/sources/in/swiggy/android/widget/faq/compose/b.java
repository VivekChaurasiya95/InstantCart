package in.swiggy.android.widget.faq.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.faq.model.a f71411a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f71414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f71415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f71416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f71417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f71418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f71419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f71420k;

    public b(in.swiggy.android.tejas.feature.listing.faq.model.a aVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var, Function0 function0) {
        str.getClass();
        aVar2.getClass();
        b2Var.getClass();
        this.f71411a = aVar;
        this.b = i2;
        this.f71412c = str;
        this.f71413d = aVar2;
        this.f71414e = b2Var;
        this.f71415f = function0;
        String strB = aVar.a().b();
        this.f71416g = strB == null ? "" : strB;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = aVar.getWidgetId();
        aVar3.getClass();
        this.f71417h = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        List listA = aVar.a().a();
        ArrayList<i> arrayList = new ArrayList(b0.q(listA, 10));
        int i3 = 0;
        int i4 = 0;
        for (Object obj : listA) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(new i((in.swiggy.android.tejas.feature.listing.faq.model.b) obj, i4, this.f71412c, this.f71413d, this.f71417h, this.f71414e, this.f71415f));
            i4 = i5;
        }
        this.f71418i = arrayList;
        this.f71419j = new AnalyticsData(this.f71412c, null, this.f71416g, "impression-faq-widget", null, Integer.valueOf(this.b), null, this.f71417h, 82, null);
        in.swiggy.android.tejas.feature.listing.faq.model.a aVar4 = this.f71411a;
        String widgetId2 = aVar4.getWidgetId();
        String strB2 = aVar4.a().b();
        strB2 = strB2 == null ? "" : strB2;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (i iVar : arrayList) {
            String str2 = iVar.f71434e;
            in.swiggy.android.tejas.feature.listing.faq.model.b bVar = iVar.f71431a;
            String strB3 = bVar.b();
            strB3 = strB3 == null ? "" : strB3;
            CTA ctaA = bVar.a();
            String text = ctaA != null ? ctaA.getText() : null;
            text = text == null ? "" : text;
            CTA ctaA2 = bVar.a();
            String link = ctaA2 != null ? ctaA2.getLink() : null;
            if (link == null) {
                link = "";
            }
            arrayList2.add(new g(str2, strB3, new d(text, link), iVar.f71435f));
        }
        this.f71420k = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new k(widgetId2, strB2, arrayList2, new a(this, i3))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f71420k;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (((Boolean) this.f71415f.invoke()).booleanValue()) {
            boolean z = bVar instanceof f;
            ArrayList arrayList = this.f71418i;
            if (z) {
                i iVar = (i) arrayList.get(((f) bVar).f71424a);
                h1 h1Var = iVar.f71435f;
                if (((Boolean) iVar.f71433d.invoke()).booleanValue()) {
                    w2 w2Var = (w2) h1Var;
                    if (((Boolean) w2Var.getValue()).booleanValue()) {
                        w2Var.setValue(Boolean.FALSE);
                        return;
                    }
                    iVar.onClick();
                    if (iVar.f71431a.a() != null) {
                        iVar.f2(iVar.f71436g, "impression-faq-hyperlink", new FaqItemViewComposeModel$onItemClick$1(1, iVar.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
                    }
                    w2Var.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (bVar instanceof c) {
                i iVar2 = (i) arrayList.get(((c) bVar).f71421a);
                in.swiggy.android.tejas.feature.listing.faq.model.b bVar2 = iVar2.f71431a;
                Function0 function0 = iVar2.f71433d;
                if (((Boolean) function0.invoke()).booleanValue()) {
                    CTA ctaA = bVar2.a();
                    if ((ctaA != null ? ctaA.getLink() : null) != null) {
                        iVar2.f2(iVar2.f71436g, "click-faq-hyperlink", new FaqItemViewComposeModel$launchDeepLink$1(1, iVar2.b, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
                        CTA ctaA2 = bVar2.a();
                        ctaA2.getClass();
                        String link = ctaA2.getLink();
                        iVar2.f71432c.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("deeplink", link, null, null, null, null, null, function0, 124));
                    }
                }
            }
        }
    }

    public final void g(u uVar) {
        if (((Boolean) this.f71415f.invoke()).booleanValue()) {
            if (uVar instanceof e) {
                super.n();
            } else if (uVar instanceof h) {
                ((i) this.f71418i.get(((h) uVar).f71430a)).n();
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f71413d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f71419j;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        g(e.f71423a);
    }
}
