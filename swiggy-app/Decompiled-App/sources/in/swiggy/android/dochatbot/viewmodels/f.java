package in.swiggy.android.dochatbot.viewmodels;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.feature.chatbubble.v2.FloatingBubbleServiceV2;
import in.swiggy.android.feature.collection.u0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45640a;

    public /* synthetic */ f(int i2) {
        this.f45640a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45640a) {
            case 0:
                return Integer.valueOf(com.bumptech.glide.d.Q());
            case 1:
                return Integer.valueOf(com.bumptech.glide.d.Q());
            case 2:
                return new Handler(Looper.getMainLooper());
            case 3:
                return p0.e(new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_guest_and_date_drop_down)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_guest_count_item)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_date_slot_item)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_offer_widget_view_stub)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_deal_note)), new Pair(in.swiggy.android.mxn.grid.nativemxn.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(in.swiggy.android.mxn.grid.nativemxn.v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(in.swiggy.android.mxn.grid.nativemxn.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)));
            case 4:
                return Unit.f87273a;
            case 5:
                return p0.e(new Pair(in.swiggy.android.dish.dishviewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_do_dish_favorite_v1_info)), new Pair(in.swiggy.android.menu.category.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_category_header_v4)), new Pair(in.swiggy.android.menu.category.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.menu.f.menu_subcategory_header_layout_v4)), new Pair(m0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.item_parent_category_widget)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.offers.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_offers_deal_and_offer_item)), new Pair(in.swiggy.android.widget_item_textbanner.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_item_textbanner.b.item_text_banner)), new Pair(in.swiggy.android.widgetitem.dishfirst.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgetitem.dishfirst.x.grid_dish_first_item)), new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.item_dish_v4_info)), new Pair(in.swiggy.android.dish.crosssell.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dish.h.menu_cross_sell_layout)), new Pair(in.swiggy.android.mxn.grid.nativemxn.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(in.swiggy.android.mxn.grid.nativemxn.v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(in.swiggy.android.mxn.grid.nativemxn.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)), new Pair(in.swiggy.android.dish.dishviewmodels.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.item_digital_menu_masthead)), new Pair(in.swiggy.android.dodigitalmenu.viewmodel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.digital_menu_switch_next_category)), new Pair(in.swiggy.android.dodigitalmenu.viewmodel.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.layout_digital_menu_empty_state)), new Pair(in.swiggy.android.dodigitalmenu.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.layout_dm_curation_shimmer)), new Pair(in.swiggy.android.dodigitalmenu.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.dls.dodigitalmenu.d.item_dm_curation_feedback)));
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 10:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 11:
                in.swiggy.android.dodigitalmenu.ui.fragment.j jVar = DoDigitalMenuFragment.Companion;
                return Unit.f87273a;
            case 12:
                int i2 = ParentCategoryView.f46268j;
                return Unit.f87273a;
            case 13:
                int i3 = ParentCategoryView.f46268j;
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return new in.swiggy.android.dls.a("", "");
            case 17:
                return Unit.f87273a;
            case 18:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.dineout_restaurant_detail_masthead)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.edp_masthead)), new Pair(in.swiggy.android.mxn.grid.nativemxn.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(in.swiggy.android.mxn.grid.nativemxn.v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(in.swiggy.android.mxn.grid.nativemxn.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)), new Pair(in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_reminderwidget_v2)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_page_section_navigator_item)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_features)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_feature_v2)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_location)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.offers.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_offers_deal_and_offer_item)), new Pair(in.swiggy.android.dogallery.viewmodels.menu.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dogallery.f.dineout_menu_images)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_deal_note)), new Pair(in.swiggy.android.widget.multisizemxn.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.multisizemxn.d.widget_staggered_grid)), new Pair(in.swiggy.android.widget.commons.cardheader.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.commons.g.card_header_dls)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.events.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.ticket_purchase_widget_item)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.bot.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_ai_review_summary_layout)));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return p0.e(new Pair(in.swiggy.android.dogallery.viewmodels.menu.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dogallery.f.dineout_menu_image_item)));
            case 20:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.dineout_restaurant_detail_masthead)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.edp_masthead)), new Pair(in.swiggy.android.mxn.grid.nativemxn.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(in.swiggy.android.mxn.grid.nativemxn.v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(in.swiggy.android.mxn.grid.nativemxn.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)), new Pair(in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_reminderwidget_v2)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_page_section_navigator_item)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_features)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_feature_v2)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.rx_location)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.offers.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_offers_deal_and_offer_item)), new Pair(in.swiggy.android.dogallery.viewmodels.menu.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dogallery.f.dineout_menu_images)), new Pair(in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.docombinedinventory.c.dineout_combined_inventory_deal_note)), new Pair(in.swiggy.android.widget.multisizemxn.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.multisizemxn.d.widget_staggered_grid)), new Pair(in.swiggy.android.widget.commons.cardheader.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.commons.g.card_header_dls)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.events.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.ticket_purchase_widget_item)), new Pair(in.swiggy.android.dodineoutwidgets.viewmodels.bot.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_ai_review_summary_layout)));
            case 21:
                return Unit.f87273a;
            case 22:
                return Unit.f87273a;
            case 23:
                return Unit.f87273a;
            case 24:
                int i4 = FloatingBubbleServiceV2.o;
                return Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels);
            case 25:
                return new u0();
            case 26:
                return new in.swiggy.android.searchcommons.error.b(in.swiggy.android.searchcommons.i.gifting_empty_error_image);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.feature.collection.usecase.e();
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
