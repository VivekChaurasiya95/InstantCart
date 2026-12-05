package in.swiggy.android.feature.search.presearchquery;

import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.searchlanding.p;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class h extends in.swiggy.android.widgetviewmodels.search.presearchquery.b {
    public String F;
    public final int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(PreSearchQueryItem preSearchQueryItem, k kVar, PreSearchQueryWidgetType preSearchQueryWidgetType, int i2, String str, AnalyticsData analyticsData, in.swiggy.android.searchpagecommons.interfaces.a aVar, boolean z, String str2, BusinessLine businessLine) {
        super(preSearchQueryItem, kVar, preSearchQueryWidgetType, i2, str, analyticsData, aVar, z, null, str2, businessLine, 256);
        kVar.getClass();
        preSearchQueryWidgetType.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        this.F = "";
        this.G = in.swiggy.android.commonsui.ui.g.dimen_20dp;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b
    public final int a() {
        String str = this.z;
        in.swiggy.android.commonsui.view.fonts.d dVar = this.n;
        if (dVar != null) {
            return in.swiggy.android.feature.home.bookinghud.f.x(this.f79576c, true) + in.swiggy.android.feature.home.bookinghud.f.z(str, 13.0f, dVar.a(Font.DLSGilroyMedium), -0.02f);
        }
        Intrinsics.l("fontService");
        throw null;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b
    public final int b() {
        return this.G;
    }

    @Override // in.swiggy.android.widgetviewmodels.search.presearchquery.b, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        this.F = String.format(c().getString(this.f79576c == PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES ? m.search_trending_search_history : p.search_recent_search_history), Arrays.copyOf(new Object[]{this.z}, 1));
        this.D = a();
    }
}
