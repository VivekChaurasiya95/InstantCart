package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k9 implements dagger.internal.e {
    public static String A(in.swiggy.android.compose.screen.host.i3 i3Var) {
        i3Var.getClass();
        boolean zE = Intrinsics.e(i3Var.D, "GIFTING");
        String str = i3Var.f35036f;
        String strConcat = null;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                strConcat = "-".concat(str);
            }
        }
        if (strConcat == null) {
            strConcat = "";
        }
        if (i3Var.f35039i) {
            return CTAData.TYPE_FAVORITES;
        }
        if (i3Var.f35040j) {
            return "collection-hidden";
        }
        if (zE) {
            return "gifting-plp";
        }
        if (!i3Var.f35038h) {
            return "collection".concat(strConcat);
        }
        String str2 = i3Var.f35034d;
        return defpackage.w.D("landing-page-", str2 != null ? str2 : "", strConcat);
    }

    public static io.reactivex.processors.c B() {
        return new io.reactivex.processors.c();
    }

    public static in.swiggy.android.widget.compose.kit.b2 C() {
        return new in.swiggy.android.widget.compose.kit.b2();
    }

    public static in.swiggy.android.discovery.usecases.g a() {
        return new in.swiggy.android.discovery.usecases.g();
    }

    public static b b() {
        return new b();
    }

    public static in.swiggy.android.dineout.api.b c(Retrofit retrofit) {
        return (in.swiggy.android.dineout.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.dineout.api.b.class);
    }

    public static in.swiggy.android.swiggylynx.plugin.dinersCart.b d() {
        return new in.swiggy.android.swiggylynx.plugin.dinersCart.b();
    }

    public static in.swiggy.android.commonsui.exoplayerpool.e e(CommonAppApplication commonAppApplication, IFeatureFlags iFeatureFlags) {
        commonAppApplication.getClass();
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("exoplayer_pool_size");
        int i2 = value != null ? Integer.parseInt(value) : 2;
        Context applicationContext = commonAppApplication.getApplicationContext();
        applicationContext.getClass();
        return new in.swiggy.android.commonsui.exoplayerpool.e(applicationContext, i2, new com.squareup.wire.a(8));
    }

    public static void f(in.swiggy.android.commoninterfaces.d dVar) {
        dVar.getClass();
    }

    public static in.swiggy.android.commonsui.exoplayerpool.d g(in.swiggy.android.commonsui.exoplayerpool.e eVar) {
        eVar.getClass();
        return new in.swiggy.android.commonsui.exoplayerpool.d(eVar);
    }

    public static in.swiggy.android.swiggylynx.usecase.c h(in.swiggy.android.imCart.y yVar, in.swiggy.android.instamart.repository.i iVar, in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags) {
        yVar.getClass();
        iVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        return new in.swiggy.android.swiggylynx.usecase.c(yVar, iVar, bVar, iFeatureFlags);
    }

    public static in.swiggy.android.dovoucher.api.b i(Retrofit retrofit) {
        return (in.swiggy.android.dovoucher.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.dovoucher.api.b.class);
    }

    public static void j(in.swiggy.android.imCart.y yVar) {
        yVar.getClass();
    }

    public static io.reactivex.processors.a k() {
        return new io.reactivex.processors.a();
    }

    public static in.swiggy.android.swiggylynx.plugin.dinersCart.i l(SwiggyApplication swiggyApplication, in.swiggy.android.analytics.newrelic.b bVar) {
        swiggyApplication.getClass();
        bVar.getClass();
        return new in.swiggy.android.swiggylynx.plugin.dinersCart.i(swiggyApplication, bVar);
    }

    public static com.google.android.exoplayer2.e0 m(Context context) {
        context.getClass();
        return new com.google.android.exoplayer2.q(context).a();
    }

    public static void n(in.swiggy.android.imCart.y yVar) {
        yVar.getClass();
    }

    public static in.swiggy.klytics.model.input.c o(in.swiggy.android.commons.utils.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, Context context, String str) {
        aVar.getClass();
        cVar.getClass();
        context.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        int iE = dVar.e();
        boolean zF = dVar.f();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        bVar.u();
        String upperCase = Build.MANUFACTURER.toUpperCase();
        upperCase.getClass();
        bVar.u();
        String strS = androidx.work.impl.model.z.s();
        strS.getClass();
        bVar.u();
        in.swiggy.klytics.model.common.i iVar = new in.swiggy.klytics.model.common.i(upperCase, strS, bVar.D(), in.swiggy.android.feature.logout.a.I(), bVar.F());
        boolean zQ = kotlin.text.x.q(IOUtils.a(context, "swiggylytics_migration_experiment", "true"), "true", true);
        String strA0 = com.google.android.gms.dynamite.f.a0(dVar.a());
        if (strA0 == null) {
            strA0 = "";
        }
        return new in.swiggy.klytics.model.input.c(new in.swiggy.klytics.model.input.b(iE, str, zF, iVar, zQ, strA0, com.google.android.gms.dynamite.f.Z(dVar.a())), new in.swiggy.klytics.model.input.f(), new in.swiggy.klytics.model.input.g());
    }

    public static s9 p(IMroCartService iMroCartService, ComposeHostRoute composeHostRoute) {
        iMroCartService.getClass();
        composeHostRoute.getClass();
        return new s9(iMroCartService, new a(composeHostRoute.getL()));
    }

    public static io.reactivex.processors.a q() {
        return new io.reactivex.processors.a();
    }

    public static in.swiggy.android.fragmentservices.interfaces.a r(in.swiggy.android.feature.web.a aVar, AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar, SharedPreferences sharedPreferences, ComposeHostRoute composeHostRoute) {
        aVar.getClass();
        appCompatActivity.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        composeHostRoute.getClass();
        return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "ComposeHostActivity", null, new NavEntryCoreDI$providesClickNavigationService$1(composeHostRoute, ComposeHostRoute.class, "mroCartScope", "getMroCartScope()Ljava/lang/String;", 0), 32);
    }

    public static in.swiggy.android.compose.screen.host.i3 s(LandingCollectionRoute landingCollectionRoute) {
        landingCollectionRoute.getClass();
        return new in.swiggy.android.compose.screen.host.i3(kc.w(landingCollectionRoute));
    }

    public static FilterUiType t(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        boolean zBooleanValue;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) jVar.b;
        Boolean bool = in.swiggy.android.widget.compact.item.compose.factory.j.f69686d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("filters_revamp_kill_switch");
            if (value == null) {
                value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            boolean zO = com.facebook.appevents.j.O(value, true);
            String value2 = iFeatureFlags.getValue("enable_filters_revamp");
            if (value2 == null) {
                value2 = "true";
            }
            zBooleanValue = (zO || !com.facebook.appevents.j.O(value2, false) || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) jVar.f69688c)).a())) ? false : true;
            in.swiggy.android.widget.compact.item.compose.factory.j.f69686d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        FilterUiType filterUiType = zBooleanValue ? FilterUiType.New : FilterUiType.Old;
        com.facebook.appevents.internal.e.i(filterUiType);
        return filterUiType;
    }

    public static in.swiggy.android.services.f u(CommonAppApplication commonAppApplication) {
        commonAppApplication.getClass();
        return new in.swiggy.android.services.f(commonAppApplication);
    }

    public static io.reactivex.processors.c v() {
        return new io.reactivex.processors.c();
    }

    public static y8 w(MenuRoute menuRoute, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.tejas.feature.menu.usecase.interfaces.a aVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.compose.screen.host.t9 t9Var, in.swiggy.android.smart_filters.f fVar, dagger.a aVar2, in.swiggy.android.compose.screen.host.prefetch.d dVar) {
        menuRoute.getClass();
        bVar.getClass();
        aVar.getClass();
        iCartServiceProvider.getClass();
        fVar.getClass();
        aVar2.getClass();
        return new y8(t9Var, menuRoute, aVar2, dVar, aVar, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a, iCartServiceProvider, fVar);
    }

    public static in.swiggy.android.commonapp.search.compose.presearch.c x(in.swiggy.android.searchlanding.repository.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.web.intentChooser.b bVar2, in.swiggy.android.compose.search.navigation.l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.instamart.repository.k kVar2) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        lVar.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        return new in.swiggy.android.commonapp.search.compose.presearch.c(aVar, bVar, kVar, cVar, iFeatureFlags, bVar2, lVar, kVar2);
    }

    public static p9 y(AppCompatActivity appCompatActivity, in.swiggy.android.cartkit.interfaces.a aVar, j9 j9Var, in.swiggy.android.listingkit.interfaces.k kVar, Optional optional) {
        appCompatActivity.getClass();
        aVar.getClass();
        j9Var.getClass();
        optional.getClass();
        kVar.getClass();
        return new p9(appCompatActivity, aVar, j9Var, kVar, optional);
    }

    public static io.reactivex.processors.c z() {
        return new io.reactivex.processors.c();
    }
}
