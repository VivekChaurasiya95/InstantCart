package in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory;

import android.net.Uri;
import in.swiggy.android.commonapp.search.compose.suggestion.a0;
import in.swiggy.android.commonapp.search.compose.suggestion.q;
import in.swiggy.android.commonapp.search.compose.suggestion.x;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.l;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestions.model.b f78190a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f78191c;

    public a(l lVar, in.swiggy.android.tejas.feature.search.suggestions.model.b bVar, e eVar) {
        bVar.getClass();
        this.f78190a = bVar;
        this.b = eVar;
        this.f78191c = i.d(i.a(lVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78191c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        e eVar;
        com.phonepe.intent.sdk.api.c cVar;
        bVar.getClass();
        if (bVar.equals(m.f78226a) && (cVar = (eVar = this.b).f78203i) != null) {
            String str = eVar.f78197c;
            SRPSourceScreen sRPSourceScreen = SRPSourceScreen.SUGGESTION;
            x xVar = (x) cVar.b;
            q qVar = (q) cVar.f25352c;
            String str2 = qVar.f31797c;
            in.swiggy.android.tejas.feature.search.suggestions.model.b bVar2 = this.f78190a;
            bVar2.getClass();
            str.getClass();
            sRPSourceScreen.getClass();
            in.swiggy.android.commonapp.search.compose.suggestion.a aVar = xVar.f31811c;
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f31745a;
            String str3 = qVar.b;
            String str4 = qVar.f31796a;
            a0 a0Var = aVar.f31748e;
            String strName = a0Var.b.name();
            String strValueOf = String.valueOf(bVar2.T());
            CTA ctaI = bVar2.I();
            String str5 = null;
            String link = ctaI != null ? ctaI.getLink() : null;
            if (link != null && !StringsKt.T(link)) {
                try {
                    String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                    if (queryParameter != null && queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                        str5 = "Scan QR";
                    }
                } catch (Exception unused) {
                }
            }
            if (str5 == null) {
                str5 = "";
            }
            String strQ = h0.q(new in.swiggy.android.searchsuggestion.commons.e(str3, str4, str2, strName, strValueOf, str2, null, str5, null, "", 320));
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar.f31745a;
            String str6 = a0Var.f31750c;
            String strS = bVar2.S();
            if (strS == null) {
                strS = "-";
            }
            aVar2.d(aVar3.s(str6, "click-auto-suggest-result", strS, qVar.f31799e, strQ, kotlin.collections.p0.c()));
            aVar2.k(new in.swiggy.android.analytics.attribution.b(a0Var.f31750c, bVar2.M(), "", "auto_suggest", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(qVar.f31799e), null, null, "", null, null, null, null, null, null, null, null, 16347), 32));
            aVar.g(bVar2, qVar, sRPSourceScreen);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
    }
}
