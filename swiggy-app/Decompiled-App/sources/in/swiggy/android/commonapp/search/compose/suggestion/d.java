package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.compose.search.suggestion.SearchSuggestionRequestOrigin;
import in.swiggy.android.dagger.u9;
import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31763a;
    public final u9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f31764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31765d;

    public d(in.swiggy.android.mvvm.services.k kVar, u9 u9Var, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar, w wVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        kVar.getClass();
        u9Var.getClass();
        wVar.getClass();
        aVar2.getClass();
        this.f31763a = kVar;
        this.b = u9Var;
        this.f31764c = wVar;
        this.f31765d = aVar2;
    }

    public final h0 a(String str, SearchSuggestionRequestOrigin searchSuggestionRequestOrigin, String str2, in.swiggy.android.compose.search.suggestion.s sVar) {
        in.swiggy.android.logging.error.a aVar;
        in.swiggy.android.logging.error.a aVar2;
        searchSuggestionRequestOrigin.getClass();
        str2.getClass();
        boolean zA = this.b.a();
        w wVar = this.f31764c;
        u uVar = zA ? wVar.f31806a : wVar.b;
        int i2 = uVar.b;
        in.swiggy.android.mvvm.services.k kVar = this.f31763a;
        String string = kVar.getString(i2);
        String string2 = kVar.getString(uVar.f31804c);
        String string3 = kVar.getString(wVar.f31808d.f31805a);
        String str3 = zA ? "miscellaneous_error" : "internet-error";
        int i3 = c.f31759a[searchSuggestionRequestOrigin.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                aVar = new in.swiggy.android.logging.error.a("explore", "explore", null);
            } else {
                if (i3 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                aVar2 = null;
            }
            in.swiggy.android.logging.error.a aVar3 = aVar2;
            in.swiggy.android.logging.error.b.e(this.f31765d, string, string2, str3, aVar3, null, null, 96);
            in.swiggy.android.logging.error.b.c(this.f31765d, string, string2, string3, str3, aVar3, null);
            return in.swiggy.android.mxn.feature.floatingwidget.view.a.a(new in.swiggy.android.widget.search.error.compose.c(str, new in.swiggy.android.widget.search.error.compose.a(uVar.f31803a, string, string2, kVar.a(wVar.f31807c), new in.swiggy.android.widget.search.error.compose.b(string3, kVar.a(wVar.f31808d.b)), null, 32), new b(sVar, this, string, string2, string3, str3, aVar3)));
        }
        aVar = new in.swiggy.android.logging.error.a("explore", str2, null);
        aVar2 = aVar;
        in.swiggy.android.logging.error.a aVar4 = aVar2;
        in.swiggy.android.logging.error.b.e(this.f31765d, string, string2, str3, aVar4, null, null, 96);
        in.swiggy.android.logging.error.b.c(this.f31765d, string, string2, string3, str3, aVar4, null);
        return in.swiggy.android.mxn.feature.floatingwidget.view.a.a(new in.swiggy.android.widget.search.error.compose.c(str, new in.swiggy.android.widget.search.error.compose.a(uVar.f31803a, string, string2, kVar.a(wVar.f31807c), new in.swiggy.android.widget.search.error.compose.b(string3, kVar.a(wVar.f31808d.b)), null, 32), new b(sVar, this, string, string2, string3, str3, aVar4)));
    }
}
