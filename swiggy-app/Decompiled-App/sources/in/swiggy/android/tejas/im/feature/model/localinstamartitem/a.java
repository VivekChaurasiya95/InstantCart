package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.mxn.feature.discovery.viewmodels.d;
import in.swiggy.android.mxn.feature.habitforming.b;
import in.swiggy.android.mxn.feature.habitforming.n;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.nativemxn.v;
import in.swiggy.android.mxn.grid.nativemxn.w;
import in.swiggy.android.mxn.l;
import in.swiggy.android.tejas.oldapi.models.cart.c;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import in.swiggy.android.tejas.print.data.ValidationError;
import in.swiggy.android.tejas.print.data.ValidationErrorCode;
import in.swiggy.android.tejas.print.data.ValidationStatus;
import in.swiggy.android.tejas.print.data.q;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.k;
import in.swiggy.android.track.v4.network.OrderDetails;
import in.swiggy.android.track.v4.network.TrackWidgetPollingRequestV2;
import in.swiggy.android.track.v4.viewmodels.immersiveads.m;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;
import in.swiggy.android.track.v4.viewmodels.widgetvm.h;
import in.swiggy.android.track.v4.viewmodels.widgetvm.i;
import in.swiggy.android.track.v4.viewmodels.widgetvm.j;
import in.swiggy.android.track.v4.viewmodels.widgetvm.o;
import in.swiggy.android.track.v4.viewmodels.widgetvm.p;
import in.swiggy.android.track.v4.viewmodels.widgetvm.t;
import in.swiggy.android.track.v4.viewmodels.widgetvm.x;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66153a;

    public /* synthetic */ a(int i2) {
        this.f66153a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f66153a) {
            case 0:
                return LocalInstamartVariation._childSerializers$_anonymous_$1();
            case 1:
                c.Companion bVar = c.INSTANCE;
                return new e(z1.f88597a, 0);
            case 2:
                c.Companion bVar2 = c.INSTANCE;
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, z1Var);
            case 3:
                in.swiggy.android.tejas.oldapi.models.order.c.b bVar3 = in.swiggy.android.tejas.oldapi.models.order.c.Companion;
                return new e(z1.f88597a, 0);
            case 4:
                BatchValidateDocument.Companion bVar4 = BatchValidateDocument.INSTANCE;
                return ValidationStatus.INSTANCE.serializer();
            case 5:
                return new e(BatchValidateDocument.a.INSTANCE, 0);
            case 6:
                return new e(q.INSTANCE, 0);
            case 7:
                z1 z1Var2 = z1.f88597a;
                return new r0(z1Var2, z1Var2);
            case 8:
                return new e(z1.f88597a, 0);
            case 9:
                ValidateDocumentResponse.Companion bVar5 = ValidateDocumentResponse.INSTANCE;
                return ValidationStatus.INSTANCE.serializer();
            case 10:
                ValidationError.Companion bVar6 = ValidationError.INSTANCE;
                return ValidationErrorCode.INSTANCE.serializer();
            case 11:
                return ValidationErrorCode._init_$_anonymous_();
            case 12:
                return ValidationStatus._init_$_anonymous_();
            case 13:
                return p0.e(new Pair(in.swiggy.android.track.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_empty_space_layout)), new Pair(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.grid_card_widget_dls)), new Pair(v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.grid_card_widget_lite_list)), new Pair(w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.grid_card_widget_lite_single)), new Pair(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.fyi_banner_layout)), new Pair(b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.item_discovery_milestones)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.v.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_nba_widget_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_critical_comms_widget_layout)), new Pair(p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_actionable_info_panel_layout)), new Pair(i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.order_item_summary)), new Pair(d0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_status_widget_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.w.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.dummy_item_placeholder)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_fyi_scrollable_widget)), new Pair(x.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_savings_widget)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.pharma_callout_widget_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_order_items_callout_widget)), new Pair(in.swiggy.android.track.v4.viewmodels.openboxdelivery.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_obd_listing_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_faq_v2_widget_layout)));
            case 14:
                return p0.e(new Pair(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_faq_v2_item_layout)));
            case 15:
                return p0.e(new Pair(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.order_item_header)), new Pair(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.order_item)), new Pair(in.swiggy.android.track.viewmodels.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_empty_space_layout)));
            case 16:
                return p0.e(new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.callout_widget_item_layout)));
            case 17:
                return p0.e(new Pair(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.fyi_scrollable_banner_item_layout)));
            case 18:
                return p0.e(new Pair(in.swiggy.android.track.v4.viewmodels.immersiveads.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_ad_placeholder_wrapper)), new Pair(in.swiggy.android.track.v4.viewmodels.immersiveads.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_image_ads_layout)), new Pair(m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_video_ads_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.immersiveads.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_lottie_ads_layout)), new Pair(in.swiggy.android.track.v4.viewmodels.immersiveads.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.item_track_dw_ads_layout)));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return p0.e(new Pair(in.swiggy.android.mxn.feature.habitforming.p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.item_hb_milestone)), new Pair(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, l.item_hb_milestone_stroke)));
            case 20:
                return p0.e(new Pair(in.swiggy.android.track.v4.viewmodels.widgetvm.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_actionable_info_item_layout)), new Pair(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_actionable_info_item_v2_layout)));
            case 21:
                return p0.e(new Pair(in.swiggy.android.track.v4.viewmodels.openboxdelivery.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, k.track_obd_item_layout)));
            case 22:
                int i2 = TrackOrderActivity.N;
                return Unit.f87273a;
            case 23:
                return g.m(1056, 627, 480, null, "shivangi/New%20TS%20with%20DND/address.png", false, true, false, false);
            case 24:
                return Unit.f87273a;
            case 25:
                int i3 = EditReceiverDetailsFragment.C1;
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                g gVar = g.f31990a;
                return g.l(BusinessLine.Food, "android/static-assets/others/track_screen/tickmark.lottie");
            case 28:
                return OrderDetails._childSerializers$_anonymous_();
            default:
                return TrackWidgetPollingRequestV2._childSerializers$_anonymous_();
        }
    }
}
