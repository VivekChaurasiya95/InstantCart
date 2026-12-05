package in.swiggy.android.lottieloader;

import androidx.databinding.ObservableInt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menu.header.t0;
import in.swiggy.android.menupage.viewmodel.x;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.nativemxn.v;
import in.swiggy.android.mxn.grid.nativemxn.w;
import in.swiggy.android.t;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55602a;

    public /* synthetic */ b(int i2) {
        this.f55602a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f55602a) {
            case 0:
                return new kotlinx.serialization.internal.e(f.f55605a, 0);
            case 1:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 2:
                return p0.e(new Pair(in.swiggy.android.menu.header.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_badge_layout)));
            case 3:
                return new LinkedHashSet();
            case 4:
                return Integer.valueOf(in.swiggy.android.dls.g.slateAlpha60);
            case 5:
                return Integer.valueOf(in.swiggy.android.dls.g.slateAlpha15);
            case 6:
                return Unit.f87273a;
            case 7:
                return new x0();
            case 8:
                Pair pair = new Pair(in.swiggy.android.menupage.widgetviewmodel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_filter_badge_layout_v5));
                Pair pair2 = new Pair(h0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_header_layout_v4));
                int i2 = in.swiggy.android.menu.f.menu_header_layout_v5;
                return p0.e(pair, pair2, new Pair(l0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i2)), new Pair(t0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i2)), new Pair(in.swiggy.android.dish.toppicks.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_horizontal_carousal_layout_v4)), new Pair(in.swiggy.android.menu.category.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_category_header_v4)), new Pair(in.swiggy.android.menucommons.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_freebie_widget_layout)), new Pair(in.swiggy.android.menu.category.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_subcategory_header_layout_v4)), new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)), new Pair(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, n.lottie_loader_layout)), new Pair(in.swiggy.android.feature.menuv2.viewmodel.shimmer.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_text_loader_layout)), new Pair(in.swiggy.android.feature.menuv2.viewmodel.shimmer.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.layout_menu_descriptive_shimmer_v2)), new Pair(in.swiggy.android.menupage.error.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_error_state_v4)), new Pair(in.swiggy.android.menupage.error.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_error_state_v4_toing)), new Pair(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.grid_card_widget_v4)), new Pair(in.swiggy.android.menu.category.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.item_category_footer_v4)), new Pair(in.swiggy.android.feature.menuv2.viewmodel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.layout_item_collection_header_v4)), new Pair(in.swiggy.android.feature.search.searchbar.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.item_search_bar_v4)), new Pair(in.swiggy.android.feature.home.grid.nativemn.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_offers_grid_card_widget_v4)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)), new Pair(in.swiggy.android.dish.crosssell.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_cross_sell_layout)), new Pair(x.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_tapped_section_layout)), new Pair(in.swiggy.android.menucommons.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_tap_section_title_layout)), new Pair(in.swiggy.android.menupage.widgetviewmodel.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_empty_filter_layout)), new Pair(in.swiggy.android.dish.reorder.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_vertical_item_layout)), new Pair(in.swiggy.android.dish.reorder.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_reorder_footer_layout)), new Pair(in.swiggy.android.menu.category.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_combo_header_layout)), new Pair(in.swiggy.android.dish.dishviewmodels.p0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.combo_item_root_layout)));
            case 9:
                HashMap map = new HashMap((HashMap) in.swiggy.android.menupage.provider.f.f56529a.getF87262a());
                map.put(in.swiggy.android.feature.menuv2.viewmodel.shimmer.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_full_shimmer_layout_v4));
                return map;
            case 10:
                HashMap map2 = new HashMap((HashMap) in.swiggy.android.menupage.provider.f.f56529a.getF87262a());
                map2.put(in.swiggy.android.feature.menuv2.viewmodel.shimmer.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_full_shimmer_layout_v5));
                return map2;
            case 11:
                return p0.e(new Pair(in.swiggy.android.feature.menuv2.viewmodel.shimmer.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_search_shimmer_layout)), new Pair(in.swiggy.android.feature.menuv2.viewmodel.shimmer.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_text_loader_layout)), new Pair(in.swiggy.android.menu.category.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_category_header_v4)), new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)), new Pair(in.swiggy.android.dish.search.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_pre_search_item)), new Pair(in.swiggy.android.dish.search.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_pre_search_image_viewgroup_a)), new Pair(in.swiggy.android.dish.search.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_pre_search_image_viewgroup_b)), new Pair(in.swiggy.android.dish.search.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_pre_search_image_viewgroup_c)), new Pair(in.swiggy.android.dish.crosssell.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_cross_sell_layout)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)));
            case 12:
                return p0.e(new Pair(in.swiggy.android.menupage.widgetviewmodel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_fab_item_layout)));
            case 13:
                return p0.e(new Pair(in.swiggy.android.menu.tabsection.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_category_tab_section_item_layout)), new Pair(in.swiggy.android.menu.category.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_category_header_v4)), new Pair(in.swiggy.android.menu.category.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_subcategory_header_layout_v4)), new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)), new Pair(in.swiggy.android.dish.crosssell.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_cross_sell_layout)), new Pair(in.swiggy.android.menu.category.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.item_category_footer_v4)));
            case 14:
                return p0.e(new Pair(in.swiggy.android.menu.header.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.item_menu_badge_info)));
            case 15:
                return p0.e(new Pair(in.swiggy.android.menupage.subpages.couponcard.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.item_coupon_tnc_points_v4)), new Pair(in.swiggy.android.menupage.subpages.couponcard.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.item_coupon_benefit_points_v4)), new Pair(in.swiggy.android.menupage.subpages.couponcard.viewmodels.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.item_coupon_tnc_title_v4)), new Pair(in.swiggy.android.orderdetails.viewmodel.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.offer_bottom_space_layout)));
            case 16:
                return new ObservableInt(in.swiggy.android.commonsui.ui.g.dimen_160dp);
            case 17:
                return new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return p0.e(new Pair(in.swiggy.android.menupage.subpages.outletselector.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.outlet_selector_listing_item_layout)), new Pair(in.swiggy.android.menucommons.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.outlet_selector_title_layout)), new Pair(in.swiggy.android.menupage.subpages.outletselector.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.outlet_selector_more_outlet_layout)), new Pair(in.swiggy.android.menupage.subpages.outletselector.viewmodels.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.outlet_selector_actionable_title_layout)));
            case 21:
                return p0.e(new Pair(in.swiggy.android.menupage.widgetviewmodel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menupage.j.menu_fab_item_layout_v4)));
            case 22:
                return Unit.f87273a;
            case 23:
                return Unit.f87273a;
            case 24:
                return p0.e(new Pair(in.swiggy.android.feature.filters.viewmodel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_content_v2)), new Pair(in.swiggy.android.feature.filters.viewmodel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_search_no_result)));
            case 25:
                return p0.e(new Pair(in.swiggy.android.feature.filters.viewmodel.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_tab_layout)), new Pair(in.swiggy.android.feature.filters.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_tab_layout_v2)));
            case 26:
                return p0.e(new Pair(in.swiggy.android.feature.explicitSignals.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.ftue_row_item)));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return p0.e(new Pair(in.swiggy.android.dish.customisation.viewmodels.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_item)), new Pair(in.swiggy.android.dish.customisation.viewmodels.t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_more_customization_item)), new Pair(in.swiggy.android.dish.customisation.viewmodels.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_v4_padding_customization)), new Pair(in.swiggy.android.menucommons.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.v4_addon_group_title_layout)));
            case 28:
                return p0.e(new Pair(in.swiggy.android.feature.filters.viewmodel.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_tab_layout)), new Pair(in.swiggy.android.feature.filters.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.item_filter_tab_layout_v2)));
            default:
                return p0.e(new Pair(in.swiggy.android.feature.search.srp.improductdescription.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_im_product_image)));
        }
    }
}
