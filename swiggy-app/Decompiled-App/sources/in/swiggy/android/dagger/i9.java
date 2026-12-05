package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.menu.IMenuItemCollection;
import java.util.List;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i9 implements dagger.internal.e {
    public static in.swiggy.android.commonapp.search.compose.suggestion.a0 A(String str) {
        str.getClass();
        return new in.swiggy.android.commonapp.search.compose.suggestion.a0(BusinessLine.Food, SearchEntryPoint.FOOD, str);
    }

    public static in.swiggy.android.dodineoutwidgets.analytics.a B(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        return new in.swiggy.android.dodineoutwidgets.analytics.a(str, str2, str3, (in.swiggy.android.dataencryption.c) null);
    }

    public static in.swiggy.android.feature.landing.analytics.c C(String str) {
        return m0.z(str, str);
    }

    public static in.swiggy.android.cappingsdk.core.b a(Context context) {
        context.getClass();
        return in.swiggy.android.widget.griddishfirst.view.di.a.A(context);
    }

    public static in.swiggy.android.imCart.data.persistance.a b(in.swiggy.android.imCart.data.persistance.b bVar) {
        bVar.getClass();
        return new in.swiggy.android.imCart.data.persistance.a(bVar);
    }

    public static in.swiggy.android.giftingCart.d c(in.swiggy.android.imCart.y yVar, in.swiggy.android.cartkit.interfaces.a aVar, ICartService iCartService, in.swiggy.android.giftingCart.e eVar, in.swiggy.android.discovery.gifting.b bVar) {
        yVar.getClass();
        aVar.getClass();
        iCartService.getClass();
        eVar.getClass();
        bVar.getClass();
        return new in.swiggy.android.giftingCart.d(yVar, aVar, iCartService, eVar, bVar);
    }

    public static in.swiggy.android.giftingCart.g d(in.swiggy.android.imCart.data.persistance.a aVar, in.swiggy.android.imCart.validator.a aVar2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.giftingCart.e eVar, in.swiggy.android.instamart.repository.k kVar2) {
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        eVar.getClass();
        kVar2.getClass();
        return new in.swiggy.android.giftingCart.g(aVar, aVar2, new coil.f(kotlinx.coroutines.a0.f87708a, 9), kVar, eVar, kVar2);
    }

    public static in.swiggy.android.discovery.gifting.b e(AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar) {
        appCompatActivity.getClass();
        cVar.getClass();
        return new in.swiggy.android.discovery.gifting.b(appCompatActivity, cVar, new in.swiggy.android.activities.activitywrapper.a(appCompatActivity));
    }

    public static SharedPreferences f(Application application) {
        application.getClass();
        SharedPreferences sharedPreferences = application.getSharedPreferences("gifting_cart_pref", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    public static List g() {
        List listC = kotlin.collections.z.c(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.feature.explicitSignals.viewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.foodcommons.f.restaurant_hidden_feedback_screen), LayoutFor.GRID));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static in.swiggy.android.tejas.feature.listing.error.c h(fa faVar) {
        faVar.getClass();
        return new in.swiggy.android.tejas.feature.listing.error.c();
    }

    public static IMenuItemCollection i(Retrofit retrofit) {
        return (IMenuItemCollection) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMenuItemCollection.class);
    }

    public static in.swiggy.android.tejas.feature.listing.o j(fa faVar) {
        faVar.getClass();
        return ((o6) faVar).Q();
    }

    public static in.swiggy.android.customisationsheets.cart.b k() {
        return new in.swiggy.android.customisationsheets.cart.b();
    }

    public static in.swiggy.android.tejas.feature.menu.outletselector.transformer.b l(fa faVar) {
        faVar.getClass();
        return new in.swiggy.android.tejas.feature.menu.outletselector.transformer.b(new in.swiggy.android.tejas.feature.menu.outletselector.transformer.a((in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).f40080l.get()));
    }

    public static in.swiggy.android.itemcollection.quicks.analytics.a m(String str, dagger.a aVar) {
        str.getClass();
        aVar.getClass();
        return new in.swiggy.android.itemcollection.quicks.analytics.a(str, aVar, str);
    }

    public static in.swiggy.android.feature.home.viewmodel.delegates.a n(in.swiggy.android.mndutils.interfaces.p pVar) {
        pVar.getClass();
        return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
    }

    public static in.swiggy.android.fragmentservices.interfaces.a o(in.swiggy.android.feature.web.a aVar, Fragment fragment, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, String str) {
        aVar.getClass();
        fragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        str.getClass();
        FragmentActivity activity = fragment.getActivity();
        return new in.swiggy.android.fragmentservices.interfaces.a(aVar, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, cVar, sharedPreferences, str, null, null, 96);
    }

    public static io.reactivex.disposables.a p() {
        return new io.reactivex.disposables.a();
    }

    public static io.reactivex.processors.c q() {
        return new io.reactivex.processors.c();
    }

    public static Handler r() {
        return new Handler(Looper.getMainLooper());
    }

    public static j9 s(dagger.internal.e eVar) {
        eVar.getClass();
        return new j9(eVar);
    }

    public static in.swiggy.android.commonapp.search.compose.presearch.d t(in.swiggy.android.web.intentChooser.b bVar, in.swiggy.android.compose.search.navigation.l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar) {
        lVar.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        return new in.swiggy.android.commonapp.search.compose.presearch.d(bVar, lVar, iFeatureFlags, kVar);
    }

    public static z9 u() {
        return new z9(2);
    }

    public static in.swiggy.android.compose.search.cart.a v() {
        return new in.swiggy.android.compose.search.cart.a();
    }

    public static in.swiggy.android.searchcommons.emoji.a w(SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, Context context) {
        sharedPreferences.getClass();
        aVar.getClass();
        context.getClass();
        return new in.swiggy.android.searchcommons.emoji.a("explore", sharedPreferences, aVar, new in.swiggy.android.discovery.reorder.a(context));
    }

    public static in.swiggy.android.compose.search.result.filters.a x(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        Drawable drawable = context.getDrawable(in.swiggy.android.apputils.u.suggestion_bg);
        if (drawable == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.getClass();
        in.swiggy.android.dls.filterchip.inline.n nVar = new in.swiggy.android.dls.filterchip.inline.n(resources.getDimension(in.swiggy.android.dls.h.dimen_1dp) * 1.2f, resources.getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small), new int[]{androidx.camera.core.impl.utils.executor.i.R(context, in.swiggy.android.dls.f.gradientAiTextH1), androidx.camera.core.impl.utils.executor.i.R(context, in.swiggy.android.dls.f.gradientAiTextH2), androidx.camera.core.impl.utils.executor.i.R(context, in.swiggy.android.dls.f.gradientAiTextH3)}, -1, null, 32);
        coil3.compose.o oVar = new coil3.compose.o(drawableMutate);
        Drawable drawable2 = context.getDrawable(in.swiggy.android.smart_filters.b.blur_bg);
        if (drawable2 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Drawable drawableMutate2 = drawable2.mutate();
        drawableMutate2.getClass();
        coil3.compose.o oVar2 = new coil3.compose.o(drawableMutate2);
        Drawable drawable3 = context.getDrawable(in.swiggy.android.dish.f.header_bottom_shadow);
        if (drawable3 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Drawable drawableMutate3 = drawable3.mutate();
        drawableMutate3.getClass();
        coil3.compose.o oVar3 = new coil3.compose.o(drawableMutate3);
        Drawable drawable4 = context.getDrawable(in.swiggy.android.searchpagecommons.c.ic_tooltip_back_rectangle_ux4);
        if (drawable4 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Drawable drawableMutate4 = drawable4.mutate();
        drawableMutate4.getClass();
        coil3.compose.o oVar4 = new coil3.compose.o(drawableMutate4);
        Drawable drawable5 = context.getDrawable(in.swiggy.android.searchpagecommons.c.ic_close_8dp);
        if (drawable5 == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        Drawable drawableMutate5 = drawable5.mutate();
        drawableMutate5.getClass();
        coil3.compose.o oVar5 = new coil3.compose.o(drawableMutate5);
        String string = resources.getString(in.swiggy.android.w.close);
        string.getClass();
        return new in.swiggy.android.compose.search.result.filters.a(oVar, new in.swiggy.android.compose.search.result.filters.n(oVar4, oVar5, string), oVar2, oVar3, new coil3.compose.o(nVar), Build.VERSION.SDK_INT >= 29 ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor("#5A76E1"))) : null);
    }

    public static in.swiggy.android.commonapp.search.compose.result.q0 y(in.swiggy.android.feature.landing.croutonbanner.b bVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commonapp.search.compose.result.filters.b bVar2, FilterUiType filterUiType, in.swiggy.android.commonapp.search.compose.result.veg.b bVar3, in.swiggy.android.commonapp.search.compose.result.g gVar, SearchEntryPoint searchEntryPoint, boolean z) {
        String str;
        bVar.getClass();
        iCartServiceProvider.getClass();
        kVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        gVar.getClass();
        searchEntryPoint.getClass();
        int i2 = y9.f40657a[searchEntryPoint.ordinal()];
        if (i2 == 1) {
            str = "DO-srp";
        } else if (i2 == 2) {
            str = "DO-Event-srp";
        } else if (i2 != 3) {
            str = i2 != 4 ? "explore" : "gifting-explore";
        } else {
            str = "store-menu-search-instamart";
        }
        return new in.swiggy.android.commonapp.search.compose.result.q0(bVar2, filterUiType, z, bVar3, new androidx.compose.animation.core.a(bVar, str, kVar, iCartServiceProvider, 16));
    }

    public static u9 z(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        return new u9(1, cVar);
    }
}
