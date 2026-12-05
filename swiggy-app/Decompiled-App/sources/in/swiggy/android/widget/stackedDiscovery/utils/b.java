package in.swiggy.android.widget.stackedDiscovery.utils;

import android.animation.LayoutTransition;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.stackedDiscovery.viewmodels.e;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.reels.v2.BytesDetailOverlayLayout;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.klytics.swiggylytics.l;
import in.swiggy.klytics.transformer.d;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78594a;

    public /* synthetic */ b(int i2) {
        this.f78594a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f78594a) {
            case 0:
                return p0.e(new Pair(e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.stackedDiscovery.c.layout_stacked_items_shimmer)), new Pair(in.swiggy.android.widget.stackedDiscovery.viewmodels.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.stackedDiscovery.c.stacked_discovery_instamart_error_layout)));
            case 1:
                return Unit.f87273a;
            case 2:
                return new in.swiggy.android.instamart_widgets_kit.utils.b(Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
            case 3:
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                return Boolean.valueOf(in.swiggy.android.perfkit.perfprofiling.a.c(new Pair(2, Float.valueOf(1.0f)), new Pair(1, Float.valueOf(2.0f))) == PerformanceLevel.LOW);
            case 4:
                return Unit.f87273a;
            case 5:
                return p0.e(new Pair(in.swiggy.android.widget_item_booking_card.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget_item_booking_card.e.list_item_booking_card)));
            case 6:
                return new in.swiggy.android.menucommons.generator.b();
            case 7:
                return new in.swiggy.android.menucommons.generator.b();
            case 8:
                return new ObservableBoolean(true);
            case 9:
                return new ObservableBoolean(true);
            case 10:
                List<in.swiggy.android.gridsectionfactory.annotations.a> listA = in.swiggy.android.widgetlist.menufooter.di.b.a();
                int iA = o0.a(b0.q(listA, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (in.swiggy.android.gridsectionfactory.annotations.a aVar2 : listA) {
                    linkedHashMap.put(aVar2.f51704a, aVar2.b);
                }
                HashMap map = new HashMap();
                map.putAll(linkedHashMap);
                return map;
            case 11:
                int i2 = CroutonView.f80181i;
                return Unit.f87273a;
            case 12:
                int i3 = BytesDetailOverlayLayout.f81693e;
                return Unit.f87273a;
            case 13:
                int i4 = FoodReelView.f81697h;
                return Unit.f87273a;
            case 14:
                int i5 = RestaurantCardItem.s;
                return new Handler(Looper.getMainLooper());
            case 15:
                return Unit.f87273a;
            case 16:
                int i6 = DetailHalfCardView.t;
                return Unit.f87273a;
            case 17:
                LayoutTransition layoutTransition = new LayoutTransition();
                layoutTransition.enableTransitionType(2);
                layoutTransition.enableTransitionType(3);
                return layoutTransition;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                int i7 = MaxSaverPriceV2.f83725e;
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(1.0f);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setScale(1.0f, 1.0f, 1.0f, 1.0f);
                colorMatrix.postConcat(colorMatrix2);
                Paint paint = new Paint();
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return paint;
            case 21:
                int i8 = MaxSaverPriceV2.f83725e;
                ColorMatrix colorMatrix3 = new ColorMatrix();
                colorMatrix3.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                colorMatrix4.setScale(1.0f, 1.0f, 1.0f, 0.5f);
                colorMatrix3.postConcat(colorMatrix4);
                Paint paint2 = new Paint();
                paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return paint2;
            case 22:
                return new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#E9A83C"), Color.parseColor("#FDD671"), Color.parseColor("#E2A338"), Color.parseColor("#EBB44C")});
            case 23:
                return Unit.f87273a;
            case 24:
                return new kotlinx.serialization.internal.e(in.swiggy.klytics.swiggylytics.a.f84655a, 0);
            case 25:
                return new kotlinx.serialization.internal.e(in.swiggy.klytics.swiggylytics.a.f84655a, 0);
            case 26:
                kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) in.swiggy.klytics.utils.a.f84687a.getF87262a();
                bVar.getClass();
                return (l) bVar.b("\n  {\n  \"statusCode\": 1,\n  \"statusMessage\": \"Config changed\",\n  \"data\": {\n    \"global_config\": {\n      \"background_batch_size\": 60,\n      \"block_non_real_time_events\": 1,\n      \"max_persist_events_limit\": 2000,\n      \"minimum_battery_level_to_dispatch_events\": 10,\n      \"non_real_batch_size\": 15,\n      \"non_real_max_in_memory\": 400,\n      \"non_real_time_window_size_in_ms\": 30000,\n      \"real_time_batch_size\": 13,\n      \"real_time_max_in_memory\": 200,\n      \"real_time_window_size_in_ms\": 7000,\n      \"retry_times\": 2,\n      \"timeout_in_ms\": 10000\n    },\n    \"real_time_event_list\": [\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-high-priority-card\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-high-priority-card\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-favorite-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-favorite-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-collection-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-collection-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-banner-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-banner-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-brand-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-brand-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-best-brands-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-best-brands-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-carousel-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-high-priority-item-add\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-high-priority-view-menu\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-high-priority-item-card\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-delivering-now-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-delivering-now-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-restaurant-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-restaurant-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-restaurant-sld-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-restaurant-sld-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-dish-search-full-menu-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-dish-search-full-menu-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression_RIG-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-track-media-card\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-similar-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-similar-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-byo-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-byo-restaurant-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-multimedia-card-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-multimedia-card-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-image-card-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-image-card-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-stacked-widgets-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-stacked-widgets-item-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-banner-cta\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-banner-cta\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-track-media-card\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-item-add-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-full-menu-button-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-cba-image-card-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-cba-image-card-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-checkout-button-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"featured-widget-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"featured-widget-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"restro-tile-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"restro-list-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"collection-widget-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"collection-widget-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"do-collection-list-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"do-collection-list-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"impression-modular-cart-item-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-modular-cart-item-ad\"\n      },{\n        \"event_type\": \"click\",\n        \"object_name\": \"stacked-widget-ad\"\n      },\n      {\n        \"event_type\": \"impression\",\n        \"object_name\": \"stacked-widget-ad\"\n      },\n      {\n        \"event_type\": \"click\",\n        \"object_name\": \"click-item-increment-ad\"\n      }\n    ],\n    \"drop_event_list\": [],\n    \"config_version\": 8000\n  }\n}\n", l.Companion.serializer());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.klytics.transformer.a aVar3 = in.swiggy.klytics.transformer.a.f84679a;
                return in.swiggy.klytics.singleton.a.f84652a;
            case 28:
                return d.f84684a;
            default:
                return in.swiggy.klytics.transformer.a.f84679a;
        }
    }
}
