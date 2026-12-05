package in.swiggy.android.compose.screen.host;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 {
    public final Map A;
    public final String B;
    public final String C;
    public final String D;
    public final boolean E;
    public final FlowContext F;
    public final long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f35032a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f35040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f35041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f35042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThemeColorMode f35043m;
    public final Parcelable n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final String v;
    public final String w;
    public final boolean x;
    public final String y;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227  */
    public i3(Bundle bundle) {
        Map map;
        Long lS0;
        String str;
        Object failure;
        String strT;
        Set<String> setQueryParameterNames;
        List<String> listPathSegments;
        this.f35032a = bundle;
        this.b = Intrinsics.e(bundle.getString("show_location", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true");
        this.f35033c = bundle.getString("header_title");
        this.f35034d = bundle.getString("id");
        this.f35035e = bundle.getString("collection_id");
        this.f35036f = bundle.getString("category");
        this.f35037g = bundle.getBoolean("is_collection_deeplink");
        this.f35038h = bundle.getBoolean("is_landing_page");
        this.f35039i = bundle.getBoolean("is_favourites");
        this.f35040j = bundle.getBoolean("fetch_hidden");
        this.f35041k = bundle.getString("layout_type");
        String string = bundle.getString(CollectionLinkProcessor.THEME);
        this.f35042l = string;
        this.f35043m = kotlin.text.x.q(string, "gourmet_dark", true) ? ThemeColorMode.GourmetDark : ThemeColorMode.Light;
        this.n = bundle.getParcelable("request_body");
        bundle.getBoolean("launched_from_deeplink_activity");
        this.o = bundle.getString("source_page");
        this.p = bundle.getString("source_widget_type");
        this.q = bundle.getString("source_banner_id");
        String string2 = bundle.getString("launchReferrer");
        this.r = string2 == null ? "" : string2;
        this.s = bundle.getBoolean("IS_LAUNCHED_FROM_HOME");
        this.t = bundle.getBoolean("showAsRootController");
        this.v = bundle.getString("redirectionLink");
        this.w = bundle.getString("bg_color");
        this.x = kotlin.text.x.q(bundle.getString("IS_HALF_CARD_OPEN", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "True", true);
        kotlin.text.x.q(bundle.getString("type", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "tabbed_view", true);
        this.y = bundle.getString("landing_deeplink_tags");
        String string3 = bundle.getString("deeplink");
        this.z = string3;
        boolean z = false;
        FlowContext flowContext = null;
        if (string3 == null) {
            map = null;
        } else {
            string3 = StringsKt.T(string3) ? null : string3;
            if (string3 != null) {
                try {
                    kotlin.k kVar = Result.b;
                    if (kotlin.text.x.x(string3, "swiggy://", false)) {
                        strT = kotlin.text.x.t(string3, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(string3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = kotlin.text.x.t(string3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(string3, "toing://", false)) {
                        strT = kotlin.text.x.t(string3, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = kotlin.text.x.x(string3, "instamart://", false) ? kotlin.text.x.t(string3, "instamart://", "https://www.swiggy.com/", false) : string3;
                    }
                    HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                    if (kotlin.text.x.x(string3, "swiggy://", false) || kotlin.text.x.x(string3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(string3, "instamart://", false) || kotlin.text.x.x(string3, "swiggydiners://", false) || kotlin.text.x.x(string3, "toing://", false)) {
                        try {
                            int length = string3.length();
                            int iQ = StringsKt.Q(string3, ':', 0, 6);
                            int i2 = iQ + 2;
                            if (length > i2 && string3.charAt(iQ + 1) == '/' && string3.charAt(i2) == '/') {
                                int i3 = iQ + 3;
                                int i4 = i3;
                                while (i4 < length) {
                                    char cCharAt = string3.charAt(i4);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                                string3.substring(i3, i4);
                            }
                        } catch (Exception unused) {
                        }
                    } else if (httpUrl != null) {
                        httpUrl.getHost();
                    }
                    if (httpUrl != null) {
                        httpUrl.query();
                    }
                    if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                        kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrl != null) {
                        httpUrl.encodedPath();
                    }
                    if (httpUrl == null || (setQueryParameterNames = httpUrl.queryParameterNames()) == null) {
                        failure = null;
                    } else {
                        Set<String> set = setQueryParameterNames;
                        int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(set, 10));
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
                        for (Object obj : set) {
                            String str2 = (String) obj;
                            str2.getClass();
                            String strQueryParameter = httpUrl.queryParameter(str2);
                            if (strQueryParameter == null) {
                                strQueryParameter = "";
                            }
                            linkedHashMap.put(obj, strQueryParameter);
                        }
                        boolean zIsEmpty = linkedHashMap.isEmpty();
                        failure = linkedHashMap;
                        if (zIsEmpty) {
                            failure = null;
                        }
                    }
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                kotlin.k kVar3 = Result.b;
                map = (Map) (failure instanceof Result.Failure ? null : failure);
            } else {
                map = null;
            }
        }
        this.A = map;
        if (map != null && (str = (String) map.get("headerAppearance")) != null && str.equalsIgnoreCase("headerlessDarkIcons")) {
            z = true;
        }
        this.u = !z;
        this.B = this.f35032a.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        this.f35032a.getString("menu_item_id");
        this.C = this.f35032a.getString("bl_id");
        this.D = this.f35032a.getString("page_type");
        this.f35032a.getString("aan");
        this.E = this.f35032a.getBoolean("collectionComparisonChrome", true);
        String string4 = this.f35032a.getString("delivery_date");
        this.G = (string4 == null || (lS0 = StringsKt.s0(10, string4)) == null) ? 0L : lS0.longValue();
        String string5 = this.f35032a.getString("flow");
        if (string5 != null) {
            long j2 = this.f35032a.getLong("start_time");
            long j3 = this.f35032a.getLong("end_time");
            Bundle bundle2 = this.f35032a;
            bundle2 = bundle2.containsKey("offset_time") ? bundle2 : null;
            flowContext = new FlowContext(string5, j2, j3, bundle2 != null ? Long.valueOf(bundle2.getLong("offset_time")) : null);
        }
        this.F = flowContext;
    }
}
