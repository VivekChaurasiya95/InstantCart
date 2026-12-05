package in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory;

import android.net.Uri;
import in.swiggy.android.accounts.components.ui.header.m;
import in.swiggy.android.commonapp.search.compose.suggestion.b0;
import in.swiggy.android.commonapp.search.compose.suggestion.c0;
import in.swiggy.android.commonapp.search.compose.suggestion.q;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.a f78302a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f78303c;

    public a(in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c cVar, in.swiggy.android.tejas.feature.restaurant.model.a aVar, d dVar) {
        aVar.getClass();
        this.f78302a = aVar;
        this.b = dVar;
        this.f78303c = i.d(i.a(cVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78303c;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        b0 b0Var;
        String str;
        String link;
        String string;
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.searchsuggestion.showall.v2.compose.d.f78294a) && (b0Var = this.b.f78305c) != null) {
            c0 c0Var = b0Var.f31758a;
            q qVar = b0Var.b;
            in.swiggy.android.tejas.feature.restaurant.model.a aVar = this.f78302a;
            aVar.getClass();
            in.swiggy.android.commonapp.search.compose.suggestion.a aVar2 = (in.swiggy.android.commonapp.search.compose.suggestion.a) c0Var.f31761c;
            aVar2.getClass();
            CTA ctaB = aVar.b();
            if (ctaB == null || (link = ctaB.getLink()) == null) {
                str = "";
            } else {
                if (link.length() <= 0) {
                    link = null;
                }
                if (link != null) {
                    try {
                        string = Uri.parse(link).buildUpon().appendQueryParameter("submitAction", "DEEPLINK_CTA").appendQueryParameter("category", "").build().toString();
                    } catch (Exception e2) {
                        w.l("ConfiguredSearchSuggestionActionHandler", e2);
                        string = "";
                    }
                    if (string == null) {
                        str = "";
                    } else {
                        str = string;
                    }
                } else {
                    str = "";
                }
            }
            aVar2.b.f69854a.a(new h1("deeplink", str, null, null, null, null, new m(12, aVar2, aVar, qVar), null, 188));
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        b0 b0Var = this.b.f78306d;
        if (b0Var != null) {
            c0 c0Var = b0Var.f31758a;
            q qVar = b0Var.b;
            in.swiggy.android.tejas.feature.restaurant.model.a aVar = this.f78302a;
            aVar.getClass();
            in.swiggy.android.commonapp.search.compose.suggestion.a aVar2 = (in.swiggy.android.commonapp.search.compose.suggestion.a) c0Var.f31761c;
            aVar2.getClass();
            aVar2.e(aVar, qVar, true);
        }
    }
}
