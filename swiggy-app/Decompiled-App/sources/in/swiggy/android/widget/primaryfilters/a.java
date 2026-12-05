package in.swiggy.android.widget.primaryfilters;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.widgets.primaryfilters.e;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f76401a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f76402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f76403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f76404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f76405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f76406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f76407h;

    public a(k kVar, in.swiggy.android.analytics.interfaces.a aVar, c cVar, IFeatureFlags iFeatureFlags, c0 c0Var, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences) {
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        c0Var.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f76401a = kVar;
        this.b = aVar;
        this.f76402c = cVar;
        this.f76403d = iFeatureFlags;
        this.f76404e = c0Var;
        this.f76405f = aVar2;
        this.f76406g = sharedPreferences;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        int i3 = 1;
        if (map != null && map.containsKey("is_gifting_page")) {
            i3 = 2;
        }
        int i4 = i3;
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d)) {
            return null;
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.d) listingCardEntity;
        String strF = dVar.a().f();
        String strValueOf = String.valueOf(i2);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String strF2 = dVar.a().f();
        aVar.getClass();
        return new b(dVar, new AnalyticsData(str, strF, strValueOf, "impression-primary-filter", null, Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(dVar, strF2), 80, null), this.b, this.f76402c, this.f76401a, this.f76407h, ((Boolean) this.f76404e.f30308l.getF87262a()).booleanValue() ? ViewType.VIEW_TYPE_TABBED_UI : dVar.a().k(), this.f76405f, i4, this.f76403d, this.f76406g);
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return e.widget_primary_filter;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return b.class;
    }
}
