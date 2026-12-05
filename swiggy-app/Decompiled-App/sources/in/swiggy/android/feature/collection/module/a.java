package in.swiggy.android.feature.collection.module;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.j;
import dagger.internal.e;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.discovery.contextualtrigger.triggers.g;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.feature.fingerprint.b;
import in.swiggy.android.feature.listing.factories.c;
import in.swiggy.android.feature.listing.factories.f;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchlandingkit.db.RecentsDatabase;
import in.swiggy.android.searchresults.o0;
import java.util.List;
import java.util.Set;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements e {
    public static void a(f fVar, in.swiggy.android.cartkit.interfaces.a aVar) {
        aVar.getClass();
        fVar.g0 = aVar;
    }

    public static b b() {
        b bVar = new b();
        bVar.b = androidx.compose.ui.unit.a.g();
        return bVar;
    }

    public static c c(in.swiggy.android.listingkit.interfaces.e eVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, String str, k kVar, d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.e eVar2, in.swiggy.android.mvvm.e eVar3, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, SharedPreferences sharedPreferences, io.reactivex.internal.disposables.a aVar3, String str2, String str3, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8, MutableLiveData mutableLiveData, w wVar, in.swiggy.android.commonsui.utils.p pVar2, IFeatureFlags iFeatureFlags, dagger.b bVar9, dagger.b bVar10, Set set, Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, Set set8, Set set9, Set set10, Set set11, dagger.a aVar4, dagger.b bVar11, dagger.b bVar12, in.swiggy.android.instamart.repository.k kVar3, in.swiggy.android.differentialapps.b bVar13, in.swiggy.android.viewmodelfactoryutils.b bVar14, in.swiggy.android.commons.utils.a aVar5, Set set12, in.swiggy.android.instamart.alerts.b bVar15, in.swiggy.android.listingkit.utils.k kVar4, in.swiggy.android.listingkit.utils.f fVar) {
        return new c(eVar, bVar, bVar2, bVar3, bVar4, str, kVar, dVar, aVar, eVar2, eVar3, cVar, aVar2, kVar2, pVar, sharedPreferences, aVar3, str2, str3, bVar5, bVar6, bVar7, bVar8, mutableLiveData, wVar, pVar2, iFeatureFlags, bVar9, bVar10, set, set2, set3, set4, set5, set6, set7, set8, set9, set10, set11, aVar4, bVar11, bVar12, kVar3, bVar13, bVar14, aVar5, set12, bVar15, kVar4, fVar);
    }

    public static in.swiggy.android.feature.splash.a d(SharedPreferences sharedPreferences) {
        return new in.swiggy.android.feature.splash.a(sharedPreferences);
    }

    public static List e() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.feature.home.bookinghud.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(111, i.grid_booking_hud_crouton_item), LayoutFor.GRID));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }

    public static BusinessLine f() {
        BusinessLine businessLine = BusinessLine.Food;
        com.facebook.appevents.internal.e.i(businessLine);
        return businessLine;
    }

    public static in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c g(in.swiggy.android.discovery.contextualtrigger.triggers.d dVar, in.swiggy.android.discovery.contextualtrigger.triggers.f fVar, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.discovery.contextualtrigger.triggers.c cVar, g gVar, in.swiggy.android.commonapp.navigator.d dVar2, in.swiggy.android.commons.utils.contextservice.c cVar2) {
        dVar.getClass();
        fVar.getClass();
        bVar.getClass();
        cVar.getClass();
        gVar.getClass();
        cVar2.getClass();
        return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar, cVar, gVar, dVar2, cVar2, ContextualTriggerScreen.LANDING_COLLECTION, null);
    }

    public static in.swiggy.android.feature.landing.analytics.a h() {
        return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 1);
    }

    public static in.swiggy.android.feature.landing.analytics.a i(o0 o0Var) {
        String str;
        o0Var.getClass();
        if (o0Var.R2) {
            str = "DO-srp";
        } else if (o0Var.S2) {
            str = "DO-Event-srp";
        } else if (o0Var.W2) {
            str = "store-menu-search-instamart";
        } else {
            str = o0Var.X2 ? "gifting-explore" : "explore";
        }
        return new in.swiggy.android.feature.landing.analytics.a(str, o0Var.F2, "dish_view", 1);
    }

    public static void j(io.reactivex.processors.b bVar) {
        bVar.getClass();
    }

    public static in.swiggy.android.feature.search.collections.e k(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static f0 l(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.clusterwidget.masthead.b bVar2, c0 c0Var, in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        c0Var.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        return new f0(bVar, kVar, cVar, bVar2, null, c0Var, aVar, true, iFeatureFlags);
    }

    public static in.swiggy.android.discovery.models.d m(q qVar, IFeatureFlags iFeatureFlags) {
        boolean zBooleanValue;
        qVar.getClass();
        iFeatureFlags.getClass();
        Boolean bool = in.swiggy.android.discovery.helpers.c.f42003d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("enable_keep_items_on_pull_to_refresh");
            if (value == null) {
                value = "true";
            }
            zBooleanValue = j.O(value, false);
            in.swiggy.android.discovery.helpers.c.f42003d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        if (zBooleanValue) {
            return in.swiggy.android.discovery.models.b.f42010a;
        }
        return s.O(qVar) ? new in.swiggy.android.discovery.models.c(new in.swiggy.android.discovery.loader.a(iFeatureFlags)) : in.swiggy.android.discovery.models.a.f42009a;
    }

    public static in.swiggy.android.discovery.models.d n(IFeatureFlags iFeatureFlags) {
        boolean zBooleanValue;
        iFeatureFlags.getClass();
        Boolean bool = in.swiggy.android.discovery.helpers.c.f42003d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("enable_keep_items_on_pull_to_refresh");
            if (value == null) {
                value = "true";
            }
            zBooleanValue = j.O(value, false);
            in.swiggy.android.discovery.helpers.c.f42003d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return zBooleanValue ? in.swiggy.android.discovery.models.b.f42010a : in.swiggy.android.discovery.models.a.f42009a;
    }

    public static in.swiggy.android.discovery.models.d o(IFeatureFlags iFeatureFlags) {
        boolean zBooleanValue;
        iFeatureFlags.getClass();
        Boolean bool = in.swiggy.android.discovery.helpers.c.f42003d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("enable_keep_items_on_pull_to_refresh");
            if (value == null) {
                value = "true";
            }
            zBooleanValue = j.O(value, false);
            in.swiggy.android.discovery.helpers.c.f42003d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return zBooleanValue ? in.swiggy.android.discovery.models.b.f42010a : in.swiggy.android.discovery.models.a.f42009a;
    }

    public static in.swiggy.android.searchlandingkit.db.a p(RecentsDatabase recentsDatabase) {
        recentsDatabase.getClass();
        in.swiggy.android.searchlandingkit.db.a aVarX = recentsDatabase.x();
        com.facebook.appevents.internal.e.i(aVarX);
        return aVarX;
    }

    public static String q(o0 o0Var) {
        o0Var.getClass();
        if (o0Var.R2) {
            return "DO-srp";
        }
        if (o0Var.S2) {
            return "DO-Event-srp";
        }
        if (o0Var.W2) {
            return "store-menu-search-instamart";
        }
        return o0Var.X2 ? "gifting-explore" : "explore";
    }

    public static in.swiggy.android.food.behaviour.b r(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.clusterwidget.masthead.b bVar, IFeatureFlags iFeatureFlags) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        return new in.swiggy.android.food.behaviour.b(cVar, kVar, bVar, iFeatureFlags);
    }
}
