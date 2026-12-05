package in.swiggy.android.apputils;

import android.content.Context;
import android.util.TypedValue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f30426a;
    public static List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedList f30427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedList f30428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedList f30429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedList f30430f;

    static {
        new HashMap();
        f30426a = x.class.getSimpleName();
        b = new ArrayList();
        f30427c = new LinkedList();
        f30428d = new LinkedList();
        f30429e = new LinkedList();
        new HashMap();
        new ArrayList();
        f30430f = new LinkedList();
    }

    public static HashMap a() {
        HashMap mapS = com.airbnb.lottie.compose.a.s("web_payment_interface", "true", "offer_page_deeplink", "swiggy://offers");
        mapS.put("ads_tag_new", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_gps_off_two_step_flow", "null");
        mapS.put("enable_half_card_single_click_to_proceed", "true");
        mapS.put("enable_post_order_address_icon", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("cart_webview_cache", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("iw_html_caching", "true");
        mapS.put("cart_reject_api_throttle", "0");
        mapS.put("cross_sell_variant", "1");
        mapS.put("menu_header", "menuHeaderWidget_UX4");
        mapS.put("show_more_details_tooltip", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        in.swiggy.android.tejas.network.retrofit.utils.d.Companion.getClass();
        mapS.putAll(p0.g(new Pair("consumer_android_preheat_optimisation_flags", String.valueOf(in.swiggy.android.tejas.network.retrofit.utils.d.XP_PREHEAT_FLAGS_DEFAULT.a())), new Pair("consumer_android_dns_optimisation_flags", String.valueOf(in.swiggy.android.tejas.network.retrofit.utils.d.XP_DNS_FLAGS_DEFAULT.a())), new Pair("consumer_android_cdn_optimisation_flags", String.valueOf(in.swiggy.android.tejas.network.retrofit.utils.d.XP_CDN_FLAGS_DEFAULT.a())), new Pair("consumer_android_lottie_on_okhttp_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("consumer_android_ipv4_priority_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("analytics_alternate_domain", "https://analytics.swiggy.com")));
        mapS.put("show_home_page_onboarding", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_menu_voice_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("big_image_item_details", "true");
        mapS.put("show_serviceability_timer", "true");
        mapS.put("Serviceability_timer_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("item_dish_rating", "unfilled");
        mapS.put("browsability_xp", "old_ui");
        mapS.put("ntr_description", "true");
        return mapS;
    }

    public static int b(Context context, int i2) {
        return Math.round(TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics()));
    }

    public static HashMap c() {
        HashMap mapS = com.airbnb.lottie.compose.a.s("v2_android_consumer_force_update", "1104", "v2_android_consumer_force_update_pop", "1");
        mapS.put("v2_android_consumer_optional_update", "1104");
        mapS.put("v2_android_consumer_optional_update_for_pop", "1");
        mapS.put("android_paytm_enabled_version_3", "true");
        mapS.put("android_mobikwik_enabled", "true");
        mapS.put("v2_android_consumer_force_update_instamart", "1104");
        mapS.put("v2_android_consumer_optional_update_for_instamart", "1104");
        new ForceUpdateSettings$Companion$getEmptySettings$type$1().getType();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g("", "", "", ""));
        String strD = kotlin.jvm.internal.m.t().d(arrayList);
        strD.getClass();
        mapS.put("v2_android_consumer_force_version_update_instamart", strD);
        mapS.put("android_phonepe_enabled", "true");
        mapS.put("android_lazy_pay_enabled", "true");
        mapS.put("operational_city_bounds", "");
        mapS.put("location_hint_listing", "true");
        mapS.put("android_show_menu_extra_charges", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_track_pip_enable_v2", "true");
        mapS.put("android_track_show_more_button_enable", "true");
        mapS.put("android_track_show_more_button_shown_count_limit", "5");
        mapS.put("android_gtm_enabled_v7", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("gtm_device_info_enabled", "true");
        mapS.put("android_swiggylytics", "true");
        mapS.put("android_places_api_unavailable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_newrelic_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("app_update_after_days_count", "30");
        mapS.put("app_update_view_threshold_count", "5");
        mapS.put("dash_force_clear_web", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("flag_show_unread_message_count", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_settings_api_call_time_limit_in_seconds", "1800");
        mapS.put("similar_rest_unique_count", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        mapS.put("menu_source_attribution_steps_count", String.valueOf(4));
        mapS.put("cart_source_attribution_steps_count", String.valueOf(4));
        mapS.put("android_cart_reorder_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        new ForceUpdateSettings$Companion$getEmptySettings$type$1().getType();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new g("", "", "", ""));
        String strD2 = kotlin.jvm.internal.m.t().d(arrayList2);
        strD2.getClass();
        mapS.put("v2_android_consumer_force_version_update", strD2);
        mapS.put("rate_app_after_days", "90");
        mapS.put("android_dismissible_rate_card_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        ArrayList arrayList3 = new ArrayList();
        new RandomUtils$2().getType();
        mapS.put("android_consumer_location_type_restrict", cVarT.d(arrayList3));
        mapS.put("android_track_national_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_playstore_uri", "android-app://com.android.vending");
        mapS.put("android_deferred_uris", "android-app://com.android.vending,android-app://in.swiggy.android,android-app://com.miui.global.packageinstaller,android-app://com.Slack,android-app://com.realme.securitycheck");
        mapS.put("android_intercept_web_links_v4", "true");
        mapS.put("android_intercept_mapped_web_links", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_web_download_enabled_v3", "true");
        mapS.put("enable_home_full_screen_fireworks_anim", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("home_screen_fireworks_anim_start_time_in_millis", String.valueOf(1584873000000L));
        mapS.put("home_screen_fireworks_anim_end_time_in_millis", String.valueOf(1584878400000L));
        mapS.put("android_custom_dns_resolution_enabled", "true");
        mapS.put("upi_vpa_payment_call_confirm_order_fallback_time", String.valueOf(5));
        mapS.put("explore_emoji_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("game_v2_enabled", "true");
        mapS.put("game_on_board_animation_shown_count_limit", "5");
        mapS.put("android_location_address_config_v2", "{\"outerRadius\":\"500\",\"innerRadius\":\"100\",\"activeAddress\":\"100\",\"recentAddress\":\"49\",\"cartAddressRadius\":\"500\"}");
        mapS.put("android_location_address_config_v3", "{\"innerRadius1\":100,\"innerRadius2\":300,\"outerRadius\":500}");
        mapS.put("android_covid_dialog_data", "");
        mapS.put("swiggy_account_super_expired_show", "true");
        mapS.put("android_quarantine_active", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_de_image_face_crop", "true");
        mapS.put("hyperverge_config", "{\n        \"hyperverge_analytics_enable\":\"false\",\n        \"hyperverge_api_connect_timeout\": 120,\n        \"hyperverge_api_read_timeout\":120,\n        \"hyperverge_api_write_timeout\":120\n    }");
        mapS.put("kyc_values", "");
        mapS.put("android_equitable_distance_threshold", "50000");
        mapS.put("android_home_v2_first_page_cache_force_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_home_page_v2_cache_ttl_in_sec", "60");
        mapS.put("home_v2_min_ttl_in_sec", "60");
        mapS.put("home_v2_max_ttl_in_sec", ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT);
        mapS.put("android_food_page_cache_ttl_in_sec", "60");
        mapS.put("android_instamart_page_cache_ttl_in_sec", "60");
        mapS.put("food_min_ttl_in_sec", "60");
        mapS.put("food_max_ttl_in_sec", ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT);
        mapS.put("search_debounce_regular", ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD);
        mapS.put("show_track_fxm_oos_popup", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("snapping_limit", "30");
        mapS.put("android_release_package_sign", "");
        mapS.put("android_rrn_dialog", "<span><b>Refund Reference Number (RRN)</b> is given to us by your bank, after confirming that they have received the refund amount from Swiggy. Your bank may take some time to credit this amount to your account. Please call your bank's call center, to understand why it is not showing in your account.<br> <br> If the bank is unable to find the RRN, please raise a 'chargeback dispute' against that transaction.</span>");
        mapS.put("android_refund_not_received_dialog_rrn_available", "<span>Refunds usually take a few working days to reflect in your account, depending on the processing speed of your bank/wallet. If you don’t see the money in your account, please connect with your bank/wallet, over customer support and give them the <b>Refund Reference number (RRN):</b> <font color = '#e46d47'>{0}</font> <br><br>If they still can’t find the RRN please raise a ‘chargeback dispute’ against this transaction.</span>");
        mapS.put("android_refund_not_received_dialog_rrn_unavailable", "<span>Refunds usually take a few working days to reflect in your bank account, depending on the processing speed of your bank/wallet. If you don’t see the money in your account, please connect with your bank/wallet, over customer support. <br><br>If they cannot find your transaction, please raise a ‘chargeback dispute’ against that transaction.</span>");
        mapS.put("android_refund_status_enabled", "true");
        mapS.put("android_dash_refund_status_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_refund_history_enabled", "true");
        mapS.put("android_refund_label_to", "To:");
        mapS.put("android_refund_label_expected", "Expected by:");
        mapS.put("android_release_package_sign", "");
        mapS.put("email_feedback_autofill", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_fingerprint_logging_enabled", "true");
        mapS.put("android_gps_location_sla", "60");
        mapS.put("in_app_review_home_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("in_app_review_home_delay", "5");
        mapS.put("cred_eligibility_threshold_in_minutes", String.valueOf(1440));
        mapS.put("enable_app_rating", "true");
        mapS.put("swiggy_pay_specific_cookie_clear_enable", "true");
        mapS.put("system_font_disable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("handle_received_error", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_secure_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_ux4_for_web_cart_payment", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_rbi_card_tokenization_info", "{\n    \"header\": \"As per RBI guidelines, Swiggy will no longer save your card details\",\n    \"description\": \"You can securely store it with the card provider.\",\n    \"points\": [\n      {\n        \"iconUrl\": \"PaymentLogos/ProtectLogos/Icon%201/protectCard_2x.png\",\n        \"title\": \"Protect your card from unauthorized use\"\n      },\n      {\n        \"iconUrl\": \"PaymentLogos/ProtectLogos/Icon%203/cardDetails_2x.png\",\n        \"title\": \"No need to enter your card details everytime\"\n      },\n      {\n        \"iconUrl\": \"PaymentLogos/ProtectLogos/Icon%202/swiggySecured_2x.png\",\n        \"title\": \"Securely activates only for Swiggy\"\n      }\n    ]\n} ");
        mapS.put("android_hide_edit_button_secure_card", "true");
        if (StringsKt.K("4.122.0", "_ext", false)) {
            mapS.put("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE");
        }
        mapS.put("add_new_card_name", "Secure New Card");
        mapS.put("cookies_remove_web_payment", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("cookies_remove_payment_account", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("location_gps_cta", "Fetching Accurate Location… ");
        mapS.put("use_eco_image_video_quality", "true");
        mapS.put("enable_chat_bubble_v6", "true");
        mapS.put("chat_bubble_polling", "30000");
        mapS.put("pre_search_new_ui_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("pre_search_query_length", "15");
        mapS.put("search_bar_placeholder_home", "Search for dishes, restaurants & groceries");
        mapS.put("search_bar_placeholder_food", "Search for dishes & restaurants");
        mapS.put("search_bar_placeholder_toing", "Search, Order, Repeat");
        mapS.put("gamification_city_configuration", "[{\"city_id\":1,\"city_name\":\"BANGALORE\"}]");
        mapS.put("clear_cache_on_missing_nav_widgets", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("de_vaccine_cta_base_url", "https://promos.swiggy.com/de-vaccinated-faqs/v4/index.html");
        mapS.put("android_new_card_url", "https://payments.swiggy.com/?state=ADD_NEW_CARD");
        mapS.put("android_edit_card_url", "https://payments.swiggy.com/?state=MANAGE_CARD");
        mapS.put("enable_dash_instamart", "true");
        mapS.put("enable_dash_stores", "true");
        mapS.put("enable_dash_genie_v2", "true");
        mapS.put("dash_store_link_list", "[\"listing\", \"menu\", \"collection\"]");
        mapS.put("should_run_clear_cache_periodic_worker", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("should_cancel_clear_cache_periodic_worker", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("clear_cache_periodic_worker_repeat_interval", "7");
        mapS.put("clear_cache_periodic_worker_repeat_interval_timeunit", "DAYS");
        mapS.put("go_to_cart_enabled", "true");
        mapS.put("should_fallback_to_listing", "true");
        mapS.put("accessibility_feature_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("accessibility_whitelisted_package_names", "talkback");
        mapS.put("enable_remote_lottie_mxn_widget", "true");
        mapS.put("android_new_relic_sampling", "");
        mapS.put("capping_config", "");
        mapS.put("menu_cross_sell_title_for_reorder", "Suggested pairings for");
        mapS.put("android_cache_config", "{\"new_experiment\":10,\"old_experiment\":90}");
        mapS.put("cache_experiment_enabled", "true");
        mapS.put("location_refresh_cta_primary_text", "New Location Detected!");
        mapS.put("location_refresh_cta_secondary_text", "You seem to have moved from your previous location. Tap to update location.");
        mapS.put("location_refresh_cta_positive_action_text", "Update Location");
        mapS.put("location_refresh_cta_negative_action_text", "Dismiss");
        mapS.put("gifting_personalization_deeplink", "swiggy://webviewV2?webview_url=https://www.swiggy.com/moments/personalization&flow_id=gifting");
        mapS.put("gifting_analytics_enabled", "true");
        mapS.put("reset_gifting_flow_on_collection_id", "");
        mapS.put("enable_cart_plugin_v2", "true");
        mapS.put("places_auto_complete_api_radius_in_metres", "15000");
        mapS.put("enable_fast_current_location_provider", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_connect_disconnect_for_location_updates", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_rg_places_autosuggest", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("gps_off_two_steps_cta_primary_text", "Location permission is off");
        mapS.put("gps_off_two_steps_cta_secondary_text", "Please grant us location permission for \n faster, more accurate deliveries");
        mapS.put("gps_off_two_steps_cta_positive_action_text", "Grant Location Permission");
        mapS.put("gps_off_two_steps_cta_negative_action_text", "Enter Location Manually");
        mapS.put("track_slow_de_marker_update", "3000");
        mapS.put("default_page_skeleton_info", "{\n  \"statusMessage\": \"done successfully\",\n  \"version\": \"UX_VERSION_UX4\"\n}");
        mapS.put("ofo_nudge_data", "{\"enabled_cities\":\"\",\"radius\":1000,\"half_card_max_count\":1,\"should_exclude_home_work\":true}");
        mapS.put("ofo_share_address_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("im_shell_ofo_share_address_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("rg_debounce_interval_in_milliseconds", "200");
        mapS.put("show_swiggy_one_benefits_filter_v3", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("show_swiggy_one_benefits_filter_v4", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("search_supported_types", "SWIGGY_FOOD, HEALTH_HUB, GENIE, INSTAMART, SCOOTSY");
        mapS.put("instamart_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("instamart_error_cart_volume_exceeded", "With this item, the cart size will exceed what the delivery partner can safely carry on a bike.");
        mapS.put("instamart_cart_error_cart_quantity_exceeded", "With this item, your cart weight will exceed %s kg, which is the maximum weight our delivery partner can safely carry.");
        mapS.put("instamart_cart_error_cart_quantity_exceeded_one", "To ensure safe delivery, maximum of %d item can be added per order.");
        mapS.put("instamart_cart_error_cart_quantity_exceeded_other", "To ensure safe delivery, maximum of %d items can be added per order.");
        mapS.put("instamart_cart_error_item_quantity_exceeded_one", "Only %d quantity of this item can be added per order.");
        mapS.put("instamart_cart_error_item_quantity_exceeded_other", "Only %d quantities of this item can be added per order.");
        mapS.put("instamart_store_image", "InstamartAssets/IM_Global_Search_Cart_Icon.png");
        mapS.put("dash_timeline_polling_interval_in_seconds", "15");
        mapS.put("engagement_api_retry_count", "1");
        mapS.put("dbb_popup_show_delay_in_millis", ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM);
        mapS.put("address_share_account_page_card_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("address_share_info_card_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("address_share_info_card_title", "NOW, SHARE ADDRESSES WITH A TAP!");
        mapS.put("address_share_info_card_additional_info", "Available on orders from restaurants. More coming soon.");
        mapS.put("address_share_info_card_additional_info_visibility", "true");
        mapS.put("address_share_info_card_line_1", "{Send exact address details} to anyone using smart links");
        mapS.put("address_share_info_card_line_2", "{Add receiver’s phone number} while saving the address and forget delivery hassles");
        mapS.put("image_decoding_rgb_565_enabled", "true");
        mapS.put("es_awarness_comms_splash_config", "{\"textInfo\":{\"text\":{\"title\":\"Even more restaurants to choose from, anywhere upto 10 km!\",\"titleColor\":\"#3E4152\",\"subtitleColor\":\"#3E4152\"},\"action\":{\"link\":\"deeplink\",\"text\":\"Order Now\",\"type\":\"deeplink\",\"metaInfo\":{\"ctaBgColor\":\"#000000\",\"ctaTextColor\":\"#FFFFFF\"}}},\"screenHoldTime\":0,\"maxViews\":3}");
        mapS.put("es_awarness_comms_splash_city_config", "{}");
        mapS.put("external_apps_list", "[\"com.application.zomato\"]");
        mapS.put("next_query_view_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("image_preload_config_data", "{}");
        mapS.put("android_video_audio_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("show_skip_in_onboarding_flow", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_addon_fix_on_cart", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("ignore_crash_packages", "com.excelliance.multiaccounts");
        mapS.put("send_attribution_event_via_swiggylytics", "true");
        mapS.put("android_reverification_options_list", "[\"otp_via_sms\",\"verify_via_call\"]");
        mapS.put("payment_config", "{\n        \"credEnabled\":false,\n        \"cardEnabled\": false,\n        \"netBankingEnabled\":false,\n        \"nativeUpiEnabled\":false,\n        \"inAppUpiEnabled\":false\n    }");
        mapS.put("enable_voice_directions_feature_wp", "true");
        mapS.put("show_voice_directions_track_tooltip", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("new_ma_voice_directions_icon_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("now_on_one_lottie_url", "https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json");
        mapS.put("now_on_one_lottie_url", "https://media-assets.swiggy.com/swiggy/raw/upload/InstamartAssets/Swiggy%20One/One_animation_badge.json");
        mapS.put("android_enable_video_header_changes", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("vertical_offset_kill_switch", "true");
        mapS.put("enable_theme_drop_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_explicit_signals", "{\"hiddenCard\":{\"title\":\"We have hidden {{RX}}\",\"subtitle\":\"You can unhide it from your Account section. Tell us more about your decision and help us recommend you better\"},\"feedbackReceived\":{\"title\":\"Feedback Received\",\"subtitle\":\"Thank you! This will help us personalise your recommendations better!\"},\"tooltipInfo\":{\"duration\":4,\"frequency\":3,\"title\":\"Tap to see more options for this restaurant\"}}");
        mapS.put("android_in_session_smlt", "{\"collectionId\":\"82976\",\"tooltipText\":\"You can now discover similar\\nrestaurants easily\"}");
        mapS.put("enable_fav_collection", "true");
        mapS.put("enable_frequency_capping", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("view_compat_loop_count", "200");
        mapS.put("show_address_in_compose_v2", "true");
        mapS.put("enable_homepage_api_use_on_maps", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("web_cart_url", "");
        mapS.put("web_payment_url", "");
        mapS.put("android_swiggy_money_new_stack_url", "https://webviews.swiggy.com/swiggy-money/ledger/index.html");
        mapS.put("enable_food_prefetch_new", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_food_prefetch_kill_switch", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("should_clear_homepage_cache", "true");
        mapS.put("disabled_image_id", "disabled_restaurant_default_image_quvpkf.svg");
        mapS.put("send_events_manually_enabled", "true");
        mapS.put("send_events_manually_screens", "explore,landing-page-SWIGGY_ONE_NEVER,landing-page-SWIGGY_ONE_EXPIRED");
        mapS.put("payment_card_manage_text", "MANAGE");
        mapS.put("use_lp_directions_dash_android", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_juspay_init_while_oncreate", "true");
        mapS.put("request_event_tracking_enabled", "true");
        mapS.put("log_request_event_threshold", "5000");
        mapS.put("log_request_metadata_threshold", "2000");
        mapS.put("enable_handpicked_android_v2", "true");
        mapS.put("disable_handpicked_area", "true");
        mapS.put("enable_instamax_android", "true");
        mapS.put("enable_show_all_outlets", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("show_address_accuracy_warning_on_manage_address", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("enable_outlet_selector_v2", "true");
        mapS.put("android_enable_custom_intent_chooser_bottomsheet", "true");
        mapS.put("voice_directions_tooltip_label", "You can now add\nvoice instructions");
        mapS.put("item_ratings", "true");
        mapS.put("ftue_configuration", "");
        mapS.put("item_details_message", "More Details");
        mapS.put("newrelic_xp_logger", "");
        mapS.put("android_enable_aod_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("faster_outlet_card_wrap_title", "Same Restaurant, Another Outlet");
        mapS.put("faster_outlet_serviceable_btn_label", "Switch to faster outlet now");
        mapS.put("faster_outlet_unserviceable_btn_label", "Switch to this outlet now");
        mapS.put("voice_search_suggestion_list", "Pizza,Domino's,Biryani");
        mapS.put("menu_voice_search_suggestion_list", "");
        mapS.put("cache_cross_sell_image", "true");
        mapS.putAll(a());
        mapS.putAll(p0.g(new Pair("asset_precache_worker_payload_super_app", APIConstants.AUTHENTICATION_INFO_VALUE), new Pair("asset_precache_worker_payload_snacc_app", APIConstants.AUTHENTICATION_INFO_VALUE), new Pair("asset_precache_worker_payload_dineout_app", APIConstants.AUTHENTICATION_INFO_VALUE), new Pair("asset_precache_worker_payload_instamart_app", APIConstants.AUTHENTICATION_INFO_VALUE), new Pair("asset_precache_worker_payload_toing_app", APIConstants.AUTHENTICATION_INFO_VALUE), new Pair("asset_precache_worker_interval_seconds", "86400"), new Pair("asset_precache_should_run_worker", "true"), new Pair("asset_precache_should_stop_worker", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("asset_precache_worker_start_delay_seconds", "20")));
        mapS.putAll(p0.g(new Pair("network_pre_heat_worker_interval_seconds", "43200"), new Pair("network_pre_heat_should_run_worker", "true"), new Pair("network_pre_heat_should_stop_worker", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("network_pre_heat_worker_start_delay_seconds", ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD)));
        mapS.putAll(p0.g(new Pair("android_listing_cache_expiry_default_time_in_seconds", "240"), new Pair("bites_listing_cache_expiry_default_time_in_seconds", "240")));
        in.swiggy.android.tejas.network.retrofit.utils.d.Companion.getClass();
        mapS.putAll(p0.g(new Pair("network_ping_interval_in_seconds", "0"), new Pair("dns_resolver_priority_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("connect_priority_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("parallel_dns_enabled", "true"), new Pair("parallel_dns_system_timeout", "2000"), new Pair("launch_preheat_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("okhttp_lottie_dns_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("should_log_lottie_load_success", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("global_dns_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("ipv4_priority_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("ipv4_alternate_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("cdn_cf_disc_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("cdn_akamai_disc_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("cdn_akamai_2_disc_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("cdn_akamai_3_disc_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("monitor_lottie_on_okhttp_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("monitor_ipv4_priority_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("cronet_enabled_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("enable_brotli_asset_aggregator", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair("analytics_alternate_domain_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        mapS.put("ofo_bottom_sheet_info_text_3_visibility", "true");
        mapS.put("home_page_redirection", "true");
        mapS.put("descriptive_shimmer_data", "");
        mapS.put("android_page_load_external_widget_popup_enabled", "true");
        mapS.put("android_external_widget_video_config", "{\"show_progress_bar\":false,\"is_video_muted\": false,\"show_mute_button\": false}");
        mapS.put("review_summary_visibility", "true");
        mapS.put("append_collection_list", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("disable_screen_capturing_at_payment_screen", "true");
        mapS.put("swiggy_domain_check_on_swiggy_pay_enabled", "true");
        mapS.put("android_web_resource_download_retry", "0");
        mapS.put("android_web_resource_download_delay_in_seconds", "0");
        mapS.put("android_enable_webview_refresh_handling", "true");
        mapS.put("android_enable_webiew_refresh_upi_intent", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_webiew_refresh_upi_collect", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_webiew_refresh_juspay", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_webiew_refresh_juspay_nb", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_webiew_refresh_amazon_pay", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_webview_refresh_handling_lynx_activity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_swiggy_money_new_stack_base_url", "https://webviews.swiggy.com/swiggy-money/");
        mapS.put("android_swiggy_money_new_stack_mapping_config", "{\n        \"mappings\":[{\n         \"old_config\":\"swiggy-money/add-money\",\n          \"new_config\":\"payments/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/add-voucher\",\n          \"new_config\":\"voucher/index.html\"\n        },{\n            \"old_config\":\"swiggy-money\",\n            \"new_config\":\"ledger/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/kyc\",\n          \"new_config\":\"ledger/index.html\"\n        }\n       ]\n    }");
        mapS.put("chat_auto_pay_endpoint", "/help/conversations?issueType=order&title=I%20have%20payment%20and%20bill%20related%20queries%20for%20this%20order&isBackupNode=false&isLeaf=false&platform=swiggy-android");
        mapS.put("lazy_metrics_enable", "true");
        mapS.put("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}");
        mapS.put("android_enable_abuse_breach_feature", "true");
        mapS.put("dineout_floating_button_scroll_percentage", "0");
        mapS.put("android_handle_keyboard_state_for_urls", "");
        mapS.put("private_brands_restaurant_ids", "");
        mapS.put("show_home_page_onboarding", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_menu_rating_info_enable", "true");
        mapS.put("android_menu_rating_info_text", "Ratings are verified and based on recent orders, to ensure you receive accurate feedback.");
        mapS.put("", "Some items from this customisation are unavailable at the moment");
        mapS.put("android_enable_cpv_impression_logic", "true");
        mapS.put("android_third_party_coupons_deeplink", "swiggy://webviewV2?payment_plugin=true&pushScreen=true&webview_url=https://webviews.swiggy.com/swiggy-one-subscription/home/");
        mapS.put("menu_closing_warning_time", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        mapS.put("android_third_party_coupons_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_tabbed_resaturant_view", "true");
        mapS.put("android_enable_tabbed_resaturant_view", "true");
        mapS.put("cbcc_splash_image_id", "v1687430717/HIP%20STREET/Entry_Screen_Lottie_WO_BG.png");
        mapS.put("should_log_events_for_splash_cbcc", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("should_log_events_for_splash_cbcc", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_v4_profile_api", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("progressive_banner_config", "{\"enableFilterTriggerCount\":2,\"disableFilterTriggerCount\":2,\"inProgressState\":{\"title\":\"You’ve completed %d% already!\",\"subtitle\":\"Only %d more questions to get better suggestions\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/b7d3fa38-6732-47a2-b7c9-30bc490137cf_in progress.png\"},\"endState\":{\"title\":\"You’ve got quite a taste 👌\",\"subtitle\":\"We’re working to bring\nbetter recommendations\nto you soon!\",\"iconId\":\"MERCHANDISING_BANNERS/IMAGES/MERCH/2023/11/27/275ce722-79e0-41df-8b0b-5ab762ba497a_start.png\"},\"loaderLottieUrl\":\"https://media-assets.swiggy.com/swiggy/image/upload/loader_optimized.json\",\"loaderBgColor\":\"#1B222E\",\"loaderText\":\"Finding the right questions to get to know you better:)\"}");
        mapS.put("enable_im_full_screen_animation", "\"{\\\"lottie_url\\\":\\\"\\\",\\\"start_time\\\":1733374073474,\\\"end_time\\\":1733374073474,\\\"max_count\\\":0}\"");
        mapS.put("im_shopping_list_icon_id", "");
        mapS.put("android_lock_free_feature_flags_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("loyalty_lottie_animation_window", "7");
        return mapS;
    }

    public static HashMap d() {
        HashMap mapS = com.airbnb.lottie.compose.a.s("dash_timeline_polling_interval_in_seconds", "15", "nux_screen_data", "{\"video_url\":\"https://media-assets.swiggy.com/swiggy/video/upload/v1685089112/Footage_Final_Shorter_xskkev.mp4\",\"video_id\":\"Footage_Final_Shorter_xskkev.mp4\",\"android_video_downscale_manufactures_enable\":\"oppo,vivo\",\"android_decoder_fallback_enable\":\"false\",\"video_sections\":[{\"start\":0,\"title\":\"Food\",\"subtitle\":\"Order from top restaurants\"},{\"start\":3,\"title\":\"Instamart\",\"subtitle\":\"Get groceries in 15-30 mins\"},{\"start\":8,\"title\":\"Dineout \",\"subtitle\":\"Up to 40% off on dining bills\"}]}");
        mapS.put("whatsapp_default_otp_v2", "variant1");
        mapS.put("android_whatsapp_default_otp_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("ofo_share_address_on_search_loc_enabled", "true");
        mapS.put("integrity_decrypt_key", "");
        mapS.put("integrity_verify_key", "");
        mapS.put("android_fingerprint_logging_enabled", "true");
        mapS.put("use_eco_image_video_quality", "true");
        mapS.put("show_home_page_onboarding", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("android_enable_abuse_breach_feature", "true");
        mapS.put("abuse_breach_strings_map", "{  \"title\": \"Uh oh, login limit exceeded!\",\n  \"subtitle\": \"Swiggy One can be used only on <b>%s device</b> at a time. To continue enjoying your benefits, logout from additional devices.\",\n  \"primary_cta_text\": \"Manage devices\",\n  \"secondary_cta_text\": \"Logout from this device\",\n  \"policy_link\": \"https://www.swiggy.com/terms-and-conditions\"\n}");
        mapS.put("android_deferred_uris", "android-app://com.android.vending,android-app://in.swiggy.android,android-app://com.miui.global.packageinstaller,android-app://com.Slack,android-app://com.realme.securitycheck");
        mapS.put("android_reverification_options_list", "[\"otp_via_sms\",\"verify_via_call\"]");
        mapS.put("migration_to_imagekit_flag", "true");
        mapS.put("media_platform_hit_miss_header", "X-Cache");
        mapS.put("ux4_media_platform_v2", "imagekit");
        mapS.put("onboard_landing_screen", "{\"landingPageNUDU_android\":{\"title\":\"A welcome gift just for you\",\"subtitle\":\"Login or signup to get your gift\",\"mobileTitle\":\"Mobile Number\",\"mobilePlaceholder\":\"Enter Mobile Number\",\"cta\":\"Continue\",\"skipCTA\":\"Skip for now\",\"isSkipVisible\":true}}");
        mapS.put("migration_to_ozone_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("ozone_relative_sequence_logging_flag", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapS.put("ozone_retry_count_flag", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        mapS.put("access_token_threshold_time", "86400");
        mapS.put("newrelic_xp_logger", "");
        mapS.put("android_lock_free_feature_flags_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        return mapS;
    }

    public static String e(Long l2) {
        String strValueOf;
        String strValueOf2;
        try {
            String[] strArr = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
            Date date = new Date(l2.longValue() * 1000);
            new SimpleDateFormat("dd/MM/yyyy HH:MM:ss").setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
            int month = date.getMonth();
            int date2 = date.getDate();
            int hours = date.getHours();
            int minutes = date.getMinutes();
            if (hours >= 13) {
                int i2 = hours - 12;
                if (i2 < 10) {
                    strValueOf = "" + i2;
                } else {
                    strValueOf = String.valueOf(i2);
                }
            } else if (hours < 10) {
                strValueOf = "" + hours;
            } else {
                strValueOf = String.valueOf(hours);
            }
            if (minutes < 10) {
                strValueOf2 = "0" + minutes;
            } else {
                strValueOf2 = String.valueOf(minutes);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strValueOf);
            sb.append(":");
            sb.append(strValueOf2);
            sb.append(hours < 12 ? " AM" : " PM");
            return strArr[month] + " " + date2 + ", " + sb.toString();
        } catch (NumberFormatException e2) {
            in.swiggy.android.commons.utils.w.l(f30426a, e2);
            return "";
        }
    }
}
