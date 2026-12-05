package in.swiggy.android.seo;

import android.net.Uri;
import com.google.android.gms.ads.y;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.nux.loginsignup.phonenumber.m;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Regex f64240j = new Regex("-rest\\d+");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List f64241k = a0.j("dominos-pizza", "burger-king", "pizza-hut", "the-belgian-waffle-co", "subway", "kfc", "mcdonalds");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f64242a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f64243c = "-";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f64244d = "-";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f64246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f64247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f64248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f64249i;

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006a A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0115 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x002b, B:10:0x0031, B:12:0x0037, B:18:0x0043, B:20:0x0051, B:23:0x0058, B:25:0x005e, B:27:0x0064, B:29:0x006a, B:45:0x0091, B:36:0x0078, B:38:0x0080, B:43:0x008b, B:47:0x00a5, B:49:0x00ae, B:51:0x00b5, B:53:0x00bb, B:56:0x00ce, B:57:0x00d5, B:59:0x00db, B:61:0x00ec, B:62:0x00ef, B:64:0x00f7, B:66:0x00fe, B:68:0x0104, B:70:0x0115, B:74:0x011e), top: B:86:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    public a(String str, String str2, boolean z) {
        String str3;
        Set<String> queryParameterNames;
        boolean z2;
        boolean z3;
        this.f64242a = "-";
        this.b = "-";
        this.f64245e = str == null ? "-" : str;
        this.f64246f = "-";
        this.f64247g = "-";
        this.f64248h = true;
        String str4 = LongDistanceData.ITEM_LINK_REFERRAL;
        if (str != null) {
            try {
                if (StringsKt.K(str, "near-me", true) || g(str) || c(str)) {
                    if (!z) {
                        this.f64247g = "landing-event-order-id";
                        this.f64242a = "SEO";
                        this.b = str2;
                        this.f64249i = StringsKt.K(str, "dish", true) || StringsKt.K(str, "cuisine", true);
                    } else if (str != null) {
                        if (StringsKt.K(str, "near-me", true)) {
                            if (!StringsKt.K(str, "dish", true) || StringsKt.K(str, "cuisine", true)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3 || !z) {
                                if (StringsKt.K(str, "-order-online", true)) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                }
                            }
                        } else {
                            if (StringsKt.K(str, "-order-online", true) || StringsKt.K(str, "near-me", true)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2 && !d(str)) {
                                if (str == null) {
                                    if (str == null) {
                                        if (str2 == null) {
                                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                        } else {
                                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                        }
                                        this.f64242a = str3;
                                        this.b = str2;
                                    } else {
                                        if (str2 == null) {
                                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                        } else {
                                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                        }
                                        this.f64242a = str3;
                                        this.b = str2;
                                    }
                                } else if (str == null) {
                                    if (str2 == null) {
                                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                    } else {
                                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                    }
                                    this.f64242a = str3;
                                    this.b = str2;
                                } else {
                                    if (str2 == null) {
                                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                    } else {
                                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                                    }
                                    this.f64242a = str3;
                                    this.b = str2;
                                }
                            }
                        }
                        this.f64247g = "food-srp-page-landing";
                        this.f64246f = b(str);
                        this.f64242a = "SEO";
                        this.b = str2;
                        this.f64249i = false;
                    } else if (str == null && StringsKt.K(str, "utm_", true)) {
                        Uri uri = Uri.parse(str);
                        LinkedHashMap linkedHashMap = null;
                        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                            Set<String> set = queryParameterNames;
                            int iA = o0.a(b0.q(set, 10));
                            linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
                            for (Object obj : set) {
                                linkedHashMap.put(obj, uri.getQueryParameter((String) obj));
                            }
                        }
                        if (linkedHashMap != null) {
                            j(str2, linkedHashMap);
                        }
                        if (StringsKt.K(str, "dineout", true)) {
                            this.f64247g = "DO-landing-event";
                        }
                    } else if (str == null && e(str)) {
                        this.f64247g = "food-menu-page-landing";
                        this.f64246f = a(str);
                        this.f64242a = "SEO";
                        this.b = str2;
                    } else {
                        if (str2 == null && StringsKt.K(str2, "google", true)) {
                            str3 = "SEO";
                        } else {
                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                        }
                        this.f64242a = str3;
                        this.b = str2;
                    }
                } else if (str != null) {
                    if (StringsKt.K(str, "near-me", true)) {
                        if (StringsKt.K(str, "-order-online", true)) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                        }
                    } else {
                        if (StringsKt.K(str, "dish", true)) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            if (StringsKt.K(str, "-order-online", true)) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                            }
                        } else {
                            if (StringsKt.K(str, "-order-online", true)) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                            }
                        }
                    }
                    this.f64247g = "food-srp-page-landing";
                    this.f64246f = b(str);
                    this.f64242a = "SEO";
                    this.b = str2;
                    this.f64249i = false;
                } else if (str == null) {
                    if (str == null) {
                        if (str2 == null) {
                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                        } else {
                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                        }
                        this.f64242a = str3;
                        this.b = str2;
                    } else {
                        if (str2 == null) {
                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                        } else {
                            str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                        }
                        this.f64242a = str3;
                        this.b = str2;
                    }
                } else if (str == null) {
                    if (str2 == null) {
                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                    } else {
                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                    }
                    this.f64242a = str3;
                    this.b = str2;
                } else {
                    if (str2 == null) {
                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                    } else {
                        str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                    }
                    this.f64242a = str3;
                    this.b = str2;
                }
            } catch (Exception e2) {
                if (str2 != null && StringsKt.K(str2, "google", true)) {
                    str4 = "SEO";
                }
                this.f64242a = str4;
                this.b = str2;
                w.l("SeoAttributionModel", e2);
            }
        } else if (str != null) {
            if (StringsKt.K(str, "near-me", true)) {
                if (StringsKt.K(str, "-order-online", true)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                }
            } else {
                if (StringsKt.K(str, "dish", true)) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (z3) {
                    if (StringsKt.K(str, "-order-online", true)) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                    }
                } else {
                    if (StringsKt.K(str, "-order-online", true)) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                    }
                }
            }
            this.f64247g = "food-srp-page-landing";
            this.f64246f = b(str);
            this.f64242a = "SEO";
            this.b = str2;
            this.f64249i = false;
        } else if (str == null) {
            if (str == null) {
                if (str2 == null) {
                    str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                } else {
                    str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                }
                this.f64242a = str3;
                this.b = str2;
            } else {
                if (str2 == null) {
                    str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                } else {
                    str3 = LongDistanceData.ITEM_LINK_REFERRAL;
                }
                this.f64242a = str3;
                this.b = str2;
            }
        } else if (str == null) {
            if (str2 == null) {
                str3 = LongDistanceData.ITEM_LINK_REFERRAL;
            } else {
                str3 = LongDistanceData.ITEM_LINK_REFERRAL;
            }
            this.f64242a = str3;
            this.b = str2;
        } else {
            if (str2 == null) {
                str3 = LongDistanceData.ITEM_LINK_REFERRAL;
            } else {
                str3 = LongDistanceData.ITEM_LINK_REFERRAL;
            }
            this.f64242a = str3;
            this.b = str2;
        }
        m mVar = new m(this, str2);
        if (str == null || str2 == null) {
            return;
        }
        mVar.invoke(str, str2);
    }

    public static String a(String str) {
        try {
            String string = StringsKt.u0(str).toString();
            String strM0 = StringsKt.m0(string, "?", string);
            String strM1 = StringsKt.m0(strM0, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, strM0);
            String strL0 = StringsKt.l0(strM1, RemoteSettings.FORWARD_SLASH_STRING, strM1);
            if (strL0.length() == 0) {
                return "-";
            }
            String lowerCase = strL0.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int iU = StringsKt.U(6, lowerCase, "-rest");
            return iU < 0 ? strL0 : strL0.substring(iU + 5);
        } catch (Exception unused) {
            return "-";
        }
    }

    public static String b(String str) {
        String strH = h(str);
        String lowerCase = strH.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (x.p(lowerCase, "-dish-restaurants", false) || StringsKt.K(lowerCase, "dish", false)) {
            return StringsKt.u0(x.t(i(strH, "dish"), "-", " ", false)).toString();
        }
        if (x.p(lowerCase, "-cuisine-restaurants", false) || StringsKt.K(lowerCase, "cuisine", false)) {
            return StringsKt.u0(x.t(i(strH, "cuisine"), "-", " ", false)).toString();
        }
        return StringsKt.K(lowerCase, "-order-online", false) ? StringsKt.u0(x.t(i(strH, "-order-online"), "-", " ", false)).toString() : "";
    }

    public static boolean c(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        try {
            str.getClass();
            if (x.x(str, "swiggy://", false)) {
                strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(str, "toing://", false)) {
                strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
            String strSubstring = "";
            if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                try {
                    int length = str.length();
                    int iQ = StringsKt.Q(str, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        strSubstring = str.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrl != null && (host = httpUrl.getHost()) != null) {
                strSubstring = host;
            }
            if (httpUrl != null) {
                httpUrl.query();
            }
            ArrayList arrayListL = (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
            if (httpUrl != null) {
                httpUrl.encodedPath();
            }
            return strSubstring.equals("www.swiggy.com") && arrayListL.size() == 3 && x.q((String) arrayListL.get(0), b.CITY, true) && x.q((String) arrayListL.get(2), "order-online", true);
        } catch (Exception unused2) {
        }
    }

    public static boolean d(String str) {
        try {
            String lowerCase = h(str).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return x.p(lowerCase, "-dish-restaurants", false) || x.p(lowerCase, "-cuisine-restaurants", false);
        } catch (Exception unused) {
        }
    }

    public static boolean e(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        try {
            if (!(StringsKt.K(str, "-order-online", true) && !StringsKt.K(str, "near-me", true)) && !c(str) && !d(str)) {
                if (x.x(str, "swiggy://", false)) {
                    strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (x.x(str, "toing://", false)) {
                    strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                }
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                String strSubstring = "";
                if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                    try {
                        int length = str.length();
                        int iQ = StringsKt.Q(str, ':', 0, 6);
                        int i2 = iQ + 2;
                        if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                            int i3 = iQ + 3;
                            int i4 = i3;
                            while (i4 < length) {
                                char cCharAt = str.charAt(i4);
                                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                    break;
                                }
                                i4++;
                            }
                            strSubstring = str.substring(i3, i4);
                        }
                    } catch (Exception unused) {
                    }
                } else if (httpUrl != null && (host = httpUrl.getHost()) != null) {
                    strSubstring = host;
                }
                if (httpUrl != null) {
                    httpUrl.query();
                }
                ArrayList arrayListL = (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
                if (httpUrl != null) {
                    httpUrl.encodedPath();
                }
                if (strSubstring.equals("www.swiggy.com") && arrayListL.size() >= 3 && x.q((String) arrayListL.get(0), b.CITY, true)) {
                    String str2 = (String) CollectionsKt.c0(arrayListL);
                    if (f64240j.a(str2) || y.M(str2)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    public static boolean f(String str) {
        if (str.equals("/auth") || x.x(str, "/order-track", false)) {
            return true;
        }
        if (x.p(str, "-near-me", false)) {
            String strZ = StringsKt.Z(StringsKt.X(str, RemoteSettings.FORWARD_SLASH_STRING), "-near-me");
            List list = f64241k;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (strZ.equalsIgnoreCase((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean g(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        try {
            str.getClass();
            if (x.x(str, "swiggy://", false)) {
                strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(str, "toing://", false)) {
                strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
            String strSubstring = "";
            if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                try {
                    int length = str.length();
                    int iQ = StringsKt.Q(str, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        strSubstring = str.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrl != null && (host = httpUrl.getHost()) != null) {
                strSubstring = host;
            }
            if (httpUrl != null) {
                httpUrl.query();
            }
            if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            String strEncodedPath = httpUrl != null ? httpUrl.encodedPath() : null;
            return strSubstring.equals("www.swiggy.com") && strEncodedPath != null && (f(strEncodedPath) || x.x(strEncodedPath, "/help/conversations", false) || x.x(strEncodedPath, "/invoice/download", false) || strEncodedPath.equals("/my-account/orders") || strEncodedPath.equals("/my-account/payments") || strEncodedPath.equals("/refund-policy"));
        } catch (Exception unused2) {
        }
    }

    public static String h(String str) {
        String string = StringsKt.u0(str).toString();
        String strM0 = StringsKt.m0(string, "?", string);
        String strX0 = StringsKt.x0(StringsKt.m0(strM0, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, strM0), IOUtils.DIR_SEPARATOR_UNIX);
        return StringsKt.l0(strX0, RemoteSettings.FORWARD_SLASH_STRING, strX0);
    }

    public static String i(String str, String str2) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        int iR = StringsKt.R(lowerCase, lowerCase2, 0, false, 6);
        return iR < 0 ? "" : str.substring(0, iR);
    }

    public final void j(String str, LinkedHashMap linkedHashMap) {
        String str2 = (String) linkedHashMap.get("utm_source");
        if (Intrinsics.e(str2, "GooglePlaceOrder")) {
            this.f64242a = "SEO";
            this.f64247g = "landing-event-order-id";
            this.f64246f = "GooglePlaceOrder";
            this.b = str;
            return;
        }
        this.f64242a = str2 == null ? "-" : str2;
        String str3 = (String) linkedHashMap.get("utm_medium");
        if (str3 == null) {
            str3 = "-";
        }
        this.b = str3;
        String str4 = (String) linkedHashMap.get("utm_content");
        if (str4 == null) {
            str4 = "-";
        }
        this.f64244d = str4;
        String str5 = (String) linkedHashMap.get("utm_campaign");
        this.f64243c = str5 != null ? str5 : "-";
        if (Intrinsics.e(str2, "GoogleReserve")) {
            this.f64246f = "google-offer-feed";
        }
    }
}
