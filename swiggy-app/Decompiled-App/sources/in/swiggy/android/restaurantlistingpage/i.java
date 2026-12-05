package in.swiggy.android.restaurantlistingpage;

import android.os.Build;
import android.os.Bundle;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.tracking.m;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.restaurantlistingpage.repeatitems.HorizontalDishItemSource;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.repeatitem.model.HorizontalDishItemEntity;
import in.swiggy.android.tejas.feature.listing.restaurantcollection.model.RestaurantCollectionCtaItem;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.listing.rig.model.SRPOfferVariantType;
import in.swiggy.android.view.SwiggyImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.base.g {
    public final f D;
    public Serializable E;
    public HashMap F;
    public RequestContextMetadata G;
    public int H;
    public g I;
    public dagger.a J;
    public dagger.b K;
    public dagger.b L;
    public in.swiggy.android.apputils.configurablerating.b M;
    public dagger.a N;
    public final k0 O;
    public final ArrayList P;
    public final ObservableInt Q;
    public final ObservableInt R;
    public int S;
    public int T;
    public final ObservableFloat U;
    public final in.swiggy.android.listingkit.f V;
    public final m W;

    public i(f fVar) {
        fVar.getClass();
        this.D = fVar;
        this.O = new k0(true, "explore", false, new in.swiggy.android.mvvm.viewmodels.address.e(this, 13), new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 18), null, 352);
        ArrayList arrayList = new ArrayList();
        this.P = arrayList;
        this.Q = new ObservableInt(0);
        this.R = new ObservableInt(0);
        this.U = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.V = new in.swiggy.android.listingkit.f((List) arrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.W = new m(this, 3);
    }

    public static String p4(HorizontalDishItemEntity horizontalDishItemEntity, String str) {
        if (str == null) {
            str = "{}";
        }
        return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(str, "frequentscreen", "1"), "totalReorderItems", String.valueOf(horizontalDishItemEntity.getMenuItems().size())), "horizontalTiles", String.valueOf(Math.min(horizontalDishItemEntity.getHorizontalDishCount(), horizontalDishItemEntity.getMenuItems().size())));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.restaurantlistingpage.repeatitems.g bVar;
        int i2 = 0;
        this.Q.f(0);
        ArrayList arrayList = this.P;
        arrayList.clear();
        g gVar = this.I;
        if (gVar == null) {
            Intrinsics.l("restuarantListingDataRepository");
            throw null;
        }
        Serializable serializable = gVar.f62862a;
        if (serializable != null) {
            this.E = serializable;
        }
        Bundle bundle = this.f57508a;
        if (bundle != null) {
            Serializable serializable2 = bundle.getSerializable("arg_search_result_data");
            if (serializable2 != null) {
                this.F = (HashMap) serializable2;
            }
            Serializable serializable3 = bundle.getSerializable("ARG_CONTEXTMETADATA");
            if (serializable3 != null) {
                this.G = (RequestContextMetadata) serializable3;
            }
            this.H = bundle.getInt("ARG_POSITION");
        }
        dagger.b bVar2 = this.L;
        if (bVar2 == null) {
            Intrinsics.l("landingViewCartViewModelInjector");
            throw null;
        }
        k0 k0Var = this.O;
        bVar2.injectMembers(k0Var);
        k0Var.L();
        k0Var.b0(true, false);
        k0Var.k2.z(new j(this, 10));
        r4();
        q4();
        Serializable serializable4 = this.E;
        boolean z = serializable4 instanceof HorizontalDishItemEntity;
        if ((z ? (HorizontalDishItemEntity) serializable4 : null) == null) {
            boolean z2 = serializable4 instanceof RestaurantCollectionCtaItem;
            if ((z2 ? (RestaurantCollectionCtaItem) serializable4 : null) != null) {
                RestaurantCollectionCtaItem restaurantCollectionCtaItem = z2 ? (RestaurantCollectionCtaItem) serializable4 : null;
                if (restaurantCollectionCtaItem != null) {
                    Iterator it = restaurantCollectionCtaItem.getDishGroup().iterator();
                    while (true) {
                        int i3 = i2;
                        if (!it.hasNext()) {
                            break;
                        }
                        i2 = i3 + 1;
                        RIGEntity rIGEntity = (RIGEntity) it.next();
                        AnalyticsData restaurantAnalyticsData = rIGEntity.getData().getRestaurantAnalyticsData();
                        if (restaurantAnalyticsData != null) {
                            restaurantAnalyticsData.setPosition(Integer.valueOf(i2));
                        }
                        AnalyticsData restaurantAnalyticsData2 = rIGEntity.getData().getRestaurantAnalyticsData();
                        if (restaurantAnalyticsData2 != null) {
                            AnalyticsData restaurantAnalyticsData3 = rIGEntity.getData().getRestaurantAnalyticsData();
                            String context = restaurantAnalyticsData3 != null ? restaurantAnalyticsData3.getContext() : null;
                            if (context == null) {
                                context = "{}";
                            }
                            String str = context;
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                jSONObject.put("unorderableScreen", "1");
                                String string = JSONObjectInstrumentation.toString(jSONObject);
                                string.getClass();
                                str = string;
                            } catch (JSONException e2) {
                                w.l("SearchUtils", e2);
                            }
                            restaurantAnalyticsData2.setContext(str);
                        }
                        dagger.a aVar = this.J;
                        if (aVar == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj, i3, rIGEntity, arrayList, null, null, null, null, 120);
                        if (aVarB != null) {
                            arrayList.add(aVarB);
                        }
                    }
                }
            }
        } else {
            HorizontalDishItemEntity horizontalDishItemEntity = z ? (HorizontalDishItemEntity) serializable4 : null;
            if (horizontalDishItemEntity != null) {
                int i4 = 0;
                for (ListingMenuItem listingMenuItem : horizontalDishItemEntity.getMenuItems()) {
                    int i5 = i4 + 1;
                    AnalyticsData itemAnalyticsData = listingMenuItem.getItemAnalyticsData();
                    if (itemAnalyticsData != null) {
                        itemAnalyticsData.setPosition(Integer.valueOf(this.H));
                    }
                    if (itemAnalyticsData != null) {
                        itemAnalyticsData.setContext(p4(horizontalDishItemEntity, itemAnalyticsData.getContext()));
                    }
                    AnalyticsData restaurantAnalyticsData4 = listingMenuItem.getRestaurantAnalyticsData();
                    if (restaurantAnalyticsData4 != null) {
                        restaurantAnalyticsData4.setPosition(Integer.valueOf(this.H));
                    }
                    AnalyticsData restaurantAnalyticsData5 = listingMenuItem.getRestaurantAnalyticsData();
                    if (restaurantAnalyticsData5 != null) {
                        restaurantAnalyticsData5.setContext(p4(horizontalDishItemEntity, itemAnalyticsData != null ? itemAnalyticsData.getContext() : null));
                    }
                    HashMap map = this.F;
                    HashMap map2 = map != null ? new HashMap(map) : null;
                    SRPOfferVariantType sRPOfferVariantTypeA = horizontalDishItemEntity.getDishSrpOfferVariantType();
                    sRPOfferVariantTypeA.getClass();
                    SRPOfferVariantType sRPOfferVariantType = SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT;
                    RequestContextMetadata requestContextMetadata = this.G;
                    if (sRPOfferVariantTypeA == sRPOfferVariantType) {
                        io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
                        HorizontalDishItemSource horizontalDishItemSource = HorizontalDishItemSource.REST_LISTING;
                        in.swiggy.android.apputils.configurablerating.b bVar3 = this.M;
                        if (bVar3 == null) {
                            Intrinsics.l("configurableRatingUtil");
                            throw null;
                        }
                        bVar = new in.swiggy.android.restaurantlistingpage.repeatitems.g(listingMenuItem, itemAnalyticsData, aVar2, i5, map2, requestContextMetadata, horizontalDishItemSource, bVar3);
                    } else {
                        io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
                        HorizontalDishItemSource horizontalDishItemSource2 = HorizontalDishItemSource.REST_LISTING;
                        in.swiggy.android.apputils.configurablerating.b bVar4 = this.M;
                        if (bVar4 == null) {
                            Intrinsics.l("configurableRatingUtil");
                            throw null;
                        }
                        bVar = new in.swiggy.android.restaurantlistingpage.repeatitems.b(listingMenuItem, itemAnalyticsData, aVar3, i5, map2, requestContextMetadata, horizontalDishItemSource2, bVar4, horizontalDishItemEntity.getMenuItems().size() == 1);
                    }
                    SRPOfferVariantType sRPOfferVariantTypeA2 = horizontalDishItemEntity.getDishSrpOfferVariantType();
                    sRPOfferVariantTypeA2.getClass();
                    bVar.X = sRPOfferVariantTypeA2;
                    bVar.Q = i4 == 0;
                    bVar.R = i4 == horizontalDishItemEntity.getMenuItems().size() - 1;
                    dagger.b bVar5 = this.K;
                    if (bVar5 == null) {
                        Intrinsics.l("horizontalItemDishViewModelInjector");
                        throw null;
                    }
                    bVar5.injectMembers(bVar);
                    bVar.init();
                    arrayList.add(bVar);
                    i4 = i5;
                }
            }
        }
        RestaurantListingFragment restaurantListingFragment = this.D.f62858e;
        if (restaurantListingFragment.getView() != null) {
            SwiggyImageView swiggyImageView = ((in.swiggy.android.restaurantlistingpage.databinding.a) restaurantListingFragment.t1()).w;
            swiggyImageView.getClass();
            swiggyImageView.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(swiggyImageView, 17), 300L);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        g gVar = this.I;
        if (gVar == null) {
            Intrinsics.l("restuarantListingDataRepository");
            throw null;
        }
        gVar.f62862a = null;
        super.onDestroy();
    }

    public final void q4() {
        this.S = f4().a(in.swiggy.android.dish.d.shadow_ambient_2);
        this.T = f4().a(in.swiggy.android.dish.d.shadow_spot_2);
        this.U.f(f4().s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_6dp));
    }

    public final void r4() {
        boolean z = this.O.k2.b;
        ObservableInt observableInt = this.R;
        if (z) {
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_128dp));
        } else if (z) {
            p.j();
        } else {
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_44dp));
        }
    }
}
