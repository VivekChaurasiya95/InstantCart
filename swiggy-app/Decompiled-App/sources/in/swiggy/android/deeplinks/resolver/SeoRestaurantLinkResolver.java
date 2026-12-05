package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoRestaurantLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/SeoRestaurantLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoRestaurantLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/v", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoRestaurantLinkResolver implements ISeoRestaurantLinkResolver {
    public static final int $stable = 0;

    @NotNull
    private static final String DINEOUT = "dineout";

    @NotNull
    private static final String ORDER_ONLINE_PATH_SEGMENT = "order-online";

    @NotNull
    private static final String ORDER_ONLINE_SUFFIX = "-order-online";

    @NotNull
    public static final v Companion = new v();

    @NotNull
    private static final Regex REST_ID_REGEX = new Regex("-rest\\d+");

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        String strX0;
        List<String> listPathSegments;
        String host;
        if (deepLinkString != null) {
            if (kotlin.text.x.x(deepLinkString, "swiggy://", false)) {
                strT = kotlin.text.x.t(deepLinkString, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(deepLinkString, "toing://", false)) {
                strT = kotlin.text.x.t(deepLinkString, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = kotlin.text.x.x(deepLinkString, "instamart://", false) ? kotlin.text.x.t(deepLinkString, "instamart://", "https://www.swiggy.com/", false) : deepLinkString;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            String strSubstring = "";
            if (kotlin.text.x.x(deepLinkString, "swiggy://", false) || kotlin.text.x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(deepLinkString, "instamart://", false) || kotlin.text.x.x(deepLinkString, "swiggydiners://", false) || kotlin.text.x.x(deepLinkString, "toing://", false)) {
                try {
                    int length = deepLinkString.length();
                    int iQ = StringsKt.Q(deepLinkString, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && deepLinkString.charAt(iQ + 1) == '/' && deepLinkString.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = deepLinkString.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        strSubstring = deepLinkString.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                strSubstring = host;
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            if (strSubstring.equals("www.swiggy.com")) {
                String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("category") : null;
                if ((strQueryParameter == null || (strX0 = StringsKt.x0(strQueryParameter, IOUtils.DIR_SEPARATOR_UNIX)) == null || !strX0.equalsIgnoreCase(DINEOUT)) && arrayListL.size() >= 3 && kotlin.text.x.q((String) arrayListL.get(0), in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, true) && ((CharSequence) arrayListL.get(1)).length() > 0) {
                    String str = (String) CollectionsKt.c0(arrayListL);
                    if (com.google.android.gms.ads.y.M(str) && !str.equalsIgnoreCase(ORDER_ONLINE_PATH_SEGMENT) && !kotlin.text.x.p(str, ORDER_ONLINE_SUFFIX, true) && !REST_ID_REGEX.a(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
