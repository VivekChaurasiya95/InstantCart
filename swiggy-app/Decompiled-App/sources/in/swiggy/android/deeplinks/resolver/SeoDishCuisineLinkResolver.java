package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoDishCuisineLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/SeoDishCuisineLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoDishCuisineLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/u", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoDishCuisineLinkResolver implements ISeoDishCuisineLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final u Companion = new u();

    @NotNull
    private static final Regex DISH_CUISINE_RESTAURANTS_PATH_REGEX = new Regex("^/city/[a-z0-9]+(?:-[a-z0-9]+)*/[a-z0-9]+(?:-[a-z0-9]+)*-(?:dish|cuisine)-restaurants/?$", RegexOption.IGNORE_CASE);

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        if (deepLinkString != null && deepLinkString.length() != 0) {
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
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            String strEncodedPath = httpUrlV != null ? httpUrlV.encodedPath() : null;
            if (strSubstring.equals("www.swiggy.com") && strEncodedPath != null && DISH_CUISINE_RESTAURANTS_PATH_REGEX.f(strEncodedPath)) {
                return true;
            }
        }
        return false;
    }
}
