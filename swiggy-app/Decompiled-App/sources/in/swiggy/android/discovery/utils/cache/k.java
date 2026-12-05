package in.swiggy.android.discovery.utils.cache;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.t;
import com.google.common.collect.ImmutableMap;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.p;
import in.swiggy.android.searchlandingkit.db.RecentsDatabase;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k implements dagger.internal.e {
    public static void a(in.swiggy.android.feature.listing.factories.f fVar, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.mxn.feature.reels.analytics.b bVar, CollectionFragment collectionFragment) {
        aVar.getClass();
        bVar.getClass();
        collectionFragment.getClass();
        fVar.g0 = aVar;
        fVar.h0 = bVar;
        if (((k0) collectionFragment.u1()).s7()) {
            fVar.j0 = new in.swiggy.android.feature.collection.compose.a(4);
        }
    }

    public static j b(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        return new j(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static e0 c(in.swiggy.android.dodigitalmenu.usecase.h hVar, in.swiggy.android.dodigitalmenu.usecase.j jVar, in.swiggy.android.dodigitalmenu.usecase.l lVar, in.swiggy.android.dodigitalmenu.usecase.l lVar2, in.swiggy.android.mvvm.services.k kVar, String str, dagger.a aVar, in.swiggy.android.dodigitalmenu.mapper.e eVar, BusinessLine businessLine, in.swiggy.android.dodigitalmenu.repository.a aVar2, in.swiggy.android.dodigitalmenu.usecase.f fVar, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        return new e0(hVar, jVar, lVar, lVar2, kVar, str, aVar, eVar, businessLine, aVar2, fVar, aVar3, aVar4, aVar5);
    }

    public static in.swiggy.android.donetwork.repositories.dochatbot.a d(in.swiggy.android.donetwork.api.dochatbot.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.e eVar) {
        return new in.swiggy.android.donetwork.repositories.dochatbot.a(aVar, aVar2, cVar, cVar2, eVar);
    }

    public static in.swiggy.android.dovoucher.usecase.d e(in.swiggy.android.dovoucher.usecase.b bVar) {
        return new in.swiggy.android.dovoucher.usecase.d(bVar);
    }

    public static in.swiggy.android.feature.chatbubble.v2.viewmodel.b f() {
        return new in.swiggy.android.feature.chatbubble.v2.viewmodel.b();
    }

    public static in.swiggy.android.feature.home.helpers.c g() {
        return new in.swiggy.android.feature.home.helpers.c();
    }

    public static in.swiggy.android.feature.listing.factories.f h(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.listingkit.interfaces.e eVar2, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.mvvm.e eVar3, dagger.a aVar, dagger.a aVar2, String str, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, dagger.b bVar8, dagger.b bVar9, dagger.b bVar10, dagger.b bVar11, dagger.b bVar12, dagger.b bVar13, dagger.b bVar14, dagger.b bVar15, dagger.b bVar16, dagger.b bVar17, dagger.b bVar18, dagger.b bVar19, dagger.b bVar20, dagger.b bVar21, dagger.b bVar22, dagger.b bVar23, dagger.b bVar24, dagger.b bVar25, dagger.b bVar26, dagger.b bVar27, dagger.b bVar28, dagger.b bVar29, dagger.b bVar30, dagger.b bVar31, dagger.b bVar32, dagger.b bVar33, dagger.b bVar34, dagger.b bVar35, dagger.b bVar36, dagger.b bVar37, dagger.b bVar38, dagger.b bVar39, dagger.a aVar3, d0 d0Var, dagger.b bVar40, dagger.b bVar41, dagger.b bVar42, dagger.b bVar43) {
        return new in.swiggy.android.feature.listing.factories.f(eVar, eVar2, kVar, eVar3, aVar, aVar2, str, kVar2, cVar, iFeatureFlags, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18, bVar19, bVar20, bVar21, bVar22, bVar23, bVar24, bVar25, bVar26, bVar27, bVar28, bVar29, bVar30, bVar31, bVar32, bVar33, bVar34, bVar35, bVar36, bVar37, bVar38, bVar39, aVar3, d0Var, bVar40, bVar41, bVar42, bVar43);
    }

    public static in.swiggy.android.dodigitalmenu.usecase.j i(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        return new in.swiggy.android.dodigitalmenu.usecase.j(aVar);
    }

    public static in.swiggy.android.clusterwidget.masthead.b j(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, in.swiggy.android.commons.utils.a aVar, DineoutScenesFragment dineoutScenesFragment, c0 c0Var) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        aVar.getClass();
        dineoutScenesFragment.getClass();
        c0Var.getClass();
        return new in.swiggy.android.clusterwidget.masthead.b(cVar, kVar, bVar, c0Var, businessLine, sharedPreferences, discoveryType, dineoutScenesFragment.getActivity() instanceof HomeActivity, Boolean.FALSE, aVar, null);
    }

    public static in.swiggy.android.clusterwidget.masthead.b k(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, BusinessLine businessLine, SharedPreferences sharedPreferences, DiscoveryType discoveryType, LandingCollectionFragment landingCollectionFragment, in.swiggy.android.commons.utils.a aVar, c0 c0Var) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        sharedPreferences.getClass();
        discoveryType.getClass();
        landingCollectionFragment.getClass();
        aVar.getClass();
        c0Var.getClass();
        return new in.swiggy.android.clusterwidget.masthead.b(cVar, kVar, bVar, c0Var, businessLine, sharedPreferences, discoveryType, landingCollectionFragment.getActivity() instanceof HomeActivity, null, aVar, null);
    }

    public static String l(CollectionFragment collectionFragment, in.swiggy.android.differentialapps.b bVar) {
        String str;
        String strK;
        collectionFragment.getClass();
        bVar.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (((k0) collectionFragment.u1()).T6) {
            str = CTAData.TYPE_FAVORITES;
        } else {
            if (!((k0) collectionFragment.u1()).U6) {
                if (((k0) collectionFragment.u1()).D3) {
                    strK = w.k("landing-page-", ((k0) collectionFragment.u1()).s3);
                } else {
                    str = "collection";
                }
                com.facebook.appevents.internal.e.i(strK);
                return strK;
            }
            str = "collection-hidden";
        }
        ref$ObjectRef.f87429a = str;
        String str2 = ((k0) collectionFragment.u1()).i6;
        if (str2 != null && !StringsKt.T(str2)) {
            ref$ObjectRef.f87429a = ref$ObjectRef.f87429a + "-" + str2;
        }
        strK = (String) ref$ObjectRef.f87429a;
        com.facebook.appevents.internal.e.i(strK);
        return strK;
    }

    public static io.reactivex.disposables.a m() {
        return new io.reactivex.disposables.a();
    }

    public static io.reactivex.processors.c n() {
        return new io.reactivex.processors.c();
    }

    public static in.swiggy.android.feature.search.collections.e o(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.feature.search.collections.e p(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.feature.search.collections.e q(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static f0 r(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.clusterwidget.masthead.b bVar2, q qVar, c0 c0Var, in.swiggy.android.analytics.interfaces.a aVar, DineoutScenesFragment dineoutScenesFragment, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        qVar.getClass();
        c0Var.getClass();
        aVar.getClass();
        dineoutScenesFragment.getClass();
        iFeatureFlags.getClass();
        return new f0(bVar, kVar, cVar, bVar2, qVar, c0Var, aVar, dineoutScenesFragment.getActivity() instanceof HomeActivity, iFeatureFlags);
    }

    public static RecentsDatabase s(Application application) {
        application.getClass();
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        t tVarD = androidx.room.b.d(applicationContext, RecentsDatabase.class, "recentsDB");
        tVarD.a(in.swiggy.android.searchlandingkit.db.c.f63787a);
        tVarD.a(in.swiggy.android.searchlandingkit.db.c.b);
        tVarD.p = false;
        tVarD.q = true;
        return (RecentsDatabase) tVarD.b();
    }

    public static in.swiggy.android.feature.landing.analytics.c t(o0 o0Var) {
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
        return new in.swiggy.android.feature.landing.analytics.c(str, 1);
    }

    public static in.swiggy.android.listingkit.widgets.c u(String str, ImmutableMap immutableMap, in.swiggy.android.viewmodelfactoryutils.b bVar) {
        str.getClass();
        immutableMap.getClass();
        return new in.swiggy.android.listingkit.widgets.c(str, immutableMap, bVar);
    }
}
