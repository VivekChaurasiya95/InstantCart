package in.swiggy.android.mvvm;

import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableField;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.nativemxn.v;
import in.swiggy.android.mxn.grid.nativemxn.w;
import in.swiggy.android.t;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57883a;

    public /* synthetic */ p(int i2) {
        this.f57883a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f57883a) {
            case 0:
                return p0.e(new Pair(in.swiggy.android.mvvm.viewmodels.q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.generic_section_header_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_empty_space_layout)));
            case 1:
                return p0.e(new Pair(in.swiggy.android.feature.reorder.viewmodel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_reorder_card_layout)));
            case 2:
                return p0.e(new Pair(in.swiggy.android.irctc.header.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_irctc_meta)));
            case 3:
                return p0.e(new Pair(in.swiggy.android.irctc.header.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_irctc_station)));
            case 4:
                return new HashMap();
            case 5:
                return new in.swiggy.android.dls.button.c(ButtonType.Primary, "", null, null, true, null, 224);
            case 6:
                return new in.swiggy.android.dls.button.c(ButtonType.Primary, "", null, null, true, null, 224);
            case 7:
                return new ObservableField(new in.swiggy.android.dls.button.a(in.swiggy.android.commonapp.f.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
            case 8:
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return null;
            case 12:
                return Unit.f87273a;
            case 13:
                return new com.swiggy.android.dw.parser.a();
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                return new in.swiggy.android.menucommons.generator.b();
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return new Handler(Looper.getMainLooper());
            case 21:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.dynamicwidget.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card)), new Pair(in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.animated_featured_do_rx_item)), new Pair(in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_media_card_details)));
            case 22:
                Pair pair = new Pair(in.swiggy.android.mxn.instamart.grid.viewModel.marker.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_marker_item));
                Pair pair2 = new Pair(in.swiggy.android.mxn.instamart.grid.viewModel.marker.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_marker_item_description));
                Pair pair3 = new Pair(in.swiggy.android.mxn.instamart.pathways.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_pathway_item_layout));
                int i2 = in.swiggy.android.mxn.l.grid_shopping_list_item;
                return p0.e(pair, pair2, pair3, new Pair(in.swiggy.android.mxn.instamart.shoppingList.search.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i2)), new Pair(in.swiggy.android.mxn.instamart.shoppingList.listing.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i2)), new Pair(in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_im_pdp_obd_callout)));
            case 23:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.stackedwidget.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.stacked_widget_container)));
            case 24:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.stackedwidget.tabs.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stack_widget_tab)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.tabs.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stacked_widget_image)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.tabs.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stacked_widget_image_square)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.tabs.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stacked_widget_image_progress_bar)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.tabs.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stacked_widget_dineout_custom_size_image)));
            case 25:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.habitforming.p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_hb_milestone)), new Pair(in.swiggy.android.mxn.feature.habitforming.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_hb_milestone_stroke)));
            case 26:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.dynamicwidget.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card_wrapper)), new Pair(in.swiggy.android.widget.item.meals.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.item.meals.i.animated_carousel_meal_item)), new Pair(in.swiggy.android.mxn.feature.reels.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.bytes_widget_card)));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return p0.e(new Pair(in.swiggy.android.mxn.gifting.grid.viewmodel.items.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_product_card_item)), new Pair(in.swiggy.android.mxn.gifting.grid.viewmodel.items.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_hamper_card_item)));
            case 28:
                return p0.e(new Pair(in.swiggy.android.mxn.coloredChips.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_retry_widget_chip)));
            default:
                HashMap mapE = p0.e(new Pair(in.swiggy.android.mxn.grid.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_ad_placeholder_wrapper)), new Pair(in.swiggy.android.rive.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_rive_item)), new Pair(in.swiggy.android.mxn.grid.viewmodels.eatapp.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.dynamic_banner)), new Pair(in.swiggy.android.mxn.grid.viewmodels.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item_with_sla)), new Pair(in.swiggy.android.mxn.grid.viewmodels.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item)), new Pair(in.swiggy.android.mxn.grid.viewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_native_ad_view)), new Pair(in.swiggy.android.mxn.grid.viewmodels.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item_with_text)), new Pair(in.swiggy.swiggy.mxn_kit.common.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_empty_item)), new Pair(in.swiggy.android.mxn.feature.home.stores.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_store_item)), new Pair(in.swiggy.android.mxn.feature.home.timebound.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_timebound_offer_small)), new Pair(in.swiggy.android.mxn.feature.home.timebound.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_timebound_offer_big)), new Pair(in.swiggy.android.mxn.grid.viewmodels.remotelottie.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_lottie_item_visibility_controlled)), new Pair(in.swiggy.android.mxn.grid.viewmodels.remotelottie.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_lottie_item)), new Pair(in.swiggy.android.mxn.grid.nativemxn.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_dls)), new Pair(v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_list)), new Pair(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget_lite_single)), new Pair(in.swiggy.android.mxn.feature.home.textbox.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_text_box_item)), new Pair(in.swiggy.android.mxn.feature.home.fliptext.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_dynamic_fliptext)), new Pair(in.swiggy.android.mxn.grid.viewmodels.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_widget_video_card)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.large_entity_tile_item)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.small_entity_tile)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.small_entity_tile_v2)), new Pair(in.swiggy.android.mxn.feature.home.swiggyonenba.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_swiggy_one_nba)), new Pair(in.swiggy.android.mxn.feature.home.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.story_video_card)), new Pair(in.swiggy.android.mxn.feature.home.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.collection_video_card)), new Pair(in.swiggy.android.mxn.feature.dynamicwidget.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card)), new Pair(in.swiggy.android.mxn.feature.home.textbox.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_page_header)), new Pair(in.swiggy.android.mxn.grid.viewmodels.browsabililty.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_menu_browsability)), new Pair(in.swiggy.android.mxn.grid.viewmodels.itemcollection.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_collection_quicks)), new Pair(in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_reminderwidget_v2)), new Pair(in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_search_suggestion_result_dineout)));
                mapE.putAll((HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59450a.getF87262a());
                mapE.putAll((HashMap) in.swiggy.android.mxn.grid.nativemxn.g.b.getF87262a());
                mapE.putAll((HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59455g.getF87262a());
                return mapE;
        }
    }
}
