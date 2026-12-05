package in.swiggy.android.widget.grid.rxcards.similar;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.widget.rxcards.kit.contracts.f;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridSimilarRestaurantSection f73021a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridLayout f73024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f73025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f73026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.jvm.functions.c f73028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f73029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f73030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f73031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f73032m;
    public int n;
    public LayoutAlignment o;
    public final ArrayList p;
    public d q;
    public in.swiggy.android.repositories.interfaces.b r;
    public SharedPreferences s;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b t;
    public j u;
    public i v;
    public IFeatureFlags w;
    public Map x;
    public dagger.b y;

    public b(GridSimilarRestaurantSection gridSimilarRestaurantSection, String str, String str2, int i2, GridLayout gridLayout, c cVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.c cVar2, String str3, Map map) {
        gridSimilarRestaurantSection.getClass();
        str.getClass();
        gridLayout.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str3.getClass();
        this.f73021a = gridSimilarRestaurantSection;
        this.b = str;
        this.f73022c = str2;
        this.f73023d = i2;
        this.f73024e = gridLayout;
        this.f73025f = cVar;
        this.f73026g = kVar;
        this.f73027h = aVar;
        this.f73028i = cVar2;
        this.f73029j = str3;
        this.f73030k = map;
        this.p = new ArrayList();
    }

    public static int e(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.widget.commons.d) it.next();
            if (aVar instanceof f) {
                iMax = Math.max(iMax, ((in.swiggy.android.widget.rxcards.viewmodels.j) ((f) aVar)).T);
            }
        }
        return iMax;
    }

    public final String a(String str) {
        StringBuilder sb = new StringBuilder(str);
        GridSimilarRestaurantSection gridSimilarRestaurantSection = this.f73021a;
        if (!StringsKt.T(gridSimilarRestaurantSection.getTheme())) {
            sb.append("~t=" + gridSimilarRestaurantSection.getTheme());
        }
        if (!StringsKt.T(gridSimilarRestaurantSection.getCollectionId())) {
            sb.append("~collid=" + gridSimilarRestaurantSection.getCollectionId());
        }
        return sb.toString();
    }

    public final String b(RestaurantEntity restaurantEntity) {
        String context;
        restaurantEntity.getClass();
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        if (analyticsData != null && (context = analyticsData.getContext()) != null) {
            return context;
        }
        String str = restaurantEntity.getData().adTrackingID;
        GridSimilarRestaurantSection gridSimilarRestaurantSection = this.f73021a;
        if (str == null || str.length() == 0) {
            return a("arid=" + gridSimilarRestaurantSection.getAnchorRestId());
        }
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        Map mapB = o0.b(new Pair("adTrackingId", a(restaurantEntity.getData().adTrackingID + "~arid=" + gridSimilarRestaurantSection.getAnchorRestId())));
        aVar.getClass();
        z1 z1Var = z1.f88597a;
        return aVar.d(new r0(z1Var, z1Var), mapB);
    }

    public final d c() {
        d dVar = this.q;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f73031l;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f73032m;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.n;
    }
}
