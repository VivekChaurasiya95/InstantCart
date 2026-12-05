package in.swiggy.android.feature.featureFlags.v2.constants;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends in.swiggy.android.feature.featureFlags.v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f48730a = new f();
    public static final List b;

    static {
        ConfigType configType = ConfigType.WP;
        ConfigSource configSource = ConfigSource.LAUNCH;
        in.swiggy.android.feature.featureFlags.v2.model.a aVar = new in.swiggy.android.feature.featureFlags.v2.model.a("web_cart_url", "", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar2 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_account_page_card_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar3 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_additional_info", "Available on orders from restaurants. More coming soon.", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar4 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_additional_info_visibility", "true", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar5 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar6 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_line_1", "{Send exact address details} to anyone using smart links", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar7 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_line_2", "{Add receiver’s phone number} while saving the address and forget delivery hassles", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar8 = new in.swiggy.android.feature.featureFlags.v2.model.a("address_share_info_card_title", "NOW, SHARE ADDRESSES WITH A TAP!", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar9 = new in.swiggy.android.feature.featureFlags.v2.model.a("add_new_card_name", "Secure New Card", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar10 = new in.swiggy.android.feature.featureFlags.v2.model.a("cookies_remove_payment_account", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar11 = new in.swiggy.android.feature.featureFlags.v2.model.a("", "Some items from this customisation are unavailable at the moment", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar12 = new in.swiggy.android.feature.featureFlags.v2.model.a("android_edit_card_url", "https://payments.swiggy.com/?state=MANAGE_CARD", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar13 = new in.swiggy.android.feature.featureFlags.v2.model.a("enable_cart_plugin_v2", "true", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar14 = new in.swiggy.android.feature.featureFlags.v2.model.a("enable_outlet_selector_v2", "true", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar15 = new in.swiggy.android.feature.featureFlags.v2.model.a("faster_outlet_card_wrap_title", "Same Restaurant, Another Outlet", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar16 = new in.swiggy.android.feature.featureFlags.v2.model.a("faster_outlet_serviceable_btn_label", "Switch to faster outlet now", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar17 = new in.swiggy.android.feature.featureFlags.v2.model.a("faster_outlet_unserviceable_btn_label", "Switch to this outlet now", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar18 = new in.swiggy.android.feature.featureFlags.v2.model.a("in_app_upi_halfcard_frequency", "0", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar19 = new in.swiggy.android.feature.featureFlags.v2.model.a("item_details_message", "More Details", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar20 = new in.swiggy.android.feature.featureFlags.v2.model.a("launch_source", "", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar21 = new in.swiggy.android.feature.featureFlags.v2.model.a("android_new_card_url", "https://payments.swiggy.com/?state=ADD_NEW_CARD", configType, z.c(configSource));
        in.swiggy.android.feature.featureFlags.v2.model.a aVar22 = new in.swiggy.android.feature.featureFlags.v2.model.a("ofo_bottom_sheet_info_text_3_visibility", "true", configType, z.c(configSource));
        ConfigSource configSource2 = ConfigSource.SETTINGS;
        b = a0.j(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, new in.swiggy.android.feature.featureFlags.v2.model.a("payment_wallet_icon", "{\"amazon_pay_icon\":\"v1588992010/Amazon_Pay_Logos/Pay/logo_pay-primary-fullcolor-positive\",\"freecharge_icon\":\"freecharge_ya2xfq\",\"mobikwik_icon\":\"mobikwik_d5xhj5\",\"paytm_icon\":\"payments/paytm_payment_bank.jpg\",\"phonepe_icon\":\"phonepe_icon_aca9jf\",\"lazypay_icon\":\"LP-Logo_yeciem\",\"paytm_postpaid_icon\":\"payments/paylater/paytm_postpaid.png\",\"simpl_icon\":\"payments/paylater/simpl_logo.png\",\"mmt_wallet_icon\":\"android/static-assets/icons/payments/corporate/mmt_logo.png\"}", configType, z.c(configSource2)), new in.swiggy.android.feature.featureFlags.v2.model.a("pre_search_new_ui_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("search_bar_placeholder_home", "Search for dishes, restaurants & groceries", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("android_secure_flow_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("swiggy_domain_check_on_swiggy_pay_enabled", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("swiggy_pay_specific_cookie_clear_enable", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("system_font_disable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("web_payment_url", "", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("enable_addon_fix_on_cart", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("menu_source_attribution_steps_count", APIConstants.TXN_S2S_FLOW_VALUE, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("cart_source_attribution_steps_count", APIConstants.TXN_S2S_FLOW_VALUE, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("send_attribution_event_via_swiggylytics", "true", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("irctc_pnr_deeplink", "swiggy://webviewV2?pushScreen=true&isIrctcPnrFlow=true&webview_url=https%3A%2F%2Fwebviews.swiggy.com%2Fportal-static-page%2Firctc_pnr_search%2F%3Fcustom_back%3Dtrue%26source%3Dorganic%26widgetId%3Daccount_section%26medium%3Dappaccount", configType, z.c(configSource2)), new in.swiggy.android.feature.featureFlags.v2.model.a("as_revamp_animation_count", "0", configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("bureau_sdk_v1_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, configType, a0.j(configSource, ConfigSource.PRE_LAUNCH)), new in.swiggy.android.feature.featureFlags.v2.model.a("similar_rest_unique_count", LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, configType, z.c(configSource)), new in.swiggy.android.feature.featureFlags.v2.model.a("im_shopping_list_icon_id", "", configType, z.c(configSource)));
    }

    @Override // in.swiggy.android.feature.featureFlags.v2.b
    public final List a() {
        return b;
    }
}
