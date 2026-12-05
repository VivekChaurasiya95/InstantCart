package in.swiggy.android.widget.rxcards.viewmodels.rig;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class w extends r implements in.swiggy.android.searchresultskit.interfaces.a {
    public final boolean A0;
    public final Lazy C0;
    public final RIGEntity W;
    public final AnalyticsData X;
    public final in.swiggy.android.analytics.attribution.b Y;
    public final io.reactivex.internal.disposables.a Z;
    public Map c0;
    public final Lazy c1;
    public final ObservableField e1;
    public final ObservableField g1;
    public final in.swiggy.android.widget.grid.rxcards.dependencies.a p0;
    public final ObservableField p1;
    public final ObservableBoolean x1;
    public final boolean y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, Map map, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2, boolean z, DishGroupViewType dishGroupViewType, boolean z2) {
        super(rIGEntity, analyticsData, bVar, aVar, map, aVar2, z, z2, null, 2208);
        rIGEntity.getClass();
        aVar.getClass();
        aVar2.getClass();
        dishGroupViewType.getClass();
        this.W = rIGEntity;
        this.X = analyticsData;
        this.Y = bVar;
        this.Z = aVar;
        this.c0 = map;
        this.p0 = aVar2;
        this.A0 = z;
        final Object[] objArr = null == true ? 1 : 0;
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.rig.v
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = objArr;
                w wVar = this.b;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(Intrinsics.e(wVar.x.getValue("search_restaurant_card_variant"), "updated_add_button_with_header") && !com.facebook.appevents.f.b);
                    default:
                        return Boolean.valueOf(!Intrinsics.e(wVar.x.getValue("search_restaurant_card_variant"), "bau_restaurant_card"));
                }
            }
        });
        final int i2 = 1;
        this.c1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.rig.v
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                w wVar = this.b;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(Intrinsics.e(wVar.x.getValue("search_restaurant_card_variant"), "updated_add_button_with_header") && !com.facebook.appevents.f.b);
                    default:
                        return Boolean.valueOf(!Intrinsics.e(wVar.x.getValue("search_restaurant_card_variant"), "bau_restaurant_card"));
                }
            }
        });
        this.e1 = new ObservableField();
        this.g1 = new ObservableField(0);
        this.p1 = new ObservableField("");
        this.x1 = new ObservableBoolean(true);
        this.y1 = dishGroupViewType == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL || dishGroupViewType == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public void B3(Map map) {
        this.c0 = map;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public in.swiggy.android.mvvm.base.a d(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, int i2, HashMap map) {
        c cVar;
        boolean z = this.y1;
        Lazy lazy = this.c1;
        if (z) {
            Restaurant restaurant = p().getData().getRestaurant();
            in.swiggy.android.dishkit.interfaces.a aVar = this.A;
            int i3 = i2 + 1;
            RequestContextMetadata contextMetadata = p().getContextMetadata();
            cVar = new d(listingMenuItem, restaurant, analyticsData, this.Y, this.Z, this.q, this.y, aVar, this.r, i3, contextMetadata != null ? contextMetadata.getRequestId() : null, map, p().getContextMetadata(), p().getData().getDishGroupTitle(), ((Boolean) lazy.getF87262a()).booleanValue(), ((in.swiggy.android.repositories.saveablecontexts.f) this.C).Q().booleanValue(), this.p0, this.A0);
        } else {
            Restaurant restaurant2 = p().getData().getRestaurant();
            in.swiggy.android.dishkit.interfaces.a aVar2 = this.A;
            int i4 = i2 + 1;
            RequestContextMetadata contextMetadata2 = p().getContextMetadata();
            cVar = new c(listingMenuItem, restaurant2, analyticsData, this.Y, this.Z, this.q, this.y, aVar2, this.r, i4, contextMetadata2 != null ? contextMetadata2.getRequestId() : null, map, p().getContextMetadata(), p().getData().getDishGroupTitle(), ((Boolean) lazy.getF87262a()).booleanValue(), this.p0, this.A0);
        }
        cVar.init();
        if (cVar instanceof d) {
            this.S = Math.max(this.S, ((d) cVar).b());
        }
        return cVar;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.mvvm.base.a
    public void init() {
        w wVar;
        in.swiggy.android.mvvm.services.k kVar;
        in.swiggy.android.listingkit.interfaces.b bVar;
        boolean z;
        in.swiggy.android.mvvm.services.k kVar2;
        super.init();
        ExploreEntity explore = p().getData().getExplore();
        in.swiggy.android.mvvm.services.k kVar3 = this.f78111l;
        if (explore == null || !com.google.android.play.core.appupdate.b.v0(explore.getText()) || explore.getImageIds().isEmpty()) {
            wVar = this;
            kVar = kVar3;
        } else {
            boolean z2 = this.y1;
            if (z2) {
                wVar = this;
                bVar = new in.swiggy.android.widget.rxcards.viewmodels.cta.c(explore, new RIGViewModelV3$getExploreFullMenuVm$1(0, this, w.class, "onClick", "onClick()V", 0), Integer.valueOf(kVar3.n(in.swiggy.android.widget.rxcards.c.dimen_150dp)), wVar.p, wVar.p0);
                kVar2 = kVar3;
                z = z2;
            } else {
                wVar = this;
                z = z2;
                kVar2 = kVar3;
                bVar = new in.swiggy.android.widget.rxcards.viewmodels.cta.b(explore, new RIGViewModelV3$getExploreFullMenuVm$2(0, this, w.class, "onClick", "onClick()V", 0), Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_110dp)), Integer.valueOf(kVar3.n(in.swiggy.android.widget.rxcards.c.dimen_174dp)), wVar.p, "impression-favorite-restaurant-item-see-all", "", "explore", "click-favorite-restaurant-item-see-all", "", "explore", 9999, "explore", wVar.p0);
            }
            wVar.E.add(bVar);
            if (z) {
                kVar = kVar2;
                float fN = kVar.n(in.swiggy.android.widget.rxcards.c.dimen_213dp);
                ObservableField observableField = wVar.T;
                Float f2 = (Float) observableField.b;
                if ((f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) < fN) {
                    observableField.f(Float.valueOf(fN));
                }
            } else {
                kVar = kVar2;
            }
        }
        wVar.g1.f(Integer.valueOf(kVar.n(in.swiggy.android.widget.rxcards.c.dimen_10dp)));
        String dishGroupTitle = wVar.p().getData().getDishGroupTitle();
        ObservableField observableField2 = wVar.p1;
        observableField2.f(dishGroupTitle);
        wVar.x1.f(com.google.android.play.core.appupdate.b.v0((String) observableField2.b));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public Map j2() {
        return this.c0;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.listingkit.interfaces.a
    public AnalyticsData l() {
        return this.X;
    }

    public RIGEntity p() {
        return this.W;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.a
    public final void q0(boolean z, boolean z2) {
        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
        boolean isPartOfRdgCollection = p().getIsPartOfRdgCollection();
        in.swiggy.android.mvvm.services.k kVar = this.f78111l;
        float fS = isPartOfRdgCollection ? kVar.s(in.swiggy.android.commonsui.ui.g.dimen_24dp) : kVar.s(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        if (z) {
            mVar.h(fS);
            mVar.j(fS, 0);
        }
        if (z2) {
            mVar.d(fS);
            mVar.f(fS);
        }
        this.e1.f(mVar.a());
        if (p().getIsPartOfRdgCollection()) {
            this.I.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            m();
        }
    }

    public /* synthetic */ w(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2, boolean z, DishGroupViewType dishGroupViewType, boolean z2, int i2) {
        this(rIGEntity, analyticsData, bVar, aVar, (Map) null, aVar2, z, (i2 & 128) != 0 ? DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL : dishGroupViewType, z2);
    }
}
