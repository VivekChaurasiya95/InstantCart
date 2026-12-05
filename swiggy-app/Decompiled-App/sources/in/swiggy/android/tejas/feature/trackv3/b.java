package in.swiggy.android.tejas.feature.trackv3;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.moengage.core.internal.lifecycle.l;
import dagger.internal.e;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.gridsectionfactory.reverse.c;
import in.swiggy.android.tejas.feature.listing.doubleverifytracker.interfaces.IThirdPartyAdsTrackerApi;
import in.swiggy.android.tejas.im.userPrefrence.IUserPreferenceApi;
import in.swiggy.android.tejas.im.userPrefrence.UserPreferenceApiModule;
import in.swiggy.android.tejas.network.d;
import in.swiggy.android.tejas.payment.IRefundsAPI;
import in.swiggy.android.tejas.print.api.IS3UploadApi;
import in.swiggy.android.widget.clustercard.itemwidget.m;
import in.swiggy.android.widget.clustercard.y;
import in.swiggy.android.widget.item.label.g;
import in.swiggy.android.widget.item.meals.i;
import in.swiggy.android.widget.rxcards.f;
import in.swiggy.android.widget.rxcards.viewmodels.item.h;
import in.swiggy.android.widget.rxcards.viewmodels.item.k;
import in.swiggy.android.widget.rxcards.viewmodels.item.p;
import in.swiggy.android.widget.rxcards.viewmodels.item.r;
import in.swiggy.android.widget.rxcards.viewmodels.item.t;
import in.swiggy.android.widget.rxcards.viewmodels.item.u;
import in.swiggy.android.widget.rxcards.viewmodels.j;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.n;
import in.swiggy.android.widget.rxcards.viewmodels.rig.s;
import in.swiggy.android.widget.rxcards.viewmodels.rig.w;
import in.swiggy.android.widget.rxcards.viewmodels.rig.x;
import java.io.File;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import okhttp3.Cache;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements e {
    public static IS3UploadApi A(Retrofit retrofit) {
        in.swiggy.android.tejas.print.module.b.Dependencies.getClass();
        retrofit.getClass();
        IS3UploadApi iS3UploadApi = (IS3UploadApi) retrofit.create(IS3UploadApi.class);
        com.facebook.appevents.internal.e.i(iS3UploadApi);
        return iS3UploadApi;
    }

    public static d B(Context context) {
        in.swiggy.android.tejas.network.retrofit.di.a.INSTANCE.getClass();
        context.getClass();
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        return new d(cacheDir);
    }

    public static IThirdPartyAdsTrackerApi C(Retrofit retrofit) {
        a.INSTANCE.getClass();
        retrofit.getClass();
        IThirdPartyAdsTrackerApi iThirdPartyAdsTrackerApi = (IThirdPartyAdsTrackerApi) retrofit.create(IThirdPartyAdsTrackerApi.class);
        com.facebook.appevents.internal.e.i(iThirdPartyAdsTrackerApi);
        return iThirdPartyAdsTrackerApi;
    }

    public static IUserPreferenceApi D(Retrofit retrofit) {
        IUserPreferenceApi iUserPreferenceApiProvidesUserPreferenceAPI = UserPreferenceApiModule.providesUserPreferenceAPI(retrofit);
        com.facebook.appevents.internal.e.i(iUserPreferenceApiProvidesUserPreferenceAPI);
        return iUserPreferenceApiProvidesUserPreferenceAPI;
    }

    public static in.swiggy.android.widget.item.meals.d a(in.swiggy.android.analytics.interfaces.a aVar, dagger.b bVar, io.reactivex.internal.disposables.a aVar2) {
        return new in.swiggy.android.widget.item.meals.d(aVar, bVar, aVar2);
    }

    public static List b() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.grid_item_widget), LayoutFor.GRID));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b c() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.COLLECTION_CHILD_PARENT, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.search_restaurant_item_v2, new in.swiggy.android.commonsui.model.a(0, 6))));
    }

    public static in.swiggy.android.track.viewmodels.v3.directions.a d(Application application) {
        application.getClass();
        return new in.swiggy.android.track.viewmodels.v3.directions.a(LazyKt.lazy(new l(application, 1)));
    }

    public static List e() {
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.item.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_stacked_favourite)), new in.swiggy.android.gridsectionfactory.annotations.a(k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_favourite_restaurant)), new in.swiggy.android.gridsectionfactory.annotations.a(p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_favourite_restaurant_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_favourite_restaurant_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_swiggyone_popular_brand)), new in.swiggy.android.gridsectionfactory.annotations.a(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_popular_brands)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.item.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_favourite_rest_v4)), new in.swiggy.android.gridsectionfactory.annotations.a(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_dls_favourite_rest_v4)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.item.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_item_brand_banner)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.search_restaurant_item_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_restaurant_card)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_restaurant_layout_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.restaurant_collection_item_dls)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.cta.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.explore_full_menu_layout)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.rdg.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rdg_layout)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.rig.r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rig_layout)), new in.swiggy.android.gridsectionfactory.annotations.a(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rig_layout_v3)), new in.swiggy.android.gridsectionfactory.annotations.a(s.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rig_layout_v4)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.item.s.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_popular_brands_with_sla_info)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.rig.t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rig_layout_toing)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.rig.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rig_layout_toing_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.rxcards.viewmodels.rdg.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rdg_layout_toing)), new in.swiggy.android.gridsectionfactory.annotations.a(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_rdg_layout_toing_v2)), new in.swiggy.android.gridsectionfactory.annotations.a(x.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_restaurant_card)));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b f() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.MENU_SCROLL, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_item, new in.swiggy.android.commonsui.model.a(0, 2))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b g() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.FOOD_PARENT, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.grid_item_stacked_favourite, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b h(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        PreFetchMapKey preFetchMapKey = PreFetchMapKey.IM_HOME_LAUNCH;
        ListBuilder listBuilderB = z.b();
        listBuilderB.add(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v3, new in.swiggy.android.commonsui.model.a(0, 10)));
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
            listBuilderB.add(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_ygti_collection, new in.swiggy.android.commonsui.model.a(0, 3)));
        }
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(preFetchMapKey, z.a(listBuilderB));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b i() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_SEARCH_PARENT, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v3, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b j() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_SPLIT_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.widget_instamart_item.f.grid_open_full_item_v3, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static in.swiggy.android.inappupdate.e k(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        return new in.swiggy.android.inappupdate.e(sharedPreferences);
    }

    public static c l() {
        return new c(a0.j(new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_toggle_image_item, "grid_toggle_image_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_toggle_lottie_item, "grid_toggle_lottie_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_category_collection, "grid_category_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_yaml_collection, "grid_yaml_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_item_value_perception_widget, "grid_item_value_perception_widget"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_yaml_dynamic_collection, "grid_yaml_dynamic_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_recently_browsed_dynamic_collection, "grid_recently_browsed_dynamic_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_recently_browsed_collection, "grid_recently_browsed_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v3, "grid_open_item_v3"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v4_price_first, "grid_open_item_v4_price_first"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_themed_open_item_v4_price_first, "grid_themed_open_item_v4_price_first"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_bxgy_freebie, "grid_bxgy_freebie"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_item_pass_price_first, "grid_item_pass_price_first"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_festive_ygti_v2_price_first, "grid_festive_ygti_v2_price_first"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v4, "grid_open_item_v4"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v4_lite, "grid_open_item_v4_lite"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_full_item_v3, "grid_open_full_item_v3"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_xsmall_item_v3, "grid_open_xsmall_item_v3"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_v3_cross_sell, "grid_open_item_v3_cross_sell"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item, "grid_full_width_horizontal_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_ygti_v2, "grid_ygti_v2"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_festive_ygti, "grid_festive_ygti"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_festive_ygti_v2, "grid_festive_ygti_v2"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_top_picks, "grid_top_picks"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.three_column_card_item, "three_column_card_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_open_item_horizontal, "grid_open_item_horizontal"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_steal_open_item_v3, "grid_steal_open_item_v3"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_ygti_collection, "grid_ygti_collection"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_shopping_list_collection_item, "grid_shopping_list_collection_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget_instamart_item.f.grid_video_reel_item, "grid_video_reel_item")));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b m() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IRCTC_LAUNCH, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.search_restaurant_item_v2, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static List n() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.item.meals.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.grid_meal_item)));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static Cache o(d dVar) {
        in.swiggy.android.tejas.network.retrofit.di.a.INSTANCE.getClass();
        dVar.getClass();
        return new Cache(dVar.a(), dVar.b());
    }

    public static in.swiggy.android.tejas.payment.manager.d p(IRefundsAPI iRefundsAPI) {
        in.swiggy.android.tejas.payment.module.a.INSTANCE.getClass();
        return new in.swiggy.android.tejas.payment.manager.d(iRefundsAPI);
    }

    public static c q() {
        return new c(a0.j(new in.swiggy.android.gridsectionfactory.reverse.a(f.search_restaurant_item_v2, "search_restaurant_item_v2"), new in.swiggy.android.gridsectionfactory.reverse.a(f.item_rig_layout, "item_rig_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(f.item_rdg_layout, "item_rdg_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(f.search_restaurant_item_dls, "search_restaurant_item_dls"), new in.swiggy.android.gridsectionfactory.reverse.a(f.grid_item_stacked_favourite, "grid_item_stacked_favourite"), new in.swiggy.android.gridsectionfactory.reverse.a(f.grid_item_popular_brands, "grid_item_popular_brands"), new in.swiggy.android.gridsectionfactory.reverse.a(f.grid_item_favourite_restaurant, "grid_item_favourite_restaurant"), new in.swiggy.android.gridsectionfactory.reverse.a(f.grid_item_favourite_restaurant_v2, "grid_item_favourite_restaurant_v2"), new in.swiggy.android.gridsectionfactory.reverse.a(f.search_restaurant_item_dls_with_background, "search_restaurant_item_dls_with_background"), new in.swiggy.android.gridsectionfactory.reverse.a(f.search_restuarant_item_for_search_page, "search_restuarant_item_for_search_page"), new in.swiggy.android.gridsectionfactory.reverse.a(f.item_horizontal_menu_layout, "item_horizontal_menu_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(f.item_horizontal_menu_compact_layout, "item_horizontal_menu_compact_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(f.item_horizontal_restaurant_dish_layout, "item_horizontal_restaurant_dish_layout")));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b r() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.SEARCH_SCROLL, EmptyList.f87280a);
    }

    public static in.swiggy.android.tejas.feature.voiceDirections.api.a s(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.voiceDirections.module.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.feature.voiceDirections.api.a.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.feature.voiceDirections.api.a) objCreate;
    }

    public static List t() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.item.label.e.layout_item_label_v2);
        LayoutFor layoutFor = LayoutFor.LIST;
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.widget.item.label.d.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.item.label.e.split_card_label), layoutFor));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.tejas.apiServices.c u(Retrofit retrofit) {
        in.swiggy.android.tejas.oldapi.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.apiServices.c.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.apiServices.c) objCreate;
    }

    public static in.swiggy.android.track.addressUpdate.api.b v(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.android.track.addressUpdate.api.b bVar = (in.swiggy.android.track.addressUpdate.api.b) retrofit.create(in.swiggy.android.track.addressUpdate.api.b.class);
        com.facebook.appevents.internal.e.i(bVar);
        return bVar;
    }

    public static void w(Retrofit retrofit) {
        in.swiggy.android.tejas.oldapi.b.Companion.getClass();
        retrofit.create(in.swiggy.android.tejas.apiServices.e.class).getClass();
        throw new ClassCastException();
    }

    public static in.swiggy.android.feature.landing.analytics.c x(String str) {
        str.getClass();
        return new in.swiggy.android.feature.landing.analytics.c(str, 6);
    }

    public static in.swiggy.android.tejas.apiServices.h y(Retrofit retrofit) {
        in.swiggy.android.tejas.oldapi.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.apiServices.h.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.apiServices.h) objCreate;
    }

    public static c z() {
        return new c(z.c(new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.widget.item.expandablecta.b.layout_expandable_label, "layout_expandable_label")));
    }
}
