package in.swiggy.android.clusterwidget.themedrop;

import androidx.camera.core.impl.utils.e;
import androidx.databinding.ObservableField;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.discovery.splitpage.j;
import in.swiggy.android.discovery.splitpage.l;
import in.swiggy.android.discovery.splitpage.m;
import in.swiggy.android.discovery.splitpage.o;
import in.swiggy.android.feature.landing.viewmodel.n0;
import in.swiggy.android.feature.offers.newsortfilter.viewmodel.d;
import in.swiggy.android.feature.search.presearchquery.h;
import in.swiggy.android.filters.g;
import in.swiggy.android.locationhalfcard.viewmodels.f;
import in.swiggy.android.mvvm.viewmodels.account.k;
import in.swiggy.android.mvvm.viewmodels.account.n;
import in.swiggy.android.mvvm.viewmodels.p;
import in.swiggy.android.mvvm.viewmodels.q;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.h1;
import kotlinx.serialization.internal.o0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31277a;

    public /* synthetic */ a(int i2) {
        this.f31277a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31277a) {
            case 0:
                return new ObservableField();
            case 1:
                return new ObservableField();
            case 2:
                return new ObservableField("");
            case 3:
                return new e(9);
            case 4:
                return p0.e(new Pair(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.split_card_nagivation_item)), new Pair(m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.split_card_nagivation_item_v2)), new Pair(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.split_card_nagivation_horizontal_item)), new Pair(o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.split_card_navigation_trapezium_tab_item)));
            case 5:
                return p0.e(new Pair(k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.address_list_item)), new Pair(q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.generic_section_header_layout)), new Pair(in.swiggy.android.mvvm.viewmodels.account.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.add_new_address_button_layout)), new Pair(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.order_for_others_info_card_layout)));
            case 6:
                return p0.e(new Pair(in.swiggy.android.viewmodels.j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, g.item_filter_suggestion_v2)));
            case 7:
                return p0.e(new Pair(in.swiggy.android.feature.offers.newsortfilter.viewmodel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_half_card_tab_layout)), new Pair(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, g.item_half_card_discovery_layout)));
            case 8:
                return p0.e(new Pair(in.swiggy.android.feature.dbbpopup.view.viewmodel.n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.offer_bundles_recycler_view_item)));
            case 9:
                return p0.e(new Pair(in.swiggy.android.feature.scenes.viewmodel.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.rx_container_with_element)));
            case 10:
                return p0.e(new Pair(in.swiggy.android.widgetviewmodels.search.presearchquery.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.pre_search_query_item)), new Pair(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.pre_search_query_item_v2)), new Pair(in.swiggy.android.feature.search.presearchquery.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.pre_search_query_staggered_item_squircle_v2)), new Pair(in.swiggy.android.widgetviewmodels.search.presearchquery.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.pre_search_query_staggered_item_v2)));
            case 11:
                return new HashMap();
            case 12:
                return p0.e(new Pair(in.swiggy.android.orderdetails.viewmodel.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.orderdetails.g.item_row_help_conversation)), new Pair(in.swiggy.android.mvvm.viewmodels.account.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_row_help_conversation_active)));
            case 13:
                return p0.e(new Pair(in.swiggy.android.mvvm.viewmodels.account.l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_row_chat_contents)));
            case 14:
                return p0.e(new Pair(f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_location_off)), new Pair(in.swiggy.android.locationhalfcard.viewmodels.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_location_heading)), new Pair(p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_divider_desired_top_bottom_margin_layout)), new Pair(in.swiggy.android.locationhalfcard.viewmodels.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_location_address)), new Pair(in.swiggy.android.locationhalfcard.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_enter_location_manually)), new Pair(in.swiggy.android.locationhalfcard.viewmodels.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_location_select_and_proceed)));
            case 15:
                return p0.e(new Pair(n0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_vertical_plans_layout)));
            case 16:
                return Unit.f87273a;
            case 17:
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            case 21:
                h1 h1VarD2 = in.swiggy.android.commons.utils.f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(in.swiggy.android.commons.utils.f.b().w2()));
            case 22:
                return Unit.f87273a;
            case 23:
                return new LinkedHashSet();
            case 24:
                return new kotlinx.serialization.d(kotlin.jvm.internal.q.a(Function0.class), new Annotation[0]);
            case 25:
                return Unit.f87273a;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return new kotlinx.serialization.internal.e(o0.f88561a, 0);
            default:
                return new kotlinx.serialization.internal.e(in.swiggy.android.commonsui.view.illustration.p.f32858a, 0);
        }
    }
}
