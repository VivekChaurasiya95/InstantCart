package in.swiggy.android.feature.search.presearchquery;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends f {
    public final ObservableBoolean P;
    public final ObservableInt Q;
    public boolean R;
    public final String S;
    public final Lazy T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, k kVar, boolean z, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.e eVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, String str, BusinessLine businessLine, in.swiggy.android.mvvm.services.k kVar2, AnalyticsData analyticsData, ThemeType themeType, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar) {
        super(bVar, kVar, z, cVar, eVar, bVar2, str, businessLine, kVar2, analyticsData, themeType, iFeatureFlags, aVar);
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        eVar.getClass();
        bVar2.getClass();
        str.getClass();
        businessLine.getClass();
        kVar2.getClass();
        themeType.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.P = new ObservableBoolean(Y3());
        this.Q = new ObservableInt(this.f50476g.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        this.S = kVar2.getString(m.recently_searched_restaurants);
        this.T = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 11));
    }

    @Override // in.swiggy.android.feature.search.presearchquery.d
    public final void a4(List list, BusinessLineType businessLineType, boolean z, String str, Function1 function1) {
        list.getClass();
        super.a4(list, businessLineType, z, str, function1);
        Z3();
    }

    @Override // in.swiggy.android.feature.search.presearchquery.f
    /* JADX INFO: renamed from: d4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final i c4(PreSearchQueryItem preSearchQueryItem, int i2, String str, AnalyticsData analyticsData, boolean z) {
        str.getClass();
        PreSearchQueryWidgetType preSearchQueryWidgetTypeL = this.f50474e.a().l();
        k kVar = this.f50475f;
        kVar.getClass();
        preSearchQueryWidgetTypeL.getClass();
        String str2 = this.f50479j;
        str2.getClass();
        BusinessLine businessLine = this.f50480k;
        businessLine.getClass();
        i iVar = new i(preSearchQueryItem, kVar, preSearchQueryWidgetTypeL, i2, str, analyticsData, null, z, str2, businessLine);
        this.f50477h.f(iVar);
        iVar.init();
        return iVar;
    }

    @Override // in.swiggy.android.feature.search.presearchquery.f, in.swiggy.android.feature.search.presearchquery.d, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.u.f(2);
    }
}
