package in.swiggy.android.widget.grid.rxcards.favourite;

import android.content.SharedPreferences;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.commons.grid.a {
    public in.swiggy.android.discovery.pageskeleton.datamanager.b A;
    public j B;
    public i C;
    public k D;
    public io.reactivex.internal.disposables.a E;
    public IFeatureFlags F;
    public dagger.b G;
    public c0 H;
    public in.swiggy.android.analytics.newrelic.b I;
    public in.swiggy.android.widget.grid.rxcards.dependencies.a J;
    public Optional K;
    public Map L;
    public final ArrayList M;
    public in.swiggy.swiggy.mxn_kit.common.d N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.favourite.b f72959a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f72963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.c f72964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f72965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f72966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f72968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f72969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f72970m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Integer r;
    public Integer s;
    public LayoutAlignment t;
    public final WidgetType u;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public in.swiggy.android.mvvm.services.k w;
    public in.swiggy.android.analytics.interfaces.a x;
    public in.swiggy.android.repositories.interfaces.b y;
    public SharedPreferences z;

    public c(in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar, GridLayout gridLayout, String str, int i2, int i3, int i4, kotlin.jvm.functions.c cVar, String str2, String str3, String str4, HashMap map, Map map2, HighPriorityMetaData highPriorityMetaData, Function0 function0) {
        bVar.getClass();
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.f72959a = bVar;
        this.b = gridLayout;
        this.f72960c = str;
        this.f72961d = i2;
        this.f72962e = i3;
        this.f72963f = i4;
        this.f72964g = cVar;
        this.f72965h = str2;
        this.f72966i = str3;
        this.f72967j = str4;
        this.f72968k = map;
        this.f72969l = map2;
        this.f72970m = function0;
        this.p = -1;
        this.u = bVar.getWidgetType();
        this.M = new ArrayList();
    }

    public final in.swiggy.android.widget.grid.rxcards.items.favourite.a a() {
        Integer num = this.r;
        Integer num2 = this.s;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = this.f72959a;
        FavouriteItemStyle favouriteItemStyle = bVar.getFavouriteItemStyle();
        return new in.swiggy.android.widget.grid.rxcards.items.favourite.a(bVar, this.f72961d, this.f72965h, num, num2, this.f72966i, this, null, favouriteItemStyle != null ? favouriteItemStyle.getAdaptive() : false, this.f72960c, this.f72962e, this.f72963f, this.f72967j, "", this.f72970m, 512);
    }

    public final k b() {
        k kVar = this.D;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c c() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.swiggy.mxn_kit.common.d e() {
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.N;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("dimensionHelper");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a f() {
        in.swiggy.android.analytics.interfaces.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.o;
    }

    public final HashMap i(RestaurantEntity restaurantEntity) {
        restaurantEntity.getClass();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        Restaurant data = restaurantEntity.getData();
        data.getClass();
        String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
        Restaurant data2 = restaurantEntity.getData();
        aVar.getClass();
        HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(this.f72966i, this.f72967j, strL, data2);
        HashMap map = this.f72968k;
        if (map != null) {
            mapJ.putAll(map);
        }
        in.swiggy.android.widget.grid.rxcards.b.a(mapJ, this.f72969l);
        return mapJ;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.M;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b k() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.A;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("iPageSkeletonDataManager");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k l() {
        in.swiggy.android.mvvm.services.k kVar = this.w;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return (this.f72963f == 1 && this.u == WidgetType.WIDGET_TYPE_ALL_GOURMET) ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    public final boolean n() {
        SwiggyOneInfo swiggyOneInfo;
        SwiggyOneLogo logoCtx;
        int i2 = 0;
        for (Object obj : this.f72959a.getInfo()) {
            int i3 = i2 + 1;
            String logo = null;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            Restaurant data = ((RestaurantEntity) obj).getData();
            if (data != null && (swiggyOneInfo = data.swiggyOneInfo) != null && (logoCtx = swiggyOneInfo.getLogoCtx()) != null) {
                logo = logoCtx.getLogo();
            }
            if (logo != null && logo.length() != 0) {
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.q;
    }
}
