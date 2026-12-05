package in.swiggy.android.feature.featureFlags.v2.constants;

import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.feature.featureFlags.v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f48726a = new b();
    public static final List b;

    static {
        ConfigType configType = ConfigType.WP;
        ConfigSource configSource = ConfigSource.LAUNCH;
        ConfigSource configSource2 = ConfigSource.PRE_LAUNCH;
        in.swiggy.android.feature.featureFlags.v2.model.a aVar = new in.swiggy.android.feature.featureFlags.v2.model.a("allow_bucketisation_for_bites", "true", configType, a0.j(configSource, configSource2));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar2 = new in.swiggy.android.feature.featureFlags.v2.model.a("enable_splash_revamp_dineout_v2", "true", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar3 = new in.swiggy.android.feature.featureFlags.v2.model.a("dineout_splash_config_v2", "{\"assetId\": \"\", \"assetType\": \"\", \"endDate\": 0, \"startDate\": 0, \"isEnabled\": true, \"screenHoldTime\": -1}", configType, z.c(configSource));
        ConfigType configType2 = ConfigType.XP;
        b = a0.j(aVar, aVar2, aVar3, new in.swiggy.android.feature.featureFlags.v2.model.a("xp_dineout_cart_webview_urls", "{\"table_reservation_cart\":\"https://payments.swiggy.com/?flow=dineoutcart&state=TABLE_RESERVATION_CART\",\"bill_payment_cart\":\"https://payments.swiggy.com/?flow=dineoutcart&state=BILL_PAYMENT_CART\",\"success_page\":\"https://payments.swiggy.com/dineout/success\"}", configType2, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("enable_exposing_do_direct_bridge", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("enable_hero_inline_headers", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("thin_strip_timeout", "-1", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("enable_grid_widget_lite_dineout", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("wp_dm_llm_curation_config", "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("dineout_dark_mode_xp_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType2, a0.j(configSource, configSource2)), new in.swiggy.android.feature.featureFlags.v2.model.a("android_enable_dark_image_asset_suffix", "true", configType, a0.j(configSource, configSource2)), new in.swiggy.android.feature.featureFlags.v2.model.a("dineout_new_to_city_welcome_lottie_enabled", "true", configType, a0.j(configSource, configSource2)), new in.swiggy.android.feature.featureFlags.v2.model.a("dineout_new_to_city_welcome_lottie_preload_timeout_ms", "1000", configType, a0.j(configSource, configSource2)));
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.b
    public final List a() {
        return b;
    }
}
