package in.swiggy.android.feature.search.presearchquery;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d {
    public final String J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, ThemeType themeType, k kVar, in.swiggy.android.mvvm.e eVar, in.swiggy.android.mvvm.services.k kVar2, AnalyticsData analyticsData, in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2, String str, Function0 function0) {
        super(aVar, iFeatureFlags, cVar, businessLine, bVar, themeType, kVar, eVar, kVar2, analyticsData, bVar2, str, function0);
        bVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        eVar.getClass();
        bVar.getClass();
        str.getClass();
        themeType.getClass();
        iFeatureFlags.getClass();
        businessLine.getClass();
        aVar.getClass();
        String upperCase = this.t.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.J = upperCase;
    }

    @Override // in.swiggy.android.feature.search.presearchquery.d
    /* JADX INFO: renamed from: W3 */
    public final in.swiggy.android.widgetviewmodels.search.presearchquery.b c4(PreSearchQueryItem preSearchQueryItem, int i2, String str, AnalyticsData analyticsData, boolean z) {
        str.getClass();
        in.swiggy.android.widgetviewmodels.search.presearchquery.d dVar = new in.swiggy.android.widgetviewmodels.search.presearchquery.d(preSearchQueryItem, this.f50475f, this.f50474e.a().l(), i2, str, analyticsData, this.p, this.f50479j, this.f50480k);
        w1 w1Var = (w1) this.f50477h.f57536a;
        dagger.android.support.a.m(dVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        dagger.android.support.a.S(dVar, (SharedPreferences) w1Var.f40459d.get());
        dagger.android.support.a.q(dVar, (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get());
        dagger.android.support.a.j(dVar, (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
        dagger.android.support.a.i(dVar, (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get());
        dagger.android.support.a.K(dVar, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        dagger.android.support.a.W(dVar, (d0) w1Var.l3.get());
        dVar.H = (IFeatureFlags) w1Var.f40463h.get();
        dVar.I = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        dVar.init();
        return dVar;
    }

    @Override // in.swiggy.android.feature.search.presearchquery.d, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Z3();
    }
}
