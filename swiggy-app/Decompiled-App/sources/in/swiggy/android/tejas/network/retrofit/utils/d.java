package in.swiggy.android.tejas.network.retrofit.utils;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    private static final String CONNECT_PRIORITY_ENABLED = "connect_priority_enabled";
    private static final boolean CONNECT_PRIORITY_ENABLED_DEFAULT = false;

    @NotNull
    public static final String DISCOVERY_API_URL_DEFAULT = "https://disc.swiggy.com";

    @NotNull
    public static final String DISC_PREHEAT_URL = "https://disc.swiggy.com/connect";

    @NotNull
    private static final String DNS_RESOLVER_PRIORITY_ENABLED = "dns_resolver_priority_enabled";
    private static final boolean DNS_RESOLVER_PRIORITY_ENABLED_DEFAULT = false;

    @NotNull
    private static final String ENABLE_BROTLI_ASSET_AGGREGATOR = "enable_brotli_asset_aggregator";
    private static final boolean ENABLE_BROTLI_ASSET_AGGREGATOR_DEFAULT = false;

    @NotNull
    private static final String LAUNCH_PREHEAT_ENABLED = "launch_preheat_enabled";
    private static final boolean LAUNCH_PREHEAT_ENABLED_DEFAULT = false;
    private static final boolean LOCAL_CRONET_DISABLED = false;

    @NotNull
    private static final String LOCAL_CRONET_ENABLED = "local_cronet_enabled_v2";
    private static final boolean LOCAL_CRONET_ENABLED_DEFAULT = true;

    @NotNull
    public static final String MAPS_PREHEAT_URL = "https://maps.swiggy.com/connect";

    @NotNull
    private static final String PARALLEL_DNS_ENABLED = "parallel_dns_enabled";
    private static final boolean PARALLEL_DNS_ENABLED_DEFAULT = true;

    @NotNull
    private static final String PARALLEL_DNS_SYSTEM_TIMEOUT = "parallel_dns_system_timeout";
    private static final long PARALLEL_DNS_SYSTEM_TIMEOUT_DEFAULT = 2000;

    @NotNull
    public static final String PREHEAT_WORKER_URL_LIST_JSON = "[\"https://disc.swiggy.com/connect\"]";

    @NotNull
    private static final String WP_ANALYTICS_ALTERNATE_DOMAIN = "analytics_alternate_domain_enabled";
    private static final boolean WP_ANALYTICS_ALTERNATE_DOMAIN_DEFAULT = false;

    @NotNull
    private static final String WP_CDN_AKAMAI_2_DISC = "cdn_akamai_2_disc_enabled";
    private static final boolean WP_CDN_AKAMAI_2_DISC_DEFAULT = false;

    @NotNull
    private static final String WP_CDN_AKAMAI_3_DISC = "cdn_akamai_3_disc_enabled";
    private static final boolean WP_CDN_AKAMAI_3_DISC_DEFAULT = false;

    @NotNull
    private static final String WP_CDN_AKAMAI_DISC = "cdn_akamai_disc_enabled";
    private static final boolean WP_CDN_AKAMAI_DISC_DEFAULT = false;

    @NotNull
    private static final String WP_CDN_CF_DISC = "cdn_cf_disc_enabled";
    private static final boolean WP_CDN_CF_DISC_DEFAULT = false;

    @NotNull
    private static final String WP_CRONET_ENABLED = "cronet_enabled_v2";
    private static final boolean WP_CRONET_ENABLED_DEFAULT = false;

    @NotNull
    private static final String WP_DW_NETWORK_CACHE_ENABLED = "dw_network_cache_enabled";
    private static final boolean WP_DW_NETWORK_CACHE_ENABLED_DEFAULT = false;

    @NotNull
    private static final String WP_GLOBAL_DNS = "global_dns_enabled";
    private static final boolean WP_GLOBAL_DNS_DEFAULT = false;

    @NotNull
    private static final String WP_IPV4_ALTERNATE = "ipv4_alternate_enabled";
    private static final boolean WP_IPV4_ALTERNATE_DEFAULT = false;

    @NotNull
    private static final String WP_IPV4_PRIORITY = "ipv4_priority_enabled";
    private static final boolean WP_IPV4_PRIORITY_DEFAULT = false;

    @NotNull
    private static final String WP_LOG_LOTTIE_LOAD_SUCCESS = "should_log_lottie_load_success";
    private static final boolean WP_LOG_LOTTIE_LOAD_SUCCESS_DEFAULT = false;

    @NotNull
    private static final String WP_MONITOR_IPV4_PRIORITY = "monitor_ipv4_priority_enabled";
    private static final boolean WP_MONITOR_IPV4_PRIORITY_DEFAULT = false;

    @NotNull
    private static final String WP_MONITOR_LOTTIE_OKHTTP = "monitor_lottie_on_okhttp_enabled";
    private static final boolean WP_MONITOR_LOTTIE_OKHTTP_DEFAULT = false;

    @NotNull
    private static final String WP_OKHTTP_LOTTIE_DNS = "okhttp_lottie_dns_enabled";
    private static final boolean WP_OKHTTP_LOTTIE_DNS_DEFAULT = false;

    @NotNull
    private static final String WP_PING_INTERVAL = "network_ping_interval_in_seconds";
    private static final long WP_PING_INTERVAL_DEFAULT = 0;

    @NotNull
    private static final String XP_ANALYTICS_ALTERNATE_DOMAIN = "analytics_alternate_domain";

    @NotNull
    private static final String XP_ANALYTICS_ALTERNATE_DOMAIN_DEFAULT = "https://analytics.swiggy.com";

    @NotNull
    private static final String XP_CDN_FLAGS = "consumer_android_cdn_optimisation_flags";

    @NotNull
    private static final String XP_DNS_FLAGS = "consumer_android_dns_optimisation_flags";

    @NotNull
    private static final String XP_IPV4_PRIORITY_ENABLED = "consumer_android_ipv4_priority_enabled";
    private static final boolean XP_IPV4_PRIORITY_ENABLED_DEFAULT = false;

    @NotNull
    private static final String XP_LOTTIE_OKHTTP = "consumer_android_lottie_on_okhttp_enabled";
    private static final boolean XP_LOTTIE_OKHTTP_DEFAULT = false;

    @NotNull
    private static final String XP_PREHEAT_FLAGS = "consumer_android_preheat_optimisation_flags";
    private in.swiggy.android.tejas.utils.b cachedCDNXPFlags;
    private in.swiggy.android.tejas.utils.b cachedDNSXPFlags;
    private Boolean cachedIPV4PriorityXP;
    private Boolean cachedLottieOkHttpXP;
    private in.swiggy.android.tejas.utils.b cachedPreheatXPFlags;
    private final Function2<String, String, String> getXPValue;
    private final SharedPreferences sharedPreferences;

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_PREHEAT_FLAGS_DEFAULT = new in.swiggy.android.tejas.utils.b(30, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_PREHEAT_FLAGS_DISC = new in.swiggy.android.tejas.utils.b(1, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_PREHEAT_FLAGS_MAPS = new in.swiggy.android.tejas.utils.b(2, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_DEFAULT = new in.swiggy.android.tejas.utils.b(30, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_BACKGROUND_WORKER = new in.swiggy.android.tejas.utils.b(1, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_PING_INTERVAL = new in.swiggy.android.tejas.utils.b(2, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_RESOLVER_PRIORITY = new in.swiggy.android.tejas.utils.b(3, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_CONNECT_PRIORITY = new in.swiggy.android.tejas.utils.b(4, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_PARALLEL_DNS = new in.swiggy.android.tejas.utils.b(5, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_OKHTTP_LOTTIE_DNS = new in.swiggy.android.tejas.utils.b(6, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_GLOBAL_OKHTTP_DNS = new in.swiggy.android.tejas.utils.b(7, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_IPV4_PRIORITY = new in.swiggy.android.tejas.utils.b(8, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_DNS_FLAGS_IPV4_ALTERNATE = new in.swiggy.android.tejas.utils.b(9, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_DEFAULT = new in.swiggy.android.tejas.utils.b(30, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_CF_DISC = new in.swiggy.android.tejas.utils.b(1, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_AKAMAI_DISC = new in.swiggy.android.tejas.utils.b(2, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_CRONET = new in.swiggy.android.tejas.utils.b(3, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_CRONET_QUIC = new in.swiggy.android.tejas.utils.b(4, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_CRONET_BROTLI = new in.swiggy.android.tejas.utils.b(5, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_CRONET_GLIDE = new in.swiggy.android.tejas.utils.b(6, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_AKAMAI_2_DISC = new in.swiggy.android.tejas.utils.b(7, 0, 2);

    @NotNull
    private static final in.swiggy.android.tejas.utils.b XP_CDN_FLAGS_AKAMAI_3_DISC = new in.swiggy.android.tejas.utils.b(8, 0, 2);

    public d(SharedPreferences sharedPreferences, Function2 function2) {
        this.sharedPreferences = sharedPreferences;
        this.getXPValue = function2;
    }

    public final String d() {
        String string;
        Function2<String, String, String> function2;
        String str;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_ANALYTICS_ALTERNATE_DOMAIN, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return (!j.O(string, false) || (function2 = this.getXPValue) == null || (str = (String) function2.invoke(XP_ANALYTICS_ALTERNATE_DOMAIN, XP_ANALYTICS_ALTERNATE_DOMAIN_DEFAULT)) == null) ? XP_ANALYTICS_ALTERNATE_DOMAIN_DEFAULT : str;
    }

    public final in.swiggy.android.tejas.utils.b e() {
        in.swiggy.android.tejas.utils.b bVar = this.cachedCDNXPFlags;
        if (bVar != null) {
            return bVar;
        }
        Function2<String, String, String> function2 = this.getXPValue;
        in.swiggy.android.tejas.utils.b bVar2 = new in.swiggy.android.tejas.utils.b(0, j.S(XP_CDN_FLAGS_DEFAULT.a(), function2 != null ? (String) function2.invoke(XP_CDN_FLAGS, String.valueOf(XP_CDN_FLAGS_DEFAULT.a())) : null), 1);
        this.cachedCDNXPFlags = bVar2;
        return bVar2;
    }

    public final in.swiggy.android.tejas.utils.b f() {
        in.swiggy.android.tejas.utils.b bVar = this.cachedDNSXPFlags;
        if (bVar != null) {
            return bVar;
        }
        Function2<String, String, String> function2 = this.getXPValue;
        in.swiggy.android.tejas.utils.b bVar2 = new in.swiggy.android.tejas.utils.b(0, j.S(XP_DNS_FLAGS_DEFAULT.a(), function2 != null ? (String) function2.invoke(XP_DNS_FLAGS, String.valueOf(XP_DNS_FLAGS_DEFAULT.a())) : null), 1);
        this.cachedDNSXPFlags = bVar2;
        return bVar2;
    }

    public final long g() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_PING_INTERVAL, "0");
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        long jU = j.U(0L, string);
        if (com.google.android.play.core.appupdate.b.r0(f(), XP_DNS_FLAGS_PING_INTERVAL)) {
            return jU;
        }
        return 0L;
    }

    public final long h() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(PARALLEL_DNS_SYSTEM_TIMEOUT, "2000");
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.U(2000L, string);
    }

    public final boolean i() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(ENABLE_BROTLI_ASSET_AGGREGATOR, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false);
    }

    public final boolean j() {
        return com.google.android.play.core.appupdate.b.r0(e(), XP_CDN_FLAGS_CRONET_BROTLI);
    }

    public final boolean k() {
        return com.google.android.play.core.appupdate.b.r0(e(), XP_CDN_FLAGS_CRONET_QUIC);
    }

    public final boolean l() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_DW_NETWORK_CACHE_ENABLED, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false);
    }

    public final boolean m() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_GLOBAL_DNS, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false) && com.google.android.play.core.appupdate.b.r0(f(), XP_DNS_FLAGS_GLOBAL_OKHTTP_DNS);
    }

    public final boolean n() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_IPV4_ALTERNATE, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false) && com.google.android.play.core.appupdate.b.r0(f(), XP_DNS_FLAGS_IPV4_ALTERNATE);
    }

    public final boolean o() {
        String string;
        boolean zBooleanValue;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_IPV4_PRIORITY, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        boolean zO = j.O(string, false);
        Boolean bool = this.cachedIPV4PriorityXP;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Function2<String, String, String> function2 = this.getXPValue;
            boolean zO2 = j.O(function2 != null ? (String) function2.invoke(XP_IPV4_PRIORITY_ENABLED, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : null, false);
            this.cachedIPV4PriorityXP = Boolean.valueOf(zO2);
            zBooleanValue = zO2;
        }
        return zO && zBooleanValue;
    }

    public final boolean p() {
        String string;
        boolean zBooleanValue;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_OKHTTP_LOTTIE_DNS, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        boolean zO = j.O(string, false);
        Boolean bool = this.cachedLottieOkHttpXP;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Function2<String, String, String> function2 = this.getXPValue;
            boolean zO2 = j.O(function2 != null ? (String) function2.invoke(XP_LOTTIE_OKHTTP, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : null, false);
            this.cachedLottieOkHttpXP = Boolean.valueOf(zO2);
            zBooleanValue = zO2;
        }
        return zO && zBooleanValue;
    }

    public final boolean q() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(PARALLEL_DNS_ENABLED, "true");
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, true) && com.google.android.play.core.appupdate.b.r0(f(), XP_DNS_FLAGS_PARALLEL_DNS);
    }

    public final boolean r() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(DNS_RESOLVER_PRIORITY_ENABLED, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false) && com.google.android.play.core.appupdate.b.r0(f(), XP_DNS_FLAGS_RESOLVER_PRIORITY);
    }

    public final boolean s() {
        String string;
        String strValueOf = String.valueOf(XP_DNS_FLAGS_DEFAULT.a());
        Function2<String, String, String> function2 = this.getXPValue;
        String str = null;
        boolean zE = Intrinsics.e(function2 != null ? (String) function2.invoke(XP_DNS_FLAGS, strValueOf) : null, strValueOf);
        String strValueOf2 = String.valueOf(XP_CDN_FLAGS_DEFAULT.a());
        Function2<String, String, String> function3 = this.getXPValue;
        boolean zE2 = Intrinsics.e(function3 != null ? (String) function3.invoke(XP_CDN_FLAGS, strValueOf2) : null, strValueOf2);
        if (!zE || !zE2) {
            return true;
        }
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_MONITOR_LOTTIE_OKHTTP, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        boolean zO = j.O(string, false);
        SharedPreferences sharedPreferences2 = this.sharedPreferences;
        if (sharedPreferences2 != null) {
            String string2 = sharedPreferences2.getString(WP_MONITOR_IPV4_PRIORITY, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            str = string2 == null ? "" : string2;
        }
        return zO || j.O(str, false);
    }

    public final boolean t() {
        String string;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            string = sharedPreferences.getString(WP_LOG_LOTTIE_LOAD_SUCCESS, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (string == null) {
                string = "";
            }
        } else {
            string = null;
        }
        return j.O(string, false);
    }

    public final void u() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(LOCAL_CRONET_ENABLED, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) == null) {
            return;
        }
        editorPutString.apply();
    }
}
