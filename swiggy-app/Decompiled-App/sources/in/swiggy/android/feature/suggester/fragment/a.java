package in.swiggy.android.feature.suggester.fragment;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dagger.internal.e;
import in.swiggy.android.apputils.bottombar.c;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.m0;
import in.swiggy.android.discovery.pageskeleton.datamanager.b;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.instamart_widgets.featuredproducts.h;
import in.swiggy.android.instamart_widgets.featuredproducts.i;
import in.swiggy.android.instamart_widgets.featuredproducts.l;
import in.swiggy.android.instamart_widgets.featuredproducts.o;
import in.swiggy.android.instamart_widgets.inlinebanner.d;
import in.swiggy.android.instamart_widgets.pdp.offerpanel.g;
import in.swiggy.android.instamart_widgets.pdp.offerpanel.j;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements e {
    public static in.swiggy.android.instamart.deeplink.a a(b bVar, c cVar, in.swiggy.android.differentialapps.b bVar2) {
        return new in.swiggy.android.instamart.deeplink.a(bVar, cVar, bVar2);
    }

    public static in.swiggy.android.gridsectionfactory.view.a b(ImmutableMap immutableMap) {
        immutableMap.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            ArrayList<in.swiggy.android.gridsectionfactory.annotations.a> arrayList2 = new ArrayList();
            for (Object obj : list) {
                LayoutFor layoutFor = ((in.swiggy.android.gridsectionfactory.annotations.a) obj).f51705c;
                if (layoutFor == LayoutFor.GRID || layoutFor == LayoutFor.BOTH) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            for (in.swiggy.android.gridsectionfactory.annotations.a aVar : arrayList2) {
                arrayList3.add(new Pair(aVar.f51704a, aVar.b));
            }
            f0.u(arrayList3, arrayList);
        }
        Map mapN = p0.n(arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = immutableMap.entrySet().iterator();
        while (it2.hasNext()) {
            List list2 = (List) ((Map.Entry) it2.next()).getValue();
            ArrayList<in.swiggy.android.gridsectionfactory.annotations.a> arrayList5 = new ArrayList();
            for (Object obj2 : list2) {
                LayoutFor layoutFor2 = ((in.swiggy.android.gridsectionfactory.annotations.a) obj2).f51705c;
                if (layoutFor2 == LayoutFor.LIST || layoutFor2 == LayoutFor.BOTH) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList(b0.q(arrayList5, 10));
            for (in.swiggy.android.gridsectionfactory.annotations.a aVar2 : arrayList5) {
                arrayList6.add(new Pair(aVar2.f51704a, aVar2.b));
            }
            f0.u(arrayList6, arrayList4);
        }
        return new in.swiggy.android.gridsectionfactory.view.a(mapN, p0.n(arrayList4));
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b c() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_SEARCH_PARENT, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.inline_banner_layout, new in.swiggy.android.commonsui.model.a(0, 1))));
    }

    public static in.swiggy.android.instamart.api.b d(Retrofit retrofit) {
        return (in.swiggy.android.instamart.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.instamart.api.b.class);
    }

    public static in.swiggy.android.discovery.instamart.b e(in.swiggy.android.analytics.impl.a aVar, in.swiggy.android.analytics.newrelic.b bVar) {
        aVar.getClass();
        bVar.getClass();
        return new in.swiggy.android.discovery.instamart.b(aVar, bVar);
    }

    public static List f() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.oos_layout);
        LayoutFor layoutFor = LayoutFor.BOTH;
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.oos.c.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.inline_banner_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_inline_product_collection_section), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.grid_inline_product_collection_section_dw), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(82, f.item_featured_products_highlight), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(Ed448PrivateKeyParameters.SIGNATURE_SIZE, f.item_instaup_feature), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.infowidget.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.info_widget_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.actioncard.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.action_card_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.content.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.description_text), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.content.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.description_image), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.infocard.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.info_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.infocard.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.external_info_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.table_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.tabular.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.table_row_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_im_pdp_offer_panels), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.offerpanel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.im_pdp_offer_card_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.offerpanel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_offer_panel_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.im_offer_pannel_item_v2), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.pdp.productdetailscta.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_product_details_cta), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.rxdescription.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets_kit.d.layout_rx_desc)), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.searchresults.shimmer.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.srp_shimmer_layout_ai), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.crossitems.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_cross_sell_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.instamartfeedback.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_im_feedback), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.searchresults.nofilter.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.search_no_filter_items), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.colorvariant.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.color_variant_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.colorvariant.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.color_variant_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.imagevariant.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.image_variant_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.imagevariant.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.image_variant_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.quantityvariant.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.quantity_variant_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.quantityvariant.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.quantity_variant_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.sizevariant.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.size_variant_layout), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.sizevariant.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.size_variant_item), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.headerwidget.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.widget_header), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.item_user_pass_widget), layoutFor));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static List g() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.multivariant_layout);
        LayoutFor layoutFor = LayoutFor.BOTH;
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.multivariant.viewmodel.f.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.instamart_widgets.multivariant.viewmodel.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_native_grid_shimmer), layoutFor));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.analytics.newrelic.f h(SharedPreferences sharedPreferences, dagger.a aVar) {
        sharedPreferences.getClass();
        aVar.getClass();
        return new in.swiggy.android.analytics.newrelic.f(sharedPreferences, new in.swiggy.android.food.feature.offers.bottomsheet.a(aVar, 24));
    }

    public static in.swiggy.android.gridsectionfactory.reverse.b i(ImmutableSet immutableSet) {
        immutableSet.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            for (in.swiggy.android.gridsectionfactory.reverse.a aVar : ((in.swiggy.android.gridsectionfactory.reverse.c) it.next()).f51723a) {
                linkedHashMap.put(Integer.valueOf(aVar.f51721a), aVar.b);
            }
        }
        return new in.swiggy.android.gridsectionfactory.reverse.b(linkedHashMap);
    }

    public static in.swiggy.android.clusterwidget.masthead.b j(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, b bVar, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, in.swiggy.android.commons.utils.a aVar, c0 c0Var, in.swiggy.android.clusterwidget.masthead.d dVar) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        aVar.getClass();
        c0Var.getClass();
        dVar.getClass();
        return new in.swiggy.android.clusterwidget.masthead.b(cVar, kVar, bVar, c0Var, businessLine, sharedPreferences, discoveryType, true, null, aVar, dVar);
    }

    public static in.swiggy.android.mxn.analytics.d k(String str, String str2, String str3, in.swiggy.android.mxn.analytics.c cVar, SharedPreferences sharedPreferences) {
        str.getClass();
        sharedPreferences.getClass();
        return new in.swiggy.android.mxn.analytics.d(str, str2, str3, cVar, sharedPreferences);
    }

    public static in.swiggy.android.fragmentservices.interfaces.a l(in.swiggy.android.feature.web.a aVar, SuggesterFragment suggesterFragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        suggesterFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        return new in.swiggy.android.fragmentservices.interfaces.a(aVar, suggesterFragment.a0(), cVar, sharedPreferences, "Home", null, null, 96);
    }

    public static in.swiggy.android.discovery.services.a m(in.swiggy.android.feature.web.a aVar, VoucherDetailCardFragment voucherDetailCardFragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2) {
        aVar.getClass();
        voucherDetailCardFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, voucherDetailCardFragment, cVar, sharedPreferences, "", aVar2);
    }

    public static in.swiggy.android.discovery.services.a n(in.swiggy.android.feature.web.a aVar, SplitPageOverlayFragment splitPageOverlayFragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2) {
        aVar.getClass();
        splitPageOverlayFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, splitPageOverlayFragment, cVar, sharedPreferences, "", aVar2);
    }

    public static DiscoveryType o() {
        DiscoveryType discoveryType = DiscoveryType.LANDING;
        com.facebook.appevents.internal.e.i(discoveryType);
        return discoveryType;
    }

    public static io.reactivex.internal.disposables.a p(IrctcFragment irctcFragment) {
        irctcFragment.getClass();
        io.reactivex.disposables.a aVar = ((in.swiggy.android.irctc.fragment.d) irctcFragment.u1()).a2;
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.food.interfaces.a q(IFeatureFlags iFeatureFlags, c0 c0Var, in.swiggy.android.commons.utils.a aVar) {
        iFeatureFlags.getClass();
        c0Var.getClass();
        aVar.getClass();
        return in.swiggy.android.food.dagger.a.f50784a[((in.swiggy.android.dependencyconfig.d) aVar).a().ordinal()] == 1 ? new in.swiggy.android.food.pageviewmodels.b0(c0Var) : new in.swiggy.android.food.pageviewmodels.a(iFeatureFlags);
    }

    public static void r(io.reactivex.processors.b bVar) {
        bVar.getClass();
    }

    public static io.reactivex.processors.c s() {
        return new io.reactivex.processors.c();
    }

    public static Handler t() {
        return new Handler(Looper.getMainLooper());
    }

    public static in.swiggy.android.feature.search.collections.e u(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.commonsui.lifecycle.a v(SplitPageOverlayFragment splitPageOverlayFragment) {
        splitPageOverlayFragment.getClass();
        in.swiggy.android.commonsui.lifecycle.a aVar = (in.swiggy.android.commonsui.lifecycle.a) splitPageOverlayFragment.V1.getF87262a();
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static MutableLiveData w() {
        return new MutableLiveData();
    }

    public static MutableLiveData x() {
        return new MutableLiveData();
    }

    public static in.swiggy.android.feature.landing.analytics.c y() {
        return new in.swiggy.android.feature.landing.analytics.c("explore-dish-widget", 1);
    }

    public static in.swiggy.android.feature.landing.analytics.c z(String str) {
        return m0.z(str, str);
    }
}
