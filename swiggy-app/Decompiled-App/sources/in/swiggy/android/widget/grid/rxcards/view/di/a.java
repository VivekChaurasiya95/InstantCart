package in.swiggy.android.widget.grid.rxcards.view.di;

import android.content.SharedPreferences;
import dagger.internal.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.tejas.feature.ipl.IMatchHoursAPI;
import in.swiggy.android.widget.instamart.item.grid.viewModel.a1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.a2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.b2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.c0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.d1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.g0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.l0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.l2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.n2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.o2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.p0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.p2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.reels.d;
import in.swiggy.android.widget.instamart.item.grid.viewModel.s0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.v0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.x1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.y0;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.android.widget.rxcards.f;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.android.widgetitem.dishfirst.h;
import in.swiggy.android.widgetitem.dishfirst.j;
import in.swiggy.android.widgetitem.dishfirst.k;
import in.swiggy.android.widgetitem.dishfirst.l;
import in.swiggy.android.widgetitem.dishfirst.o;
import in.swiggy.android.widgetitem.dishfirst.p;
import in.swiggy.android.widgetitem.dishfirst.q;
import in.swiggy.android.widgetitem.dishfirst.t;
import in.swiggy.android.widgetitem.dishfirst.u;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements e {
    public static in.swiggy.android.widget.instamart.item.kit.dependencies.a a(in.swiggy.android.mxn.feature.floatingwidget.view.a aVar, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar, aVar2);
    }

    public static in.swiggy.matchhours.data.a b(IMatchHoursAPI iMatchHoursAPI) {
        return new in.swiggy.matchhours.data.a(iMatchHoursAPI);
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b c() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.COLLECTION_PARENT, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.search_restaurant_item_v2, new in.swiggy.android.commonsui.model.a(0, 1))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b d() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.DINEOUT_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(x.item_generic_dinersone_rx_mini, new in.swiggy.android.commonsui.model.a(0, 3))));
    }

    public static List e() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.dineout_restaurant_listing_item_v2), LayoutFor.LIST));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static List f() {
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_item)), new in.swiggy.android.gridsectionfactory.annotations.a(p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_item_value_offer)), new in.swiggy.android.gridsectionfactory.annotations.a(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_immersive_item)), new in.swiggy.android.gridsectionfactory.annotations.a(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_immersive_compact_item_value_saver)), new in.swiggy.android.gridsectionfactory.annotations.a(k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_immersive_compact_item)), new in.swiggy.android.gridsectionfactory.annotations.a(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_compact_item)), new in.swiggy.android.gridsectionfactory.annotations.a(q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_revamped_item_toing)), new in.swiggy.android.gridsectionfactory.annotations.a(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_revamped_item_toing_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_revamped_item_toing_bold_v2)));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b g() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.MENU_PARENT, a0.j(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_item, new in.swiggy.android.commonsui.model.a(0, 4)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_immersive_compact_item, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b h() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.FOOD_SCROLL, a0.j(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.search_restaurant_item_v2, new in.swiggy.android.commonsui.model.a(0, 3)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.grid_item_favourite_restaurant_v2, new in.swiggy.android.commonsui.model.a(6, 0)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.grid_item_stacked_favourite, new in.swiggy.android.commonsui.model.a(0, 6))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b i() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_COLLECTION_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_full_item_v3, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b j() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_MXN_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v3, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b k() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_SEARCH_SCROLL, a0.j(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v4, new in.swiggy.android.commonsui.model.a(0, 6)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v4_price_first, new in.swiggy.android.commonsui.model.a(0, 6)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_xsmall_item_v3, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static List l() {
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(o2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_item_value_perception_widget)), new in.swiggy.android.gridsectionfactory.annotations.a(h1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_v3)), new in.swiggy.android.gridsectionfactory.annotations.a(m0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_item_pass)), new in.swiggy.android.gridsectionfactory.annotations.a(l0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_item_pass_price_first)), new in.swiggy.android.gridsectionfactory.annotations.a(q1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_v4)), new in.swiggy.android.gridsectionfactory.annotations.a(m1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_v4_price_first)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_bxgy_freebie)), new in.swiggy.android.gridsectionfactory.annotations.a(k2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_themed_open_item_v4_price_first)), new in.swiggy.android.gridsectionfactory.annotations.a(k1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_v4_lite)), new in.swiggy.android.gridsectionfactory.annotations.a(a1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_full_item_v3)), new in.swiggy.android.gridsectionfactory.annotations.a(x1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_xsmall_item_v3)), new in.swiggy.android.gridsectionfactory.annotations.a(d1.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_v3_cross_sell)), new in.swiggy.android.gridsectionfactory.annotations.a(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item)), new in.swiggy.android.gridsectionfactory.annotations.a(p2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_ygti_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_festive_ygti)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.x.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_festive_ygti_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.z.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_festive_ygti_v2_price_first)), new in.swiggy.android.gridsectionfactory.annotations.a(n2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_top_picks)), new in.swiggy.android.gridsectionfactory.annotations.a(m2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_top_picks_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(l2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.three_column_card_item)), new in.swiggy.android.gridsectionfactory.annotations.a(g0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_open_item_horizontal)), new in.swiggy.android.gridsectionfactory.annotations.a(h2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_steal_open_item_v3)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_category_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(p0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_recently_browsed_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(v0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_ygti_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(y0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_yaml_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.mxn.instamart.grid.viewModel.items.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_recently_browsed_dynamic_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.mxn.instamart.grid.viewModel.items.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_yaml_dynamic_collection)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_toggle_image_item)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.instamart.item.grid.viewModel.t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_toggle_lottie_item)), new in.swiggy.android.gridsectionfactory.annotations.a(s0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_shopping_list_collection_item)), new in.swiggy.android.gridsectionfactory.annotations.a(a2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_pre_booked_item)), new in.swiggy.android.gridsectionfactory.annotations.a(b2.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.im_ck_prebook_price_details)), new in.swiggy.android.gridsectionfactory.annotations.a(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_video_reel_item)), new in.swiggy.android.gridsectionfactory.annotations.a(h0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_instamart_item.f.grid_item_collection_placeholder)));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b m() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IRCTC_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widgetitem.dishfirst.x.grid_dish_compact_item, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.widget.restaurant.card.compose.factory.e n(in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, i iVar, in.swiggy.android.apputils.usecase.d dVar, c cVar, in.swiggy.android.mvvm.services.k kVar, io.reactivex.processors.c cVar2) {
        aVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        iVar.getClass();
        cVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        return new in.swiggy.android.widget.restaurant.card.compose.factory.e(aVar, sharedPreferences, iFeatureFlags, aVar2, iVar, dVar, new io.reactivex.disposables.a(), cVar, kVar, cVar2);
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b o() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.SEARCH_PARENT, EmptyList.f87280a);
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b p() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.SEARCH_SUGGESTION, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.search_restuarant_item_for_search_page, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static List q() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.item.expandable.cta.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.item.expandablecta.b.layout_expandable_label), LayoutFor.LIST));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static in.swiggy.grouporder.data.api.a r(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.grouporder.data.api.a aVar = (in.swiggy.grouporder.data.api.a) retrofit.create(in.swiggy.grouporder.data.api.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.gridsectionfactory.reverse.c s() {
        return new in.swiggy.android.gridsectionfactory.reverse.c(z.c(new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget.item.label.e.layout_item_label_v2, "layout_item_label_v2")));
    }

    public static in.swiggy.android.gridsectionfactory.reverse.c t() {
        return new in.swiggy.android.gridsectionfactory.reverse.c(z.c(new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget.item.unserviceable.restaurant.c.item_unserviceable_layout, "item_unserviceable_layout")));
    }
}
