package in.swiggy.android.feature.featureFlags.v2.constants;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class h extends in.swiggy.android.feature.featureFlags.v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f48732a = new h();
    public static final List b;

    static {
        ConfigType configType = ConfigType.WP;
        ConfigSource configSource = ConfigSource.LAUNCH;
        b = a0.j(new in.swiggy.android.feature.featureFlags.v2.model.a("toing_refer_earn_new_badge_visibility", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_price_comparison_config", "{\"strip_flip_max_count\":0,\"tooltip_image_asset\":\"android/static-assets/images/toingTooltip.png\",\"tooltip_max_lifetime_shows\":2}", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("menu_lpg_wp_config", "{\"lottie_url\": \"https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/for-s23%20(1).lottie\",\"lottie_url_for_small_dimension\": \"https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/LPGLOTTIEF22.lottie\",\"duration\": 1,\"resetIdentifier\": \"default\",\"animation_duration_ms\": 5000,\"scroll_settle_delay_ms\": 300,\"crouton_delay_ms\": 700 }", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_referral_rive_config", "{\"minOSVersion\":0,\"blacklistedModels\":\"\",\"blacklistedManufactures\":\"\"}", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("v2_android_consumer_optional_update_for_toing", "1", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("v2_android_consumer_force_update_toing", "1", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("enable_new_app_update_popup_flow_for_toing", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("android_toing_referral_static_configs", "{\"refer_leading_icon\":\"Toing/Referral/Accountpage_refer.png\"}", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("android_toing_referral_rive_asset_timeout_config", ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_referral_rive_enable_v2", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("android_toing_referral_xml_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_referral_rive_enable_v3", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("scratch_card_config_v2_toing", "{\"overlayV1UnscratchedBackground\":\"Toing/toingscratchcard.png\",\n\"overlayV1BetterLuckNextTimeAsset\":\"scratch-cards-3p/temp_betterlucknexttime.png\",\n\"overlayV1FtueLottieURL\":\"https://media-assets.swiggy.com/TSv4/test/ftue_lottie_scratch_card_fix.lottie\",\n\"overlayV2UnscratchedBackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png\",\n\"overlayV2BackgroundAsset\":\"android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png\",\n\"overlayV2TiltConfig\":{\"isEnabled\":true,\"intensity\":15.0,\"sensitivity\":0.7,\"enableX\":true,\"enableY\":true,\"smoothing\":0.15,\"holographicColors\":[\"#4DFFFFFF\"],\"glareIntensity\":1.2,\"glareWidth\":1.0,\"angle\":135.0,\"speed\":0.4}}", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_edlp_ftue_anim_max_sessions", APIConstants.AUTH_OUTSIDE_PAYU, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_edlp_ftue_anim_cooldown_sessions", APIConstants.AUTH_OUTSIDE_PAYU, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_edlp_bottom_image_asset_id", "Toing/EDLP/EDLP_FTUE.svg", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_android_enable_my_vouchers", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_android_my_vouchers_deeplink", "toing://webviewV2?webview_url=https://webviews.swiggy.com/portal-static-page/voucher_management/", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_android_ik_url_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, a0.j(ConfigSource.PRE_LAUNCH, configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("toing_android_food_rating_app_rating", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)));
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.b
    public final List a() {
        return b;
    }
}
