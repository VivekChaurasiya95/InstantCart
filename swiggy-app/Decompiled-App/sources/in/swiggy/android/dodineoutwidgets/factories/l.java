package in.swiggy.android.dodineoutwidgets.factories;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.q;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46582a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f46583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f46586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f46588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.b f46589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f46590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f46591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f46592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f46593m;
    public final Lazy n;
    public final Lazy o;

    public l(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.web.intentChooser.b bVar, d0 d0Var) {
        cVar.getClass();
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f46582a = cVar;
        this.b = kVar;
        this.f46583c = jVar;
        this.f46584d = iVar;
        this.f46585e = aVar;
        this.f46586f = kVar2;
        this.f46587g = aVar2;
        this.f46588h = cVar2;
        this.f46589i = bVar;
        this.f46590j = d0Var;
        final int i2 = 0;
        this.f46591k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.e
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                l lVar = this.b;
                switch (i3) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f46583c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                }
            }
        });
        final int i3 = 1;
        this.f46592l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.e
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f46583c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                }
            }
        });
        final int i4 = 2;
        this.f46593m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.e
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f46583c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                }
            }
        });
        final int i5 = 3;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.e
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f46583c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                }
            }
        });
        final int i6 = 4;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.factories.e
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                l lVar = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.j.a(lVar.f46583c, BusinessLine.Dineout, null, null, false, false, 958);
                    case 1:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, true, 10);
                    case 2:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    case 3:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, in.swiggy.android.dodineoutwidgets.c.dineout_restaurant_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.i.c(lVar.f46584d, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 10);
                }
            }
        });
    }

    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        gridWidgetItem.getClass();
        if (gridWidgetItem instanceof DineoutRestaurantSection) {
            Object obj = mapBuilder.get("MXN_INJECT_SERVICE");
            in.swiggy.android.mvvm.e eVar = obj instanceof in.swiggy.android.mvvm.e ? (in.swiggy.android.mvvm.e) obj : null;
            if (eVar != null) {
                BusinessLine businessLine = aVar.f51715h;
                q qVar = new q((DineoutRestaurantSection) gridWidgetItem, aVar.b, aVar.f51712e, businessLine, this.f46582a, eVar, aVar.f51716i, new c(this, aVar), new j(this, businessLine), new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 4), this.f46590j);
                qVar.a();
                return qVar;
            }
        }
        return null;
    }

    public final in.swiggy.android.dls.imageloading.h b() {
        return (in.swiggy.android.dls.imageloading.h) this.f46591k.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003b  */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final void c(DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity, int i2, boolean z) {
        String clickObjectName;
        String str;
        String screenName;
        String id;
        String context;
        Integer position;
        AnalyticsData analyticsData = dineoutRestaurantLuxeTileEntity.getAnalyticsData();
        if (z) {
            if (analyticsData != null) {
                clickObjectName = analyticsData.getImpressionObjectName();
                str = clickObjectName;
            } else {
                str = null;
            }
        } else if (analyticsData != null) {
            clickObjectName = analyticsData.getClickObjectName();
            str = clickObjectName;
        } else {
            str = null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "DO-Home";
        }
        String str2 = screenName;
        if (analyticsData == null || (id = analyticsData.getValue()) == null) {
            id = dineoutRestaurantLuxeTileEntity.getData().getId();
        } else {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                id = dineoutRestaurantLuxeTileEntity.getData().getId();
            }
        }
        String str3 = id;
        if (analyticsData != null && (position = analyticsData.getPosition()) != null) {
            i2 = position.intValue();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f46587g.s(str2, str, str3, i2, (analyticsData == null || (context = analyticsData.getContext()) == null || StringsKt.T(context)) ? null : context, analyticsData != null ? analyticsData.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar = this.f46587g;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }
}
