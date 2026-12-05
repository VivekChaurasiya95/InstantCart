package in.swiggy.android.feature.rating.sampling.ui;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.x;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.feature.landing.viewmodel.k;
import in.swiggy.android.feature.search.facets.m;
import in.swiggy.android.feature.search.facets.s;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.vegmode.w;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.restaurantlistingpage.repeatitems.g;
import in.swiggy.android.searchlanding.o;
import in.swiggy.android.t;
import in.swiggy.android.view.filtergroup.j;
import in.swiggy.android.view.filtergroup.l;
import in.swiggy.android.view.filtergroup.n;
import in.swiggy.android.view.filtergroup.p;
import in.swiggy.android.view.filtergroup.q;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49933a;

    public /* synthetic */ c(int i2) {
        this.f49933a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f49933a) {
            case 0:
                int i2 = RatingSampleHalfCardFragment.g2;
                return Unit.f87273a;
            case 1:
                return new kotlinx.serialization.internal.e(z1.f88597a, 0);
            case 2:
                return Unit.f87273a;
            case 3:
                return p0.e(new Pair(k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, i.item_faq)));
            case 4:
                return new x0();
            case 5:
                return Unit.f87273a;
            case 6:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 7:
                return p0.e(new Pair(in.swiggy.android.searchlanding.recents.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, o.search_recent_item)), new Pair(in.swiggy.android.searchlanding.recents.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, o.search_recent_header)));
            case 8:
                return p0.e(new Pair(m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_search_facet)), new Pair(in.swiggy.android.feature.search.facets.t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_search_sort)), new Pair(in.swiggy.android.feature.search.facets.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_search_halfcard_facet)), new Pair(s.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_overlay_facet)));
            case 9:
                return p0.e(new Pair(g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_dish_horizontal_layout)), new Pair(in.swiggy.android.restaurantlistingpage.repeatitems.b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_horizontal_dish_compact_layout)));
            case 10:
                return p0.e(new Pair(in.swiggy.android.feature.search.aisuggestions.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, t.item_ai_suggestion)));
            case 11:
                return new ObservableInt(in.swiggy.android.searchresults.g.dish_v3_bg_color);
            case 12:
                return new ObservableBoolean(false);
            case 13:
                return Unit.f87273a;
            case 14:
                return new Handler(Looper.getMainLooper());
            case 15:
                int i3 = UserPhoneNumberConsentActivity.A;
                return Unit.f87273a;
            case 16:
                return new in.swiggy.android.discovery.navigation.b();
            case 17:
                return new in.swiggy.android.viewmodelfactoryutils.f(h.connection_error, null);
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                x xVar = w.f50632a;
                return Boolean.FALSE;
            case 20:
                HashMap mapE = p0.e(new Pair(in.swiggy.android.view.filtergroup.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_inline)), new Pair(in.swiggy.android.view.filtergroup.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_active_button)), new Pair(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_dropdown)));
                mapE.putAll((HashMap) in.swiggy.android.filtergroup.c.b.getF87262a());
                return mapE;
            case 21:
                return p0.e(new Pair(in.swiggy.android.view.filtergroup.g.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_button)), new Pair(in.swiggy.android.view.filtergroup.i.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_divider)), new Pair(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_active_button_v2)), new Pair(in.swiggy.android.view.filtergroup.o.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_rec_group_dropdown)), new Pair(p.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_rec_group_button)), new Pair(in.swiggy.android.view.filtergroup.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_disabled_selected_chip)), new Pair(in.swiggy.android.view.filtergroup.m.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_quick_filter_dropdown)), new Pair(q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_toggle_veg_nonveg_chip)), new Pair(in.swiggy.android.view.filtergroup.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_with_animation)));
            case 22:
                return p0.e(new Pair(in.swiggy.android.feature.offers.newsortfilter.viewmodel.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_half_card_discovery_layout)));
            case 23:
                HashMap mapE2 = p0.e(new Pair(in.swiggy.android.view.filtergroup.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_active_button_revamped)), new Pair(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_dropdown_revamped)), new Pair(in.swiggy.android.view.filtergroup.k.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_inline_revamped)), new Pair(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.filters.g.item_filter_group_more_inline)));
                mapE2.putAll((HashMap) in.swiggy.android.filtergroup.c.b.getF87262a());
                return mapE2;
            case 24:
                Lazy lazy = in.swiggy.android.food.utils.i.f51091a;
                return p0.e(new Pair(in.swiggy.android.widget.primaryfilters.internal.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_rectangular_item)), new Pair(in.swiggy.android.widget.primaryfilters.internal.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_tabbed_item)), new Pair(in.swiggy.android.widget.primaryfilters.internal.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widgets.primaryfilters.e.primary_filter_image_item)));
            case 25:
                int i4 = FoodDiscoveryFragment.m2;
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.b(1) == PerformanceLevel.LOW);
            case 26:
                return new x0();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.feature.collection.usecase.e();
            case 28:
                return null;
            default:
                return new in.swiggy.android.viewmodelfactoryutils.f(h.connection_error, null);
        }
    }
}
