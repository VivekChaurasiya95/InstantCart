package in.swiggy.android.dodigitalmenu.deeplink;

import android.net.Uri;
import com.bumptech.glide.d;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dodigitalmenu/deeplink/DineoutDigitalMenuResolver;", "Lin/swiggy/android/dodigitalmenu/deeplink/IDineoutDigitalMenuResolver;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "deepLinkString", "", "isDineoutDigitalMenuCustomScheme", "(Landroid/net/Uri;Ljava/lang/String;)Z", "isDineoutMenuWebUrl", "(Ljava/lang/String;)Z", "resolve", "Companion", "in/swiggy/android/dodigitalmenu/deeplink/a", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutDigitalMenuResolver implements IDineoutDigitalMenuResolver {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public static final String DINEOUT_MENU_WEB_PATH = "dineout-menu";

    @NotNull
    public static final String SWIGGY_DINNER_DEEPLINK_PREFIX = "swiggydiners://";

    @NotNull
    private static final String TAG = "DineoutDigitalMenuResolver";

    private final boolean isDineoutDigitalMenuCustomScheme(Uri uri, String deepLinkString) {
        String authority = uri != null ? uri.getAuthority() : null;
        boolean zX = x.x(deepLinkString, "swiggydiners://", false);
        List<String> pathSegments = uri != null ? uri.getPathSegments() : null;
        if (pathSegments == null || !(!pathSegments.isEmpty()) || !zX || !Intrinsics.e(authority, "digital-menu")) {
            if (zX && Intrinsics.e(authority, "dm_v2")) {
                if (Intrinsics.e(pathSegments != null ? (String) CollectionsKt.firstOrNull(pathSegments) : null, "category")) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    private final boolean isDineoutMenuWebUrl(String deepLinkString) {
        String strT;
        String strSubstring;
        List<String> listPathSegments;
        deepLinkString.getClass();
        if (x.x(deepLinkString, "swiggy://", false)) {
            strT = x.t(deepLinkString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(deepLinkString, "toing://", false)) {
            strT = x.t(deepLinkString, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(deepLinkString, "instamart://", false) ? x.t(deepLinkString, "instamart://", "https://www.swiggy.com/", false) : deepLinkString;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(deepLinkString, "swiggy://", false) || x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(deepLinkString, "instamart://", false) || x.x(deepLinkString, "swiggydiners://", false) || x.x(deepLinkString, "toing://", false)) {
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
        ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        String str = (String) (arrayListL.size() > 0 ? arrayListL.get(0) : "");
        return (d.a0(strSubstring) || d.a0(str) || !strSubstring.equals("www.swiggy.com") || !Intrinsics.e(str, DINEOUT_MENU_WEB_PATH) || d.a0((String) (1 < arrayListL.size() ? arrayListL.get(1) : "")) || d.a0((String) (2 < arrayListL.size() ? arrayListL.get(2) : ""))) ? false : true;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                if (deepLinkString.length() != 0) {
                    return isDineoutDigitalMenuCustomScheme(Uri.parse(deepLinkString), deepLinkString) || isDineoutMenuWebUrl(deepLinkString);
                }
            } catch (Exception e2) {
                w.l(TAG, e2);
            }
        }
        return false;
    }
}
