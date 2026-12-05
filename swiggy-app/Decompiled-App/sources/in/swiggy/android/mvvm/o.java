package in.swiggy.android.mvvm;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.model.AsyncLayoutType;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends g {
    public static final int[] P = {3, 2, 1};
    public static final int[] Q = {4, 3, 2};
    public static final int[] R = {2, 2, 1};
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(final androidx.work.impl.l lVar, in.swiggy.android.utils.deviceinfo.b bVar, IFeatureFlags iFeatureFlags) {
        super(lVar, bVar, iFeatureFlags);
        iFeatureFlags.getClass();
        final int i2 = 0;
        this.E = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                androidx.work.impl.l lVar2 = lVar;
                switch (i3) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        final int i3 = 3;
        this.F = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                androidx.work.impl.l lVar2 = lVar;
                switch (i4) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        this.G = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(21));
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                o oVar = this.b;
                switch (i4) {
                    case 0:
                        return p0.e(new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.search_restaurant_item_v2), oVar.a().a(o.P)), new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.item_rig_layout), oVar.a().a(o.R)), new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.item_horizontal_menu_layout_v2), oVar.a().a(o.Q)));
                    default:
                        return (HashMap) oVar.H.getF87262a();
                }
            }
        });
        final int i4 = 1;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        return p0.e(new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.search_restaurant_item_v2), oVar.a().a(o.P)), new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.item_rig_layout), oVar.a().a(o.R)), new Pair(Integer.valueOf(in.swiggy.android.widget.rxcards.f.item_horizontal_menu_layout_v2), oVar.a().a(o.Q)));
                    default:
                        return (HashMap) oVar.H.getF87262a();
                }
            }
        });
        final int i5 = 4;
        this.J = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                androidx.work.impl.l lVar2 = lVar;
                switch (i6) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        this.K = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(22));
        final int i6 = 5;
        this.L = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                androidx.work.impl.l lVar2 = lVar;
                switch (i7) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        final int i7 = 6;
        this.M = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                androidx.work.impl.l lVar2 = lVar;
                switch (i8) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        this.N = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i4;
                androidx.work.impl.l lVar2 = lVar;
                switch (i8) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
        final int i8 = 2;
        this.O = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mvvm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                androidx.work.impl.l lVar2 = lVar;
                switch (i9) {
                    case 0:
                        HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.menu.f.menu_header_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_filter_badge_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4), new in.swiggy.android.commonsui.model.a(0, 1)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.filters.g.item_filter_group_inline_revamped), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE.putAll(lVar2.c(PreFetchMapKey.MENU_PARENT));
                        return mapE;
                    case 1:
                        HashMap map = new HashMap();
                        map.putAll(lVar2.c(PreFetchMapKey.BOLT_COLLECTION_PARENT));
                        return map;
                    case 2:
                        HashMap map2 = new HashMap();
                        map2.putAll(lVar2.c(PreFetchMapKey.COLLECTION_CHILD_PARENT));
                        return map2;
                    case 3:
                        HashMap mapE2 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 6)), new Pair(Integer.valueOf(in.swiggy.android.commonapp.i.stacked_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                        mapE2.putAll(lVar2.c(PreFetchMapKey.FOOD_PARENT));
                        return mapE2;
                    case 4:
                        HashMap mapE3 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.item_search_suggestion_result_new), new in.swiggy.android.commonsui.model.a(0, 5)));
                        mapE3.putAll(lVar2.c(PreFetchMapKey.SEARCH_SUGGESTION));
                        return mapE3;
                    case 5:
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap mapE4 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE4.putAll(lVar2.c(PreFetchMapKey.DINEOUT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType, mapE4));
                    default:
                        HashMap mapE5 = p0.e(new Pair(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2)));
                        mapE5.putAll(lVar2.c(PreFetchMapKey.COLLECTION_PARENT));
                        return mapE5;
                }
            }
        });
    }
}
