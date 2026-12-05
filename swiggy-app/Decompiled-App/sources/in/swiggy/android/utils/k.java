package in.swiggy.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.layout.b3;
import androidx.core.view.x0;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.perfkit.perfprofiling.network.NetworkAvailability;
import in.swiggy.android.perfkit.perfprofiling.network.NetworkProfile;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.config.DeviceQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f68038a = 0;

    public static void a(SharedPreferences sharedPreferences, in.swiggy.android.tejas.oldapi.network.responses.v vVar) {
        Map<String, String> map;
        sharedPreferences.getClass();
        if (vVar == null || com.bumptech.glide.d.a0(vVar.version) || (map = vVar.values) == null || map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("swiggy_stringsVersion", vVar.version);
        Map<String, String> map2 = vVar.values;
        map2.getClass();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            if (entry.getKey().length() > 0) {
                editorEdit.putString(entry.getKey(), entry.getValue());
            }
        }
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void b(SharedPreferences sharedPreferences, Map map) {
        sharedPreferences.getClass();
        if (map == null || map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            switch (str.hashCode()) {
                case -1983155539:
                    if (str.equals("android_survey_question_number")) {
                        try {
                            int i2 = Integer.parseInt((String) entry.getValue());
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putInt("assured_longdistance_onboarding_count", i2);
                            editorEdit2.putInt("assured_longdistance_onboarding_count", i2);
                            editorEdit2.putInt("assured_longdistance_onboarding_count", i2);
                            editorEdit2.putInt("assured_longdistance_onboarding_count", i2);
                            editorEdit2.apply();
                        } catch (Throwable th) {
                            in.swiggy.android.commons.utils.w.l("k", th);
                        }
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case -1842265176:
                    if (str.equals("v2_android_saved_results_not_found_character_limit")) {
                        int i3 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                        editorEdit3.putInt("assured_longdistance_onboarding_count", i3);
                        editorEdit3.putInt("assured_longdistance_onboarding_count", i3);
                        editorEdit3.putInt("assured_longdistance_onboarding_count", i3);
                        editorEdit3.putInt("assured_longdistance_onboarding_count", i3);
                        editorEdit3.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case -664718946:
                    if (str.equals("offer_icon_tag_shown_count_max")) {
                        int i4 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                        editorEdit4.putInt("assured_longdistance_onboarding_count", i4);
                        editorEdit4.putInt("assured_longdistance_onboarding_count", i4);
                        editorEdit4.putInt("assured_longdistance_onboarding_count", i4);
                        editorEdit4.putInt("assured_longdistance_onboarding_count", i4);
                        editorEdit4.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 468729364:
                    if (str.equals("v2_android_saved_results_found_character_limit")) {
                        int i5 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                        editorEdit5.putInt("assured_longdistance_onboarding_count", i5);
                        editorEdit5.putInt("assured_longdistance_onboarding_count", i5);
                        editorEdit5.putInt("assured_longdistance_onboarding_count", i5);
                        editorEdit5.putInt("assured_longdistance_onboarding_count", i5);
                        editorEdit5.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 503093691:
                    if (str.equals("android_sync_user_profile_interval")) {
                        try {
                            sharedPreferences.edit().putLong((String) entry.getKey(), Long.parseLong((String) entry.getValue())).apply();
                        } catch (Throwable th2) {
                            in.swiggy.android.commons.utils.w.l("k", th2);
                        }
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 591835383:
                    if (str.equals("android_sync_net_banking_list_interval")) {
                        sharedPreferences.edit().putLong((String) entry.getKey(), Long.parseLong((String) entry.getValue())).apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 625186615:
                    if (str.equals("assured_longdistance_onboarding_count")) {
                        int i6 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit6 = sharedPreferences.edit();
                        editorEdit6.putInt("assured_longdistance_onboarding_count", i6);
                        editorEdit6.putInt("assured_longdistance_onboarding_count", i6);
                        editorEdit6.putInt("assured_longdistance_onboarding_count", i6);
                        editorEdit6.putInt("assured_longdistance_onboarding_count", i6);
                        editorEdit6.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 901767309:
                    if (str.equals("android_sync_settings_interval")) {
                        sharedPreferences.edit().putLong((String) entry.getKey(), Long.parseLong((String) entry.getValue())).apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 926644976:
                    if (str.equals("android_secondary_text_debounce_int")) {
                        int i7 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
                        editorEdit7.putInt("assured_longdistance_onboarding_count", i7);
                        editorEdit7.putInt("assured_longdistance_onboarding_count", i7);
                        editorEdit7.putInt("assured_longdistance_onboarding_count", i7);
                        editorEdit7.putInt("assured_longdistance_onboarding_count", i7);
                        editorEdit7.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 1112430980:
                    if (str.equals("android_sync_messages_interval")) {
                        sharedPreferences.edit().putLong((String) entry.getKey(), Long.parseLong((String) entry.getValue())).apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                case 1956451064:
                    if (str.equals("account_icon_tag_shown_count_v2_max")) {
                        int i8 = Integer.parseInt((String) entry.getValue());
                        SharedPreferences.Editor editorEdit8 = sharedPreferences.edit();
                        editorEdit8.putInt("assured_longdistance_onboarding_count", i8);
                        editorEdit8.putInt("assured_longdistance_onboarding_count", i8);
                        editorEdit8.putInt("assured_longdistance_onboarding_count", i8);
                        editorEdit8.putInt("assured_longdistance_onboarding_count", i8);
                        editorEdit8.apply();
                    } else {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    break;
                default:
                    editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    break;
            }
        }
        editorEdit.apply();
    }

    public static final boolean c(String str) {
        str.getClass();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                return false;
            }
        }
        return true;
    }

    public static final float d(float f2, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        return ((in.swiggy.android.commons.utils.contextservice.b) cVar).t() * f2;
    }

    public static final float e(int i2, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        return d(i2, cVar);
    }

    public static final int f(int i2) {
        return (int) (i2 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static LinkedHashMap g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("android_paytm_enabled_version_3", "true");
        linkedHashMap.put("android_lazy_pay_enabled", "true");
        linkedHashMap.put("v2_android_consumer_force_update", "1104");
        linkedHashMap.put("v2_android_consumer_force_update_pop", "1");
        linkedHashMap.put("v2_android_consumer_optional_update", "1104");
        linkedHashMap.put("v2_android_consumer_optional_update_for_pop", "1");
        linkedHashMap.put("android_consumer_track_order_poll", "30000");
        linkedHashMap.put("android_consumer_track_cancel_order_poll", "3000");
        linkedHashMap.put("android_consumer_track_order_picked_up_poll", "15000");
        linkedHashMap.put("android_mobikwik_enabled", "true");
        linkedHashMap.put("v2_android_saved_results_found_character_limit", APIConstants.TXN_S2S_FLOW_VALUE);
        linkedHashMap.put("v2_android_saved_results_not_found_character_limit", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        linkedHashMap.put("android_appsflyer_enabled", "true");
        linkedHashMap.put("operational_city_bounds", "");
        linkedHashMap.put("offer_icon_tag_shown_count_max", "10");
        linkedHashMap.put("v2_android_consumer_force_update_instamart", "1104");
        linkedHashMap.put("v2_android_consumer_optional_update_for_instamart", "1104");
        linkedHashMap.put("android_show_nps_new", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_nps_min_number_order", "5");
        linkedHashMap.put("android_survey_question_number", "1");
        linkedHashMap.put("android_survey_text_header", "");
        linkedHashMap.put("android_survey_text_description", "");
        linkedHashMap.put("android_cta_text", "");
        linkedHashMap.put("android_cta_hyperlink", "");
        linkedHashMap.put("android_amazonpay_enabled", "true");
        linkedHashMap.put("android_phonepe_enabled", "true");
        linkedHashMap.put("payment_loader_backpress_timer", "15000");
        linkedHashMap.put("de_image_cloudinary_path", "de-images/");
        linkedHashMap.put("android_poor_connection_trigger_barrier", "5");
        linkedHashMap.put("dash_force_clear_web", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("swiggy_track_order_de_and_customer_distance", "30000");
        linkedHashMap.put("android_monkey_user_detection_toggle", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_gps_last_known_location_time_threshold_in_min", "10");
        linkedHashMap.put("android_gps_last_known_location_time_threshold_in_min_v2", "10");
        linkedHashMap.put("gps_timeout_in_seconds_v2", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
        linkedHashMap.put("android_gps_retry_count_threshold_v2", "1");
        linkedHashMap.put("max_amount_for_no_cvv", "2000");
        linkedHashMap.put("swiggy_go_name", "Go");
        linkedHashMap.put("swiggy_downloaded_max_image_size", "1048576");
        linkedHashMap.put("payment_wallet_icon", "{\"amazon_pay_icon\":\"v1588992010/Amazon_Pay_Logos/Pay/logo_pay-primary-fullcolor-positive\",\"freecharge_icon\":\"freecharge_ya2xfq\",\"mobikwik_icon\":\"mobikwik_d5xhj5\",\"paytm_icon\":\"payments/paytm_payment_bank.jpg\",\"phonepe_icon\":\"phonepe_icon_aca9jf\",\"lazypay_icon\":\"LP-Logo_yeciem\",\"paytm_postpaid_icon\":\"payments/paylater/paytm_postpaid.png\",\"simpl_icon\":\"payments/paylater/simpl_logo.png\",\"mmt_wallet_icon\":\"android/static-assets/icons/payments/corporate/mmt_logo.png\"}");
        linkedHashMap.put("payment_wallet_icon_ux4", "\n        {\n        \"amazon_pay_icon\":\"PaymentLogos/paymentIcons/wallets/amazonpay\",\n        \"mobikwik_icon\":\"PaymentLogos/paymentIcons/wallets/mobikwik\",\n        \"paytm_icon\":\"PaymentLogos/paymentIcons/wallets/paytm\",\n        \"phonepe_icon\":\"PaymentLogos/paymentIcons/wallets/phonepe\",\n        \"paytm_postpaid_icon\":\"payments/paylater/paytm_postpaid.png\",\n        \"simpl_icon\":\"payments/paylater/simpl_logo.png\",\n        \"mmt_wallet_icon\":\"android/static-assets/icons/payments/corporate/mmt_logo.png\"\n        }\n        ");
        linkedHashMap.put("android_enable_juspay_sdk", "true");
        linkedHashMap.put("android_enable_amazon_sdk", "true");
        linkedHashMap.put("start_expiry_time_slot", "3600");
        linkedHashMap.put("remove_coupon_message", "You will miss out on the offer if you remove the <COUPON> coupon.");
        linkedHashMap.put("twitter_activities", "com.twitter.composer.ComposerActivity");
        linkedHashMap.put("android_story_flow_enabled", "true");
        linkedHashMap.put("de_image_prefix", "https://de-docs.s3.amazonaws.com/photographs/");
        linkedHashMap.put("de_image_prefix_v2", "https://de-docs.s3.amazonaws.com/de-images/");
        linkedHashMap.put("de_cloudinary_folder", "delivery_media/");
        linkedHashMap.put("de_cloudinary_folder_v2", "de-images/");
        linkedHashMap.put("storage_email_dao", "{\"emailIds\": [\"\"], \"subject\": \"Storage logs for \", \"body\": \"Hi ,\\nP.F.A user storage logs\"}");
        linkedHashMap.put("android_instamart_loader_text", "Loading items from\nthe nearest Instamart store...");
        linkedHashMap.put("android_instamart_loader_text_delay", APIConstants.AUTH_OUTSIDE_PAYU);
        linkedHashMap.put("web_custom_lookup_enabled_v2", "true");
        linkedHashMap.put("min_battery_percentage", "10");
        linkedHashMap.put("track_rain_lottie_anim_repeat_count", "5");
        linkedHashMap.put("enable_track_delivery_instructions", "true");
        linkedHashMap.put("enable_track_force_refresh", "true");
        linkedHashMap.put("ofo_share_address_on_search_loc_enabled", "true");
        linkedHashMap.put("android_q_food_sla_time_enable", "{\"restaurantIds\": [],\n\"slaString\": \"\"}");
        linkedHashMap.put("android_video_downscale_manufactures_enable", "");
        linkedHashMap.put("android_communication_channels", "whatsapp,sms");
        linkedHashMap.put("android_new_nudge_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_rdc_overlay_v2_enable", "true");
        linkedHashMap.put("account_referral_ux4", "{\"enable_referral_flow\": false, \"account_entry_point_title\": {\"text\": \"Refer & Earn Program  \", \"subtext\": \"Refer a friend & earn upto ₹500 cashback on Swiggy\"},\"account_entry_point_subtitle\": {\"text\": \"Did you know?\", \"subtext\": \"You get ₹50 every time your friend places their first order \"}}");
        linkedHashMap.put("android_dynamic_referral_banner_enable", "true");
        linkedHashMap.put("android_interceptor_force_logout_enable", "true");
        linkedHashMap.put("android_enable_display_metrics_logging", "true");
        linkedHashMap.put("pp_auto_veg_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_enable_cross_faded_images", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_enable_network_pre_cache_worker", "true");
        linkedHashMap.put("group_order_config_v2", "{\"config\":{\"poll_interval\":10000,\"success_auto_dismiss\":2000,\"debounce_interval\":1500,\"toast_duration\":5000,\"intermediate_cart_home_deeplink\":\"swiggy://webviewV2?isFromBottomBar=true&webview_url=https://payments.swiggy.com/?state=SHARED_CART&group_cart_id=<group_cart_id>\",\"intermediate_cart_menu_deeplink\":\"swiggy://webviewV2?isFromBottomBar=false&webview_url=https://payments.swiggy.com/?state=SHARED_CART&group_cart_id=<group_cart_id>\",\"sharable_link_pretext\":\"Hello,\\nPlease join me in placing this group order together!\"},\"home_crouton\":{\"crouton_title\":\"Group Order:\",\"checkout_title\":\"Review Order\",\"view_full_menu\":\"View Full Menu\",\"order_placed_title_prefix\":\"Group Order\",\"order_placed_title\":\"placed\",\"order_placed_subtitle\":\"Sit back and relax. The party is on the way!\"},\"menu_header\":{\"ftue_capping\":0,\"ftue_banner\":\"group_order/group_order_pmm_menu.png\"},\"menu_crouton\":{\"subtitle\":\"Added by me\",\"cta_title\":\"View group cart\",\"item_count\":\"<item_count> Items\",\"item_count_default\":\"0 Items\"},\"create_group_half_card\":{\"ftue_capping\":3,\"loading_title\":\"Loading QR code for guests to join\",\"ftue_screen\":{\"title\":\"Team up and order\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"subtitle\":\"Invite Everyone.\\nBuild cart together.\\nReview & place single order\",\"primary_cta\":\"Show QR Code\",\"secondary_cta\":\"Share a Link\"},\"qr_screen\":{\"title\":\"Let’s get your party started!\",\"subtitle\":\"Share this QR with others to start group order\",\"primary_cta\":\"Start ordering!\",\"secondary_cta\":\"Share a link instead\"}},\"join_group_half_card\":{\"success_title\":\"You've successfully joined <first_name>'s group order\",\"loading_title\":\"Joining group order\",\"title\":\"<first_name> is inviting you to join the party!\",\"subtitle\":\"Join the group order and add your favourites.\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"primary_cta\":\"Proceed To Join Group\",\"secondary_cta\":\"Not now\"},\"leave_group_half_card\":{\"success_title\":\"You've successfully left <first_name>'s group order\",\"loading_title\":\"Exiting group cart\",\"title\":\"Sad to see you go!\",\"subtitle\":\"Are you sure you want to leave <first_name>’s group?\",\"primary_cta\":\"Leave Group\",\"secondary_cta\":\"Go Back\"},\"delete_group_half_card\":{\"success_title\":\"You've successfully deleted your group order\",\"loading_title\":\"Deleting group cart\",\"title\":\"Change of plans?\",\"subtitle\":\"Are you sure you want to end the group?\",\"primary_cta\":\"End Group order\",\"secondary_cta\":\"Continue Group Order\"},\"toast\":{\"generic_error\":\"Something went wrong, please retry\",\"cart_lock\":\"Cart locked! Host is placing the order :)\",\"items_reverted_error\":\"Restaurant may have removed a few items you added recently\"},\"loaders\":{\"generic_title\":\"<first_name>’s Group Order\"},\"errors\":{\"generic_title\":\"<first_name>’s Group Order\",\"generic_error\":\"Something went wrong, please try again later\",\"login_error\":\"Please login to interact with group cart\",\"retry\":\"Try again\",\"dismiss\":\"Got it\"},\"cart_nudge\":{\"title\":\"Create your group order\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"subtitle\":\"Ordering with friends? Let them add their choices!\",\"primary_cta\":\"Invite Friends to Order\",\"nudge_frequency\":5}}");
        linkedHashMap.put("native_imstamart_separate_xp", "true");
        linkedHashMap.put("popup_video_loading_timeout", "4000");
        linkedHashMap.put("video_auto_dismiss_threshold", APIConstants.AUTH_OUTSIDE_PAYU);
        linkedHashMap.put("enable_shipment_id_sync", "true");
        linkedHashMap.put("value_saver_tooltip_asset_urls", "{\n        \"bg_one\": \"Maxx_Saver/popup/Tooltip_OneBG.png\",\n        \"logo_one\": \"Maxx_Saver/popup/Tooltip_ONE_LOGO.png\",\n        \"bg_one_black\": \"Maxx_Saver/popup/Tooltip_OneBLCKBG.png\",\n        \"logo_one_black\": \"Maxx_Saver/popup/Tooltip_ONEBLCK_LOGO_v2.png\"\n    }");
        linkedHashMap.put("instamart_tooltip_cta_deeplinks", "{\n        \"handpicked\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true\\u0026customerPage=STORES_MxN_3\\u0026layoutId=5984\\u0026launch_discovery_wrapper_fragment=true\",\n        \"gourmet\": \"swiggy://stores/instamart/campaign-collection/mxn?custom_back=true&layoutId=12276&customerPage=STORES_MxN_52\",\n        \"maxsaverr\": \"\",\n        \"instarush\": \"\",\n        \"re_x_preselect_awareness\": \"\",\n        \"re_x_preselect_interaction\": \"\"\n    }");
        linkedHashMap.put("shopping_list_config", "{\"scanEnabled\": false,\n\"voiceEnabled\": true,\n\"writingEnabled\": true}");
        linkedHashMap.put("store_id_logging_enabled", "true");
        linkedHashMap.put("android_food_similar_rest_cache_enabled_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        linkedHashMap.put("android_bill_to_company_enabled", "true");
        linkedHashMap.put("irctc_pnr_deeplink", "swiggy://webviewV2?pushScreen=true&isIrctcPnrFlow=true&webview_url=https%3A%2F%2Fwebviews.swiggy.com%2Fportal-static-page%2Firctc_pnr_search%2F%3Fcustom_back%3Dtrue%26source%3Dorganic%26widgetId%3Daccount_section%26medium%3Dappaccount");
        linkedHashMap.put("enable_order_on_train", "true");
        linkedHashMap.put("cart_lynx_enable_handle_back", "true");
        return linkedHashMap;
    }

    public static void h(Context context, in.swiggy.android.analytics.newrelic.b bVar, String str) {
        NetworkProfile networkProfileR;
        context.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(21, linkedHashMap, bVar);
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            in.swiggy.android.perfkit.perfprofiling.a.f61960a.d(context, str, jVar);
            PerformanceClass.Companion.getClass();
            Iterator it = in.swiggy.android.perfkit.perfprofiling.constants.a.b().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                PerformanceLevel performanceLevelB = in.swiggy.android.perfkit.perfprofiling.a.b(iIntValue);
                PerformanceClass.Companion.getClass();
                linkedHashMap2.put(in.swiggy.android.perfkit.perfprofiling.constants.a.a(iIntValue), performanceLevelB.name());
            }
            in.swiggy.android.perfkit.perfprofiling.a aVar2 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            if (in.swiggy.android.perfkit.perfprofiling.a.a()) {
                networkProfileR = NetworkProfile.UNKNOWN;
            } else {
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = in.swiggy.android.perfkit.perfprofiling.a.b;
                if (eVar == null) {
                    Intrinsics.l("performanceManagerFactory");
                    throw null;
                }
                networkProfileR = eVar.r();
            }
            linkedHashMap2.put("network_availability", networkProfileR.getAvailability().name());
            linkedHashMap2.putAll(linkedHashMap);
            bVar.a("perf_profiling_performance_log", linkedHashMap2);
        } catch (Exception e2) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            linkedHashMap3.put("error", message);
            linkedHashMap3.putAll(linkedHashMap);
            bVar.a("perf_profiling_performance_log", linkedHashMap3);
            in.swiggy.android.commons.utils.w.i("SwiggyPerfProfilingUtil", "logDevicePerformanceClass: Error logging performance class", e2);
        }
    }

    public static final boolean i(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("tid_sid_header_migration");
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        String value2 = iFeatureFlags.getValue("android_enable_read_tid_and_sid_from_header");
        if (value2 != null) {
            str = value2;
        }
        return zO && com.facebook.appevents.j.O(str, false);
    }

    public static void j(in.swiggy.android.analytics.newrelic.b bVar, kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        kotlinx.coroutines.n.w(d0Var, null, null, new BaseLineMetricUtils$logCompilationStatus$1(bVar, null), 3);
    }

    public static void k(IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, ConnectionQuality connectionQuality, String str3, boolean z, Boolean bool) {
        NetworkProfile networkProfileR;
        String strValueOf;
        iFeatureFlags.getClass();
        aVar.getClass();
        connectionQuality.getClass();
        String value = iFeatureFlags.getValue("android_lite_mode_network_metrics_collection_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean z2 = false;
        if (com.facebook.appevents.j.O(value, false)) {
            try {
                in.swiggy.android.perfkit.perfprofiling.a aVar2 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
                PerformanceLevel performanceLevelB = in.swiggy.android.perfkit.perfprofiling.a.b(4);
                if (in.swiggy.android.perfkit.perfprofiling.a.a()) {
                    networkProfileR = NetworkProfile.UNKNOWN;
                } else {
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar = in.swiggy.android.perfkit.perfprofiling.a.b;
                    if (eVar == null) {
                        Intrinsics.l("performanceManagerFactory");
                        throw null;
                    }
                    networkProfileR = eVar.r();
                }
                NetworkAvailability availability = networkProfileR.getAvailability();
                boolean z3 = connectionQuality == ConnectionQuality.POOR;
                boolean z4 = performanceLevelB == PerformanceLevel.LOW;
                Pair pair = new Pair("event_stage", str2);
                Pair pair2 = new Pair("facebook_network_quality", connectionQuality.name());
                Pair pair3 = new Pair("swiggy_network_quality", performanceLevelB.name());
                Pair pair4 = new Pair("network_availability", availability.name());
                Pair pair5 = new Pair("network_type", str3);
                Pair pair6 = new Pair("network_available", String.valueOf(z));
                Pair pair7 = new Pair("facebook_lite_mode_eligible", String.valueOf(z3));
                Pair pair8 = new Pair("swiggy_lite_mode_eligible", String.valueOf(z4));
                if (z3 && z4) {
                    z2 = true;
                }
                Pair pair9 = new Pair("lite_mode_eligible", String.valueOf(z2));
                if (bool == null || (strValueOf = String.valueOf(bool.booleanValue())) == null) {
                    strValueOf = "-";
                }
                aVar.a(aVar.v(9999, str, "network", "network-quality-comparison", p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("perf_profiling_enabled", strValueOf))));
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.i("SwiggyPerfProfilingUtil", "Failed to log network state comparison", e2);
            }
        }
    }

    public static final void l(View view, List list) {
        view.getClass();
        try {
            p(view);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (bVar.b().length() > 0) {
                        x0.a(view, bVar.b(), new in.swiggy.android.mvvm.viewmodels.y(bVar, 12));
                    }
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("Accessibility", e2);
        }
    }

    public static final String m(String str, Response response, String str2, in.swiggy.android.analytics.newrelic.b bVar) {
        str2.getClass();
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        String strHeader$default = Response.header$default(response, "sid", null, 2, null);
        return q(bVar, strHeader$default != null ? strHeader$default : "", str, "sid", str2);
    }

    public static final String n(String str, Response response, String str2, in.swiggy.android.analytics.newrelic.b bVar) {
        str2.getClass();
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        String strHeader$default = Response.header$default(response, "tid", null, 2, null);
        return q(bVar, strHeader$default != null ? strHeader$default : "", str, "tid", str2);
    }

    public static final float o(float f2, in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        return f2 / ((in.swiggy.android.commons.utils.contextservice.b) cVar).t();
    }

    public static final void p(View view) {
        Object tag = view.getTag(androidx.core.e.tag_accessibility_actions);
        ArrayList arrayList = tag instanceof ArrayList ? (ArrayList) tag : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(androidx.core.e.tag_accessibility_actions, arrayList);
        }
        ArrayList<androidx.core.view.accessibility.b> arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        for (androidx.core.view.accessibility.b bVar : arrayList2) {
            if (bVar != null) {
                x0.l(view, bVar.a());
                x0.i(view, 0);
            }
        }
    }

    public static final String q(in.swiggy.android.analytics.newrelic.b bVar, String str, String str2, String str3, String str4) {
        str4.getClass();
        bVar.getClass();
        String string = StringsKt.u0(str).toString();
        String string2 = StringsKt.u0(str2).toString();
        boolean z = false;
        boolean z2 = string.length() > 0 && c(string);
        if (string2.length() > 0 && c(string2)) {
            z = true;
        }
        if (!string.equals(string2)) {
            bVar.a("tid_sid_header_body_mismatch", p0.e(new Pair("mismatch_type", str3), new Pair("header_value", string), new Pair("body_value", string2), new Pair(PaymentConstants.URL, str4)));
        }
        if (z2) {
            return string;
        }
        return z ? string2 : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r(IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, AppType appType) {
        in.swiggy.android.mediabucketizer.model.c cVarA;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a aVar;
        in.swiggy.android.commons.utils.videoutil.a aVar2;
        iFeatureFlags.getClass();
        bVar.getClass();
        cVar.getClass();
        appType.getClass();
        try {
            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
            String value = iFeatureFlags.getValue("ux4_video_buckets");
            if (value == null) {
                value = "{\"buckets\":{}}";
            }
            aVar3.getClass();
            cVarA = (in.swiggy.android.mediabucketizer.model.c) aVar3.b(value, in.swiggy.android.mediabucketizer.model.c.Companion.serializer());
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            cVarA = in.swiggy.android.mediabucketizer.xp.a.a();
        }
        in.swiggy.android.commons.utils.urltransformer.a aVar4 = !cVarA.f55629a.isEmpty() ? new in.swiggy.android.urltransformer.a() : new com.google.gson.internal.c(14);
        in.swiggy.android.apputils.r rVar = in.swiggy.android.apputils.r.f30382a;
        String value2 = iFeatureFlags.getValue("ux4_video_base_url_v2");
        if (value2 == null) {
            value2 = "media-assets.swiggy.com";
        }
        String str = value2;
        in.swiggy.android.apputils.vp9.c cVarA2 = in.swiggy.android.apputils.vp9.d.a(iFeatureFlags);
        boolean z = false;
        Object[] objArr = 0;
        if (!com.bumptech.glide.d.c0(appType)) {
            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
            context.getClass();
            aVar = new androidx.compose.ui.text.font.a(context, false);
        } else if (com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_perf_aware_network_quality_for_images"), com.facebook.appevents.j.O("true", false))) {
            Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
            context2.getClass();
            aVar = new androidx.emoji2.text.l(context2, z);
        } else {
            Context context3 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
            context3.getClass();
            aVar = new androidx.compose.ui.text.font.a(context3, false);
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a aVar5 = aVar;
        if (com.bumptech.glide.d.c0(appType)) {
            String value3 = iFeatureFlags.getValue("common_native_image_format");
            if (value3 == null) {
                value3 = "f_avif";
            }
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_webp_fallback_for_old_devices"), com.facebook.appevents.j.O("true", true));
            String str2 = "f_webp";
            if (!value3.equals("f_webp") && (!zO || Build.VERSION.SDK_INT >= 31)) {
                str2 = "f_avif";
            }
            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            in.swiggy.android.commons.utils.imageutil.g.f31991c = com.google.android.play.core.appupdate.b.v0(str2) ? str2 : "f_avif";
            String value4 = iFeatureFlags.getValue("enable_best_image_quality_high_end_best_network");
            if (value4 == null) {
                value4 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            in.swiggy.android.commons.utils.imageutil.g.f32001m = com.facebook.appevents.j.O(value4, false);
            in.swiggy.android.commons.utils.imageutil.g.p = aVar5;
            String value5 = iFeatureFlags.getValue("enable_resolution_upscale_for_high_end");
            in.swiggy.android.commons.utils.imageutil.g.n = com.facebook.appevents.j.O(value5 != null ? value5 : "true", false);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a aVar6 = in.swiggy.android.commons.utils.imageutil.g.p;
            in.swiggy.android.commons.utils.imageutil.g.o = in.swiggy.android.commons.utils.imageutil.g.n && (aVar6 != null && aVar6.b() == NetworkQuality.EXCELLENT) == true && in.swiggy.android.commons.utils.imageutil.g.t();
        }
        in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        boolean z2 = cVarA2.f30423d;
        boolean z3 = cVarA2.f30424e;
        in.swiggy.android.commons.utils.imageutil.g.f31994f = z2;
        in.swiggy.android.commons.utils.imageutil.g.f31995g = z3;
        in.swiggy.android.commons.utils.imageutil.f fVar = new in.swiggy.android.commons.utils.imageutil.f(gVar2);
        in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84714d = fVar;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar2 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
        if (fVar2 != null) {
            fVar2.g(fVar);
        }
        boolean z4 = cVarA2.f30423d;
        boolean zIsEmpty = cVarA.f55629a.isEmpty();
        Map map = cVarA.f55629a;
        if (zIsEmpty) {
            aVar2 = new in.swiggy.android.docamerapaybill.fragments.a(23);
        } else if (z4) {
            VideoBucketingUtil$getVideoBucketizer$1 videoBucketingUtil$getVideoBucketizer$1 = new VideoBucketingUtil$getVideoBucketizer$1(3, rVar, in.swiggy.android.apputils.r.class, "isVideoSizeSupported", "isVideoSizeSupported(Ljava/lang/String;II)Z", 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new IntRange(((in.swiggy.android.mediabucketizer.model.f) entry.getValue()).f55631a, ((in.swiggy.android.mediabucketizer.model.f) entry.getValue()).b, 1));
            }
            aVar2 = new in.swiggy.android.mediabucketizer.video.b(new androidx.work.impl.model.m(linkedHashMap), videoBucketingUtil$getVideoBucketizer$1);
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(map.size()));
            for (Map.Entry entry2 : map.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), new IntRange(((in.swiggy.android.mediabucketizer.model.f) entry2.getValue()).f55631a, ((in.swiggy.android.mediabucketizer.model.f) entry2.getValue()).b, 1));
            }
            aVar2 = new in.swiggy.android.mediabucketizer.video.b(new androidx.work.impl.model.m(linkedHashMap2), new in.swiggy.android.mediabucketizer.video.a(objArr == true ? 1 : 0));
        }
        in.swiggy.android.commons.utils.imageutil.g.s = aVar2;
        in.swiggy.android.commons.utils.imageutil.g gVar3 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
        in.swiggy.android.commons.utils.imageutil.g.w = aVar4;
        in.swiggy.android.commons.utils.imageutil.g.f31993e = new VideoBucketingUtil$updateVideoBucketingConfigs$1(3, in.swiggy.android.apputils.r.f30382a, in.swiggy.android.apputils.r.class, "isVideoSizeSupported", "isVideoSizeSupported(Ljava/lang/String;II)Z", 0);
        in.swiggy.android.commons.utils.imageutil.f fVar3 = new in.swiggy.android.commons.utils.imageutil.f(gVar3);
        in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84714d = fVar3;
        in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar4 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
        if (fVar4 != null) {
            fVar4.g(fVar3);
        }
        if (!com.bumptech.glide.d.h0(appType)) {
            com.bumptech.glide.d.h0(appType);
            in.swiggy.android.commons.utils.imageutil.g.b = false;
            if (in.swiggy.android.commons.utils.imageutil.g.b) {
                str = "toing-media-assets.swiggy.com";
            }
            in.swiggy.android.commons.utils.imageutil.g.z = str;
        }
        boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("asset_sdk_v2_enabled"), false);
        boolean zO3 = com.facebook.appevents.j.O(iFeatureFlags.getValue("asset_sdk_fallback_enabled"), false);
        boolean zO4 = com.facebook.appevents.j.O(iFeatureFlags.getValue("video_bu_cdn_routing_enabled_v1"), false);
        in.swiggy.android.commons.utils.imageutil.g.x = zO3;
        in.swiggy.android.commons.utils.imageutil.g.y = zO4;
        if (zO2) {
            Map map2 = cVarA.f55629a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : map2.entrySet()) {
                String str3 = (String) entry3.getKey();
                in.swiggy.android.mediabucketizer.model.f fVar5 = (in.swiggy.android.mediabucketizer.model.f) entry3.getValue();
                linkedHashMap3.put(str3, new IntRange(fVar5.f55631a, fVar5.b, 1));
            }
            b3 b3Var = new b3(bVar, 11);
            in.swiggy.android.commons.utils.imageutil.g.t = b3Var;
            DeviceQuality deviceQuality = in.swiggy.android.commons.utils.imageutil.g.t() ? DeviceQuality.HIGH : DeviceQuality.MEDIUM;
            com.google.firebase.crashlytics.internal.concurrency.b bVar2 = new com.google.firebase.crashlytics.internal.concurrency.b(b3Var, 29);
            int i2 = in.swiggy.android.commons.utils.imageutil.g.h().widthPixels;
            int i3 = in.swiggy.android.commons.utils.imageutil.g.h().heightPixels;
            int i4 = in.swiggy.android.commons.utils.imageutil.g.h().densityDpi;
            boolean z5 = in.swiggy.android.commons.utils.imageutil.g.f32001m;
            boolean zO5 = in.swiggy.android.commons.utils.imageutil.g.o();
            deviceQuality.getClass();
            if (!in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e) {
                in.swiggy.kmm.asseturlbuilder.v2.transformer.config.a aVar7 = new in.swiggy.kmm.asseturlbuilder.v2.transformer.config.a(deviceQuality, bVar2, i2, i3, i4, z5);
                aVar7.b(zO5);
                aVar7.c();
                in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVarA = aVar7.a();
                in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84712a = bVarA;
                in.swiggy.android.searchresults.guidedsearch.d dVar = new in.swiggy.android.searchresults.guidedsearch.d(bVarA);
                in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar3 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84712a;
                bVar3.getClass();
                in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b = new f2(bVar3, dVar, aVar5, bVar2);
                in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar4 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84712a;
                bVar4.getClass();
                in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar6 = new in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f(bVar4, dVar, bVar2);
                fVar6.g(in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84714d);
                in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c = fVar6;
                in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e = true;
            }
            in.swiggy.android.commons.utils.imageutil.f fVar7 = new in.swiggy.android.commons.utils.imageutil.f(gVar3);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84714d = fVar7;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar8 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
            if (fVar8 != null) {
                fVar8.g(fVar7);
            }
            in.swiggy.android.commons.utils.imageutil.g.f31996h = aVar4;
            com.airbnb.lottie.network.f fVar9 = new com.airbnb.lottie.network.f(linkedHashMap3);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.a();
            in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar10 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
            if (fVar10 != null) {
                fVar10.f(fVar9);
            }
            Segment segment = Segment.HOME;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment, in.swiggy.android.commons.utils.imageutil.g.f31997i);
            Segment segment2 = Segment.FOOD;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment2, in.swiggy.android.commons.utils.imageutil.g.b ? "toing-media-assets.swiggy.com" : in.swiggy.android.commons.utils.imageutil.g.f31997i);
            Segment segment3 = Segment.GIFTING;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment3, in.swiggy.android.commons.utils.imageutil.g.f31997i);
            Segment segment4 = Segment.DINEOUT;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment4, in.swiggy.android.commons.utils.imageutil.g.i());
            Segment segment5 = Segment.EVENTS;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment5, in.swiggy.android.commons.utils.imageutil.g.i());
            Segment segment6 = Segment.INSTAMART;
            Lazy lazy = in.swiggy.android.commons.utils.imageutil.g.C;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment6, (String) lazy.getF87262a());
            Segment segment7 = Segment.DIGITAL_MENU;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.c(segment7, in.swiggy.android.commons.utils.imageutil.g.i());
            String str4 = in.swiggy.android.commons.utils.imageutil.g.y ? (String) lazy.getF87262a() : in.swiggy.android.commons.utils.imageutil.g.z;
            String str5 = in.swiggy.android.commons.utils.imageutil.g.y ? in.swiggy.android.commons.utils.imageutil.g.f31997i : in.swiggy.android.commons.utils.imageutil.g.z;
            String strI = in.swiggy.android.commons.utils.imageutil.g.y ? in.swiggy.android.commons.utils.imageutil.g.i() : in.swiggy.android.commons.utils.imageutil.g.z;
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment, str5);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment2, in.swiggy.android.commons.utils.imageutil.g.z);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment3, str5);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment4, in.swiggy.android.commons.utils.imageutil.g.i());
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment5, in.swiggy.android.commons.utils.imageutil.g.i());
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment6, str4);
            in.swiggy.kmm.asseturlbuilder.v2.transformer.b.d(segment7, strI);
        }
    }
}
