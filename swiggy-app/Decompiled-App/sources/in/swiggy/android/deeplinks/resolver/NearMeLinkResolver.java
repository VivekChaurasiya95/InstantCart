package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.INearMeLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/NearMeLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/INearMeLinkResolver;", "<init>", "()V", "", "path", "", "containsDishOrCuisine", "(Ljava/lang/String;)Z", "deepLinkString", "resolve", "Companion", "in/swiggy/android/deeplinks/resolver/p", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearMeLinkResolver implements INearMeLinkResolver {
    public static final int $stable = 0;

    @NotNull
    private static final String CUISINE_PATTERN = "-cuisine-";

    @NotNull
    public static final p Companion = new p();

    @NotNull
    private static final String DISH_PATTERN = "-dish-";

    @NotNull
    private static final String EXPLORE = "explore";

    @NotNull
    private static final String NEAR_ME_SUFFIX = "-near-me";

    @NotNull
    private static final String TAG = "NearMeLinkResolver";

    @NotNull
    private static final String WEB_HOST = "www.swiggy.com";

    private final boolean containsDishOrCuisine(String path) {
        return (StringsKt.K(path, DISH_PATTERN, true) || StringsKt.K(path, CUISINE_PATTERN, true)) && kotlin.text.x.p(path, NEAR_ME_SUFFIX, false);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        if (deepLinkString != null) {
            try {
                if (kotlin.text.x.x(deepLinkString, "swiggy://", false)) {
                    strT = kotlin.text.x.t(deepLinkString, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = kotlin.text.x.t(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(deepLinkString, "toing://", false)) {
                    strT = kotlin.text.x.t(deepLinkString, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT = kotlin.text.x.x(deepLinkString, "instamart://", false) ? kotlin.text.x.t(deepLinkString, "instamart://", "https://www.swiggy.com/", false) : deepLinkString;
                }
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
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
                if (strEncodedPath != null) {
                    boolean zContainsDishOrCuisine = containsDishOrCuisine(strEncodedPath);
                    if (com.bumptech.glide.d.e0(strSubstring) && strSubstring.equals(WEB_HOST) && zContainsDishOrCuisine) {
                        return true;
                    }
                    if (com.bumptech.glide.d.e0(strSubstring) && strSubstring.equals(WEB_HOST) && kotlin.text.x.p(strEncodedPath, NEAR_ME_SUFFIX, false)) {
                        return true;
                    }
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
        }
        return false;
    }
}
