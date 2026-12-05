package in.swiggy.android.dagger.gifting;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import dagger.internal.e;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.dagger.m0;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.dodigitalmenu.usecase.h;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.u;
import in.swiggy.android.dovoucher.viewmodels.f;
import in.swiggy.android.feature.landing.analytics.c;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nudgeFramework.d;
import in.swiggy.android.p;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.koordinates.compass.core.b;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements e {
    public static c A(String str) {
        return m0.z(str, str);
    }

    public static c B(String str) {
        return m0.z(str, str);
    }

    public static MutableLiveData C() {
        return new MutableLiveData();
    }

    public static in.swiggy.android.dineout.cart.a a(in.swiggy.android.dineout.api.c cVar, g gVar, b bVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.repositories.interfaces.a aVar) {
        return new in.swiggy.android.dineout.cart.a(cVar, gVar, bVar, cVar2, aVar);
    }

    public static c0 b(SharedPreferences sharedPreferences, k kVar, b bVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, d dVar, in.swiggy.android.compass.defaulting.d dVar2, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.discovery.models.d dVar3, in.swiggy.android.splashcommon.b bVar3) {
        return new c0(sharedPreferences, kVar, bVar, aVar, aVar2, dVar, dVar2, bVar2, dVar3, bVar3);
    }

    public static x c(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.repositories.interfaces.a aVar, io.reactivex.internal.disposables.a aVar2, dagger.a aVar3, b bVar, String str, in.swiggy.android.donetwork.repositories.a aVar4, in.swiggy.android.donetwork.repositories.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, in.swiggy.android.dochatbot.mapper.a aVar5) {
        return new x(kVar, cVar, cVar2, aVar, aVar2, aVar3, bVar, str, aVar4, bVar2, bVar3, aVar5);
    }

    public static in.swiggy.android.mxn.feature.dineout.entityTile.ui.g d(com.moengage.core.internal.repository.e eVar) {
        return new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 20);
    }

    public static List e() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_small_tile);
        LayoutFor layoutFor = LayoutFor.GRID;
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(t.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_small_tile_with_paybill_cta), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_luxe_tile), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_explore_more_card), layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.dodineoutwidgets.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_content_banner), layoutFor));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.dish.impl.a f() {
        return new in.swiggy.android.dish.impl.a();
    }

    public static h g(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        return new h(aVar);
    }

    public static in.swiggy.android.imCart.customisation.viewModel.b h(in.swiggy.android.giftingCart.d dVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, j jVar, in.swiggy.android.listingkit.interfaces.k kVar2, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar) {
        dVar.getClass();
        kVar.getClass();
        cVar.getClass();
        jVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        return new in.swiggy.android.imCart.customisation.viewModel.b(dVar.f51641a, kVar, cVar, jVar, kVar2, sharedPreferences, aVar, true);
    }

    public static in.swiggy.android.dash.postorder.b i(in.swiggy.android.navigation.a aVar, SharedPreferences sharedPreferences, b bVar, in.swiggy.android.compass.defaulting.d dVar) {
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        return new in.swiggy.android.dash.postorder.b(aVar, sharedPreferences, bVar, dVar);
    }

    public static in.swiggy.android.overlays.preSearchOverlay.b j(in.swiggy.android.overlays.c cVar, in.swiggy.android.tejas.feature.themeDrop.a aVar, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.differentialapps.b bVar2) {
        cVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        return new in.swiggy.android.overlays.preSearchOverlay.b(cVar, aVar, LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(bVar, 4)), bVar2);
    }

    public static List k() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dovoucher.c.item_voucher_card_dineout);
        LayoutFor layoutFor = LayoutFor.GRID;
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.dovoucher.viewmodels.j.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dovoucher.c.item_dine_cash_voucher_card_dineout), layoutFor));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static in.swiggy.android.clusterwidget.masthead.b l(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, boolean z, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.apputils.c0 c0Var) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        aVar.getClass();
        c0Var.getClass();
        return new in.swiggy.android.clusterwidget.masthead.b(cVar, kVar, bVar, c0Var, businessLine, sharedPreferences, discoveryType, z, null, aVar, null);
    }

    public static in.swiggy.android.clusterwidget.masthead.b m(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, boolean z, Boolean bool, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.apputils.c0 c0Var) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        aVar.getClass();
        c0Var.getClass();
        return new in.swiggy.android.clusterwidget.masthead.b(cVar, kVar, bVar, c0Var, businessLine, sharedPreferences, discoveryType, z, bool, aVar, null);
    }

    public static BusinessLine n() {
        BusinessLine businessLine = BusinessLine.DigitalMenu;
        com.facebook.appevents.internal.e.i(businessLine);
        return businessLine;
    }

    public static in.swiggy.android.discovery.services.a o(in.swiggy.android.feature.web.a aVar, DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2) {
        aVar.getClass();
        dineoutHalfCardDialogFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        DineoutHalfCardDialogFragment.e2.getClass();
        String str = DineoutHalfCardDialogFragment.g2;
        str.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, dineoutHalfCardDialogFragment, cVar, sharedPreferences, str, aVar2);
    }

    public static in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c p(in.swiggy.android.discovery.contextualtrigger.triggers.d dVar, in.swiggy.android.discovery.contextualtrigger.triggers.f fVar, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.discovery.contextualtrigger.triggers.c cVar, in.swiggy.android.discovery.contextualtrigger.triggers.g gVar, in.swiggy.android.commonapp.navigator.d dVar2, in.swiggy.android.commons.utils.contextservice.c cVar2) {
        dVar.getClass();
        fVar.getClass();
        bVar.getClass();
        cVar.getClass();
        gVar.getClass();
        cVar2.getClass();
        return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar, cVar, gVar, dVar2, cVar2, ContextualTriggerScreen.COLLECTION, null);
    }

    public static in.swiggy.android.discovery.services.d q(String str) {
        return n0.u(str, str);
    }

    public static q r(DiscoveryFragment discoveryFragment, in.swiggy.android.commoninterfaces.d dVar) {
        discoveryFragment.getClass();
        dVar.getClass();
        Bundle arguments = discoveryFragment.getArguments();
        boolean z = true;
        if (!kotlin.text.x.q("release", "benchmarkRelease", true) && !kotlin.text.x.q("release", "nonMinifiedRelease", true)) {
            z = false;
        }
        q qVar = new q(arguments, z);
        qVar.f42943j = discoveryFragment.getParentFragment() instanceof in.swiggy.android.discovery.interfaces.j;
        return qVar;
    }

    public static void s(io.reactivex.disposables.a aVar) {
        aVar.getClass();
    }

    public static void t(io.reactivex.processors.b bVar) {
        bVar.getClass();
    }

    public static io.reactivex.processors.c u() {
        return new io.reactivex.processors.c();
    }

    public static in.swiggy.android.feature.search.collections.e v(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static f0 w(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.clusterwidget.masthead.b bVar2, q qVar, in.swiggy.android.apputils.c0 c0Var, in.swiggy.android.analytics.interfaces.a aVar, DiscoveryFragment discoveryFragment, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        qVar.getClass();
        c0Var.getClass();
        aVar.getClass();
        discoveryFragment.getClass();
        iFeatureFlags.getClass();
        return new f0(bVar, kVar, cVar, bVar2, qVar, c0Var, aVar, discoveryFragment.getActivity() instanceof HomeActivity, iFeatureFlags);
    }

    public static String x(ReelsFragment reelsFragment) {
        String strB;
        reelsFragment.getClass();
        Bundle arguments = reelsFragment.getArguments();
        if (arguments == null || (strB = arguments.getString("business_line")) == null) {
            strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE);
        }
        if (Intrinsics.e(strB, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE))) {
            return "DO-Reels";
        }
        return Intrinsics.e(strB, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE)) ? "IM-Reels" : "swiggy-bites-video";
    }

    public static MutableLiveData y() {
        return new MutableLiveData();
    }

    public static MutableLiveData z() {
        return new MutableLiveData();
    }
}
