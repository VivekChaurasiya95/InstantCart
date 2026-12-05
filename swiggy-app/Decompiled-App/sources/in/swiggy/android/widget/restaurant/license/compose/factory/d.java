package in.swiggy.android.widget.restaurant.license.compose.factory;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.g;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.t0;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f77317a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f77318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f77319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f77320e;

    public d(in.swiggy.android.tejas.feature.menu.restlicense.model.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, in.swiggy.android.differentialapps.b bVar2, Function1 function1) {
        Object failure;
        try {
            kotlin.k kVar2 = Result.b;
            b bVar3 = (b) m.t().a("{\"webViewURL\":\"https://webviews.swiggy.com/feedback/menu.html\", \"showReportIssue\":true,\"reportIssueText\":\"Report an issue with the menu\"}", b.class);
            String webViewURL = bVar3.getWebViewURL();
            webViewURL = webViewURL == null ? "" : webViewURL;
            boolean zE = Intrinsics.e(bVar3.getShowReportIssue(), Boolean.TRUE);
            String reportIssueText = bVar3.getReportIssueText();
            failure = new a(webViewURL, zE, reportIssueText == null ? "" : reportIssueText);
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        a aVar = (a) (failure instanceof Result.Failure ? new a("", false, "") : failure);
        kVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        bVar2.getClass();
        function1.getClass();
        this.f77317a = kVar;
        this.b = h1Var;
        this.f77318c = function1;
        this.f77319d = aVar;
        in.swiggy.android.tejas.feature.menu.restlicense.model.a aVarA = bVar.a();
        List listC = aVarA.c();
        listC = listC == null ? EmptyList.f87280a : listC;
        String strA = aVarA.a();
        boolean z = ((strA == null || StringsKt.T(strA)) && listC.isEmpty()) ? false : true;
        boolean z2 = aVar.b;
        String str = aVar.f77314c;
        boolean z3 = z2 && !StringsKt.T(str);
        String widgetId = bVar.getWidgetId();
        int iA = ((in.swiggy.android.differentialapps.c) bVar2).f41486a.a(g.slate05);
        String string = kVar.getString(c.menu_footer_disclaimer_title);
        List listJ = a0.j(kVar.getString(c.menu_price_disclaimer), kVar.getString(c.menu_nutrition_disclaimer), kVar.getString(c.menu_energy_disclaimer), kVar.getString(c.menu_ai_crafted_disclaimer));
        String strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_26dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp), aVarA.b(), null, 56);
        String str2 = (String) CollectionsKt.firstOrNull(listC);
        this.f77320e = i.d(i.a(new in.swiggy.android.widget.restaurant.license.compose.kit.c(widgetId, new in.swiggy.android.widget.restaurant.license.compose.kit.b(iA, string, str, strL, str2 == null ? "" : str2, listJ, z, z3))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f77320e;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.restaurant.license.compose.kit.a.f77324a)) {
            a aVar = this.f77319d;
            if (StringsKt.T(aVar.f77313a)) {
                return;
            }
            CardType cardType = CardType.FULL_SCREEN;
            BannerType bannerType = BannerType.WEBVIEW;
            String str = aVar.f77313a;
            h1 h1Var = this.b;
            String str2 = h1Var.b;
            Long l2 = h1Var.f56065c;
            Restaurant restaurantA = h1Var.a();
            String str3 = restaurantA != null ? restaurantA.mId : null;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("?context=MenuFeedback&request_id=");
            sb.append(str2);
            sb.append("&load_timestamp=");
            sb.append(l2);
            this.f77318c.invoke(new t0(new in.swiggy.android.widget.compose.kit.k(cardType, bannerType, l.v(sb, "&restaurant_id=", str3), PopUpWidgetCrossButtonPosition.NONE, this.f77317a.s(in.swiggy.android.commonsui.ui.g.dimen_16dp))));
        }
    }
}
