package in.swiggy.android.mxn.grid.nativemxn;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.prompt.Generation;
import in.swiggy.android.dash.orderdetails.viewmodels.a0;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.dash.orderdetails.viewmodels.z;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.h1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59458a;

    public /* synthetic */ i(int i2) {
        this.f59458a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f59458a) {
            case 0:
                HashMap mapE = p0.e(new Pair(in.swiggy.android.mxn.grid.viewmodels.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item_with_sla)), new Pair(in.swiggy.android.mxn.grid.viewmodels.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item)), new Pair(in.swiggy.android.mxn.grid.viewmodels.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_native_ad_view)), new Pair(in.swiggy.swiggy.mxn_kit.common.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_empty_item)), new Pair(in.swiggy.android.mxn.feature.home.stores.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_store_item)), new Pair(in.swiggy.android.mxn.feature.home.offer.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.offer_card_v4)), new Pair(in.swiggy.android.mxn.feature.home.offer.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.offer_card_v5)), new Pair(in.swiggy.android.mxn.feature.home.timebound.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_timebound_offer_small)), new Pair(in.swiggy.android.mxn.feature.home.timebound.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.layout_timebound_offer_big)), new Pair(in.swiggy.android.mxn.grid.viewmodels.remotelottie.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_lottie_item_visibility_controlled)), new Pair(in.swiggy.android.mxn.grid.viewmodels.remotelottie.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_lottie_item)), new Pair(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_card_widget)), new Pair(in.swiggy.android.mxn.feature.home.fliptext.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_dynamic_fliptext)), new Pair(in.swiggy.android.mxn.feature.home.swiggyonenba.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_swiggy_one_nba)), new Pair(in.swiggy.android.mxn.feature.dynamicwidget.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card)), new Pair(in.swiggy.android.mxn.grid.viewmodels.browsabililty.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_menu_browsability)));
                mapE.putAll((HashMap) g.f59450a.getF87262a());
                return mapE;
            case 1:
                HashMap mapE2 = p0.e(new Pair(in.swiggy.android.mxn.grid.viewmodels.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_image_item)), new Pair(in.swiggy.swiggy.mxn_kit.common.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_empty_item)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.cta.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.item_stacked_image_cta)), new Pair(in.swiggy.android.mxn.grid.viewmodels.remotelottie.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_remote_lottie_item)), new Pair(in.swiggy.android.mxn.grid.viewmodels.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.grid_widget_video_card)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.large_entity_tile_item)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.small_entity_tile)), new Pair(in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.small_entity_tile_v2)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.placeholder.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.stacked_widget_im_collection_placeholder_item)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.placeholder.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.im_collection_placeholder_item)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.placeholder.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.stacked_widget_dineout_placeholder_item)), new Pair(in.swiggy.android.mxn.feature.stackedwidget.placeholder.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.im_sw_collection_error)));
                mapE2.putAll((HashMap) g.f59450a.getF87262a());
                mapE2.putAll((HashMap) g.b.getF87262a());
                mapE2.putAll((HashMap) g.f59455g.getF87262a());
                return mapE2;
            case 2:
                return p0.e(new Pair(in.swiggy.android.mxn.grid.viewmodels.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.mxn.l.dynamic_listing_shimmer)));
            case 3:
                return Unit.f87273a;
            case 4:
                return Integer.valueOf(in.swiggy.android.mxn.j.category_placeholder);
            case 5:
                return new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
            case 6:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 7:
                h1 h1VarD2 = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 8:
                return (HashMap) g.b.getF87262a();
            case 9:
                return 0;
            case 10:
                return Unit.f87273a;
            case 11:
                return RelevanceType.HYBRID_RESTAURANTS_WIDGET;
            case 12:
                return Integer.valueOf(in.swiggy.android.notificationkit.c.swiggy_notification_white);
            case 13:
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                return Boolean.FALSE;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                return Generation.INSTANCE.getClient();
            case 21:
                return new in.swiggy.android.ondevicellm.food.i();
            case 22:
                return p0.e(new Pair(in.swiggy.android.orderdetails.viewmodel.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_order_fooditem_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_divider_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_dash_divider_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_space_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_order_paymentitem_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_order_summary)), new Pair(in.swiggy.android.orderdetails.viewmodel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_row_help_conversation)), new Pair(a0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.refund_status_card)), new Pair(z.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.refund_status_error_card)), new Pair(in.swiggy.android.orderdetails.viewmodel.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_gray_space_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_empty_space_layout)), new Pair(in.swiggy.android.dash.orderdetails.refund.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.refund_details)), new Pair(in.swiggy.android.dash.orderdetails.refund.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.refund_timeline_state)), new Pair(in.swiggy.android.dash.orderdetails.refund.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.refund_received_feedback_card)), new Pair(c0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dash.i.view_spacer)), new Pair(in.swiggy.android.orderdetails.viewmodel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_order_title_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_dash_faded_layout)), new Pair(in.swiggy.android.orderdetails.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_decx_chat_entry)));
            case 23:
                return p0.e(new Pair(in.swiggy.android.orderdetails.viewmodel.account.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.pager_orderdetails)));
            case 24:
                return Unit.f87273a;
            case 25:
                return p0.e(new Pair(in.swiggy.android.overlays.imRatingCrouton.ui.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(111, in.swiggy.android.overlays.g.rating_crouton_item_layout)));
            case 26:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return p0.e(new Pair(in.swiggy.android.overlays.trackCrouton.ui.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(111, in.swiggy.android.overlays.g.overlay_crouton_item_layout)));
            case 28:
                return Integer.valueOf(in.swiggy.android.dls.f.colorPositive);
            default:
                return new in.swiggy.android.partialcart.w("", null, null, 0, 62);
        }
    }
}
