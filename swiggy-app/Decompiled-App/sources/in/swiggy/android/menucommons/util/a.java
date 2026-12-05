package in.swiggy.android.menucommons.util;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.menucommons.generator.b;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    public static String a(String str, MenuScrollConfig menuScrollConfig, CTA cta, b bVar, RestaurantEntity restaurantEntity, Map map) {
        String type;
        String strT;
        String strSubstring;
        List<String> listPathSegments;
        str.getClass();
        bVar.getClass();
        restaurantEntity.getClass();
        if (cta == null || (type = cta.getType()) == null) {
            type = "deeplink";
        }
        String link = null;
        String link2 = cta != null ? cta.getLink() : null;
        String str2 = link2 == null ? "" : link2;
        boolean z = false;
        if (x.x(str2, "swiggy://", false)) {
            strT = x.t(str2, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str2, "toing://", false)) {
            strT = x.t(str2, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str2, "instamart://", false) ? x.t(str2, "instamart://", "https://www.swiggy.com/", false) : str2;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str2, "swiggy://", false) || x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str2, "instamart://", false) || x.x(str2, "swiggydiners://", false) || x.x(str2, "toing://", false)) {
            try {
                int length = str2.length();
                int iQ = StringsKt.Q(str2, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str2.charAt(iQ + 1) == '/' && str2.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str2.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str2.substring(i3, i4);
                } else {
                    strSubstring = "";
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
            strSubstring = "";
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        boolean zEquals = (link2 == null || StringsKt.T(link2)) ? true : strSubstring.equals("menu");
        if (menuScrollConfig != null && menuScrollConfig.getDisableScroll()) {
            z = true;
        }
        if (type.equalsIgnoreCase("deeplink") && zEquals && !z) {
            Map linkedHashMap = map == null ? new LinkedHashMap() : map;
            linkedHashMap.put("menu_item_id", str);
            linkedHashMap.put("menu_scroll_identifier_id", menuScrollConfig != null ? menuScrollConfig.getScrollIdentifier() : null);
            link = b.a(new in.swiggy.android.menucommons.generator.a(restaurantEntity, linkedHashMap), cta != null ? cta.getLink() : null);
        } else if (cta != null) {
            link = cta.getLink();
        }
        return link == null ? "" : link;
    }
}
