package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory;

import in.swiggy.android.accounts.components.ui.header.m;
import in.swiggy.android.commonapp.search.compose.suggestion.c0;
import in.swiggy.android.commonapp.search.compose.suggestion.d0;
import in.swiggy.android.commonapp.search.compose.suggestion.q;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.e;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a f78318a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f78319c;

    public a(in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.c cVar, in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar, d dVar) {
        aVar.getClass();
        this.f78318a = aVar;
        this.b = dVar;
        this.f78319c = i.d(i.a(cVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78319c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        d0 d0Var;
        String link;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.d.f78315a);
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar = this.f78318a;
        d dVar = this.b;
        if (zEquals) {
            d0 d0Var2 = dVar.f78322d;
            if (d0Var2 != null) {
                c0 c0Var = d0Var2.f31766a;
                q qVar = d0Var2.b;
                aVar.getClass();
                in.swiggy.android.commonapp.search.compose.suggestion.a aVar2 = (in.swiggy.android.commonapp.search.compose.suggestion.a) c0Var.f31761c;
                aVar2.getClass();
                aVar2.f(aVar, qVar, true);
                return;
            }
            return;
        }
        if (!bVar.equals(e.f78316a) || (d0Var = dVar.f78321c) == null) {
            return;
        }
        c0 c0Var2 = d0Var.f31766a;
        q qVar2 = d0Var.b;
        aVar.getClass();
        in.swiggy.android.commonapp.search.compose.suggestion.a aVar3 = (in.swiggy.android.commonapp.search.compose.suggestion.a) c0Var2.f31761c;
        aVar3.getClass();
        CTA ctaA = aVar.a();
        aVar3.b.f69854a.a(new h1("deeplink", (ctaA == null || (link = ctaA.getLink()) == null) ? null : link.concat("&submitAction=DEEPLINK_TOOLTIP"), null, null, null, null, new m(13, aVar3, aVar, qVar2), null, 188));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
    }
}
