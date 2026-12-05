package in.swiggy.android.widget.rig.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.widget.compose.kit.f {
    public final String A;
    public final boolean B;
    public final IFeatureFlags C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f f77535a;
    public final com.google.android.gms.maps.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.richnotification.internal.builder.d f77536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.richnotification.internal.builder.d f77537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f77538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.compose.factory.m f77539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.m f77540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.compose.factory.a f77541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a f77542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.d f77543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d f77544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d f77545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.searchresults.guidedsearch.d f77546m;
    public final in.swiggy.android.analytics.interfaces.a n;
    public final in.swiggy.android.listingkit.interfaces.x o;
    public final f p;
    public final in.swiggy.android.widget.restaurant.commons.services.i q;
    public final SharedPreferences r;
    public final in.swiggy.android.apputils.usecase.d s;
    public final Optional t;
    public final Optional u;
    public final Optional v;
    public final Optional w;
    public final Optional x;
    public final in.swiggy.android.commons.utils.a y;
    public final in.swiggy.android.repositories.interfaces.a z;

    public m(in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar, com.google.android.gms.maps.l lVar, com.moengage.richnotification.internal.builder.d dVar, com.moengage.richnotification.internal.builder.d dVar2, f0 f0Var, in.swiggy.android.widget.compact.item.compose.factory.m mVar, in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar2, in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar, in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar2, in.swiggy.android.widget.horizontal.menu.item.compose.factory.d dVar3, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d dVar4, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d dVar5, in.swiggy.android.searchresults.guidedsearch.d dVar6, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.x xVar, f fVar2, in.swiggy.android.widget.restaurant.commons.services.i iVar, SharedPreferences sharedPreferences, in.swiggy.android.apputils.usecase.d dVar7, Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5, in.swiggy.android.commons.utils.a aVar4, in.swiggy.android.repositories.interfaces.a aVar5, String str, boolean z, IFeatureFlags iFeatureFlags) {
        aVar3.getClass();
        xVar.getClass();
        fVar2.getClass();
        iVar.getClass();
        sharedPreferences.getClass();
        optional.getClass();
        optional2.getClass();
        optional3.getClass();
        optional4.getClass();
        optional5.getClass();
        aVar4.getClass();
        aVar5.getClass();
        iFeatureFlags.getClass();
        this.f77535a = fVar;
        this.b = lVar;
        this.f77536c = dVar;
        this.f77537d = dVar2;
        this.f77538e = f0Var;
        this.f77539f = mVar;
        this.f77540g = mVar2;
        this.f77541h = aVar;
        this.f77542i = aVar2;
        this.f77543j = dVar3;
        this.f77544k = dVar4;
        this.f77545l = dVar5;
        this.f77546m = dVar6;
        this.n = aVar3;
        this.o = xVar;
        this.p = fVar2;
        this.q = iVar;
        this.r = sharedPreferences;
        this.s = dVar7;
        this.t = optional;
        this.u = optional2;
        this.v = optional3;
        this.w = optional4;
        this.x = optional5;
        this.y = aVar4;
        this.z = aVar5;
        this.A = str;
        this.B = z;
        this.C = iFeatureFlags;
    }

    public static String e(RIGEntity rIGEntity, String str) {
        if (str == null) {
            str = "{}";
        }
        String strJ = in.swiggy.android.searchutils.c.j(in.swiggy.android.searchutils.c.b(str, "adFlag", String.valueOf(rIGEntity.getData().getRestaurant().isPromoted)));
        String id = rIGEntity.getData().getId();
        if (id == null) {
            id = "";
        }
        return in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b(strJ, "widget_name", id), "rig_title", rIGEntity.getData().getDishGroupTitle());
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(RIGEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final in.swiggy.android.widget.compose.kit.h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        return g(listingCardEntity, hVar, g0.f77503h);
    }

    public final Optional f(g0 g0Var) {
        in.swiggy.android.listingkit.handlers.a aVar = g0Var.f77504a;
        if (aVar == null) {
            aVar = (in.swiggy.android.listingkit.handlers.a) this.w.orElse(null);
        }
        Optional optionalOfNullable = Optional.ofNullable(aVar);
        optionalOfNullable.getClass();
        return optionalOfNullable;
    }

    public final in.swiggy.android.widget.compose.kit.h0 g(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar, g0 g0Var) {
        RigComposeFamily rigComposeFamily;
        in.swiggy.android.analytics.attribution.b bVar;
        in.swiggy.android.analytics.attribution.b bVar2;
        String str;
        in.swiggy.android.analytics.attribution.b bVar3;
        in.swiggy.android.analytics.attribution.b bVar4;
        in.swiggy.android.analytics.attribution.b bVar5;
        in.swiggy.android.analytics.attribution.b bVar6;
        Optional optionalOf;
        in.swiggy.android.analytics.attribution.b bVar7;
        listingCardEntity.getClass();
        g0Var.getClass();
        Function0 function0 = g0Var.f77505c;
        in.swiggy.android.analytics.attribution.b bVar8 = g0Var.f77509g;
        RIGEntity rIGEntity = listingCardEntity instanceof RIGEntity ? (RIGEntity) listingCardEntity : null;
        if (rIGEntity != null) {
            DishGroupViewType dishGroupViewType = rIGEntity.getData().getDishGroupViewType();
            dishGroupViewType.getClass();
            switch (h.f77510a[dishGroupViewType.ordinal()]) {
                case 1:
                    rigComposeFamily = RigComposeFamily.TOING;
                    break;
                case 2:
                    rigComposeFamily = RigComposeFamily.TOING_V2;
                    break;
                case 3:
                    rigComposeFamily = RigComposeFamily.RESTAURANT_CARD;
                    break;
                case 4:
                case 5:
                    rigComposeFamily = RigComposeFamily.OPTIMISED;
                    break;
                case 6:
                case 7:
                    rigComposeFamily = RigComposeFamily.THUMBNAIL;
                    break;
                case 8:
                case 9:
                    rigComposeFamily = RigComposeFamily.BASE;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return null;
            }
            if (rigComposeFamily != null) {
                int i2 = l.f77533a[rigComposeFamily.ordinal()];
                in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar = this.f77542i;
                in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar = this.f77540g;
                in.swiggy.android.widget.compact.item.compose.factory.m mVar2 = this.f77539f;
                com.moengage.richnotification.internal.builder.d dVar = this.f77536c;
                in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar2 = this.f77541h;
                in.swiggy.android.searchresults.guidedsearch.d dVar2 = this.f77546m;
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = this.f77535a;
                in.swiggy.android.repositories.interfaces.a aVar3 = this.z;
                String str2 = this.A;
                in.swiggy.android.commons.utils.a aVar4 = this.y;
                IFeatureFlags iFeatureFlags = this.C;
                Optional optional = this.t;
                switch (i2) {
                    case 1:
                        boolean z = rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_REVAMPED;
                        final int i3 = 4;
                        AnalyticsData analyticsDataA = in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.a(fVar, rIGEntity, hVar, !z ? str2 : null, 4);
                        if (analyticsDataA != null) {
                            analyticsDataA.setContext(e(rIGEntity, analyticsDataA.getContext()));
                        } else {
                            analyticsDataA = null;
                        }
                        if (bVar8 == null) {
                            final i iVar = new i(hVar, rIGEntity, 0);
                            final int i4 = 2;
                            bVar = (in.swiggy.android.analytics.attribution.b) optional.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i5 = i4;
                                    i iVar2 = (i) iVar;
                                    switch (i5) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar2.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar = bVar8;
                        }
                        if (z) {
                            bVar2 = null;
                        } else if (bVar8 == null) {
                            final int i5 = 3;
                            final i iVar2 = new i(hVar, rIGEntity, 3);
                            bVar2 = (in.swiggy.android.analytics.attribution.b) this.u.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i6 = i5;
                                    i iVar3 = (i) iVar2;
                                    switch (i6) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar3.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar2 = bVar8;
                        }
                        if (!z) {
                            str = null;
                            bVar3 = null;
                        } else if (bVar8 == null) {
                            final i iVar3 = new i(hVar, rIGEntity, 4);
                            Optional map = this.v.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i6 = i3;
                                    i iVar4 = (i) iVar3;
                                    switch (i6) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar4.invoke(obj);
                                }
                            });
                            str = null;
                            bVar3 = (in.swiggy.android.analytics.attribution.b) map.orElse(null);
                        } else {
                            str = null;
                            bVar3 = bVar8;
                        }
                        if (!z) {
                            str = str2;
                        }
                        e eVar = new e(rIGEntity, analyticsDataA, bVar, bVar2, bVar3, str, this.b, this.f77543j, this.f77544k, dVar2, this.n, this.o, f(g0Var), com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a()), this.B, com.facebook.appevents.j.O(iFeatureFlags.getValue("fmp_rig_ads"), false), g0Var.f77507e, g0Var.f77508f, function0);
                        eVar.init();
                        return new in.swiggy.android.widget.compose.kit.h0(eVar.B, new RigComposeWidgetFactory$createBaseSlot$1(1, eVar, e.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RigComposeWidgetFactory$createBaseSlot$2(0, eVar, e.class, "onImpression", "onImpression()V", 0), new RigComposeWidgetFactory$createBaseSlot$3(0, eVar, e.class, "release", "release()V", 0));
                    case 2:
                        AnalyticsData analyticsDataA2 = in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.a(fVar, rIGEntity, hVar, null, 12);
                        if (analyticsDataA2 != null) {
                            analyticsDataA2.setContext(e(rIGEntity, analyticsDataA2.getContext()));
                        } else {
                            analyticsDataA2 = null;
                        }
                        if (bVar8 == null) {
                            final i iVar4 = new i(hVar, rIGEntity, 2);
                            final int i6 = 1;
                            bVar4 = (in.swiggy.android.analytics.attribution.b) optional.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i7 = i6;
                                    i iVar5 = (i) iVar4;
                                    switch (i7) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar5.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar4 = bVar8;
                        }
                        k0 k0Var = new k0(rIGEntity, analyticsDataA2, bVar4, dVar, mVar2, mVar, aVar2, aVar, dVar2, this.n, this.o, new k(g0Var, this), f(g0Var), this.B, g0Var.f77507e, g0Var.f77508f, !Intrinsics.e(iFeatureFlags.getValue("search_restaurant_card_variant"), "bau_restaurant_card"), ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).Q().booleanValue(), ((in.swiggy.android.dependencyconfig.d) aVar4).a(), g0Var.b, function0);
                        k0Var.init();
                        return new in.swiggy.android.widget.compose.kit.h0(k0Var.E, new RigComposeWidgetFactory$createThumbnailSlot$1(1, k0Var, k0.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RigComposeWidgetFactory$createThumbnailSlot$2(0, k0Var, k0.class, "onImpression", "onImpression()V", 0), new RigComposeWidgetFactory$createThumbnailSlot$3(0, k0Var, k0.class, "release", "release()V", 0));
                    case 3:
                        AnalyticsData analyticsDataA3 = in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.a(fVar, rIGEntity, hVar, null, 12);
                        if (analyticsDataA3 != null) {
                            analyticsDataA3.setContext(e(rIGEntity, analyticsDataA3.getContext()));
                        } else {
                            analyticsDataA3 = null;
                        }
                        if (bVar8 == null) {
                            final i iVar5 = new i(hVar, rIGEntity, 1);
                            final int i7 = 0;
                            bVar5 = (in.swiggy.android.analytics.attribution.b) optional.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i8 = i7;
                                    i iVar6 = (i) iVar5;
                                    switch (i8) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar6.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar5 = bVar8;
                        }
                        u uVar = new u(rIGEntity, analyticsDataA3, bVar5, dVar, mVar2, mVar, aVar2, aVar, dVar2, this.n, this.o, new k(g0Var, this), f(g0Var), this.B, g0Var.f77507e, g0Var.f77508f, !Intrinsics.e(iFeatureFlags.getValue("search_restaurant_card_variant"), "bau_restaurant_card"), ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).Q().booleanValue(), ((in.swiggy.android.dependencyconfig.d) aVar4).a(), function0);
                        uVar.init();
                        return new in.swiggy.android.widget.compose.kit.h0(uVar.D, new RigComposeWidgetFactory$createOptimisedSlot$1(1, uVar, u.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RigComposeWidgetFactory$createOptimisedSlot$2(0, uVar, u.class, "onImpression", "onImpression()V", 0), new RigComposeWidgetFactory$createOptimisedSlot$3(0, uVar, u.class, "release", "release()V", 0));
                    case 4:
                        AnalyticsData analyticsDataA4 = in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.a(fVar, rIGEntity, hVar, null, 8);
                        if (bVar8 == null) {
                            final int i8 = 6;
                            final i iVar6 = new i(hVar, rIGEntity, 6);
                            bVar6 = (in.swiggy.android.analytics.attribution.b) optional.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i9 = i8;
                                    i iVar7 = (i) iVar6;
                                    switch (i9) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar7.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar6 = bVar8;
                        }
                        String str3 = hVar.f69878c;
                        if (StringsKt.T(str3)) {
                            str3 = str2;
                        }
                        Optional optionalF = f(g0Var);
                        in.swiggy.android.commonapp.search.compose.result.c0 c0Var = g0Var.f77506d;
                        if (c0Var == null || (optionalOf = Optional.of(c0Var)) == null) {
                            optionalOf = this.x;
                        }
                        b0 b0Var = new b0(rIGEntity, analyticsDataA4, bVar6, str3, this.f77538e, this.z, this.q, this.r, this.n, this.o, optionalF, optionalOf, this.s, g0Var.f77507e, g0Var.f77508f, io.reactivex.android.schedulers.b.a(), function0);
                        b0Var.init();
                        return new in.swiggy.android.widget.compose.kit.h0(b0Var.I, new RigComposeWidgetFactory$createRestaurantCardSlot$1(1, b0Var, b0.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RigComposeWidgetFactory$createRestaurantCardSlot$2(0, b0Var, b0.class, "onImpression", "onImpression()V", 0), new RigComposeWidgetFactory$createRestaurantCardSlot$3(0, b0Var, b0.class, "release", "release()V", 0));
                    case 5:
                        AnalyticsData analyticsDataA5 = in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.a(fVar, rIGEntity, hVar, null, 12);
                        if (analyticsDataA5 != null) {
                            analyticsDataA5.setContext(e(rIGEntity, analyticsDataA5.getContext()));
                        } else {
                            analyticsDataA5 = null;
                        }
                        if (bVar8 == null) {
                            final int i9 = 5;
                            final i iVar7 = new i(hVar, rIGEntity, 5);
                            bVar7 = (in.swiggy.android.analytics.attribution.b) optional.map(new Function() { // from class: in.swiggy.android.widget.rig.compose.factory.j
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    int i10 = i9;
                                    i iVar8 = (i) iVar7;
                                    switch (i10) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            break;
                                        case 3:
                                            break;
                                        case 4:
                                            break;
                                        case 5:
                                            break;
                                    }
                                    return (in.swiggy.android.analytics.attribution.b) iVar8.invoke(obj);
                                }
                            }).orElse(null);
                        } else {
                            bVar7 = bVar8;
                        }
                        q0 q0Var = new q0(rIGEntity, analyticsDataA5, bVar7, this.f77537d, this.f77545l, aVar2, dVar2, this.n, this.o, new k(g0Var, this), this.y, f(g0Var), this.B, g0Var.f77507e, g0Var.f77508f, function0);
                        q0Var.init();
                        return new in.swiggy.android.widget.compose.kit.h0(q0Var.w, new RigComposeWidgetFactory$createToingSlot$1(1, q0Var, q0.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RigComposeWidgetFactory$createToingSlot$2(0, q0Var, q0.class, "onImpression", "onImpression()V", 0), new RigComposeWidgetFactory$createToingSlot$3(0, q0Var, q0.class, "release", "release()V", 0));
                    case 6:
                        return null;
                    default:
                        androidx.work.impl.model.p.j();
                        return null;
                }
            }
        }
        return null;
    }
}
