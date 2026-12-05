package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplink.IDeepLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/InstamartWebLinkResolver;", "Lin/swiggy/android/deeplink/IDeepLinkResolver;", "<init>", "()V", "", "host", "", "isInstamartDotInHost", "(Ljava/lang/String;)Z", "deepLinkString", "resolve", "Companion", "in/swiggy/android/deeplinks/resolver/m", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartWebLinkResolver implements IDeepLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final m Companion = new m();

    @NotNull
    private static final String INSTAMART_IN_HOST = "instamart.in";

    @NotNull
    private static final String INSTAMART_IN_WWW_HOST = "www.instamart.in";

    private final boolean isInstamartDotInHost(String host) {
        return kotlin.text.x.q(host, INSTAMART_IN_HOST, true) || kotlin.text.x.q(host, INSTAMART_IN_WWW_HOST, true);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        if (deepLinkString != null) {
            String strT2 = kotlin.text.x.t(deepLinkString, "instamart://", "swiggy://", false);
            if (kotlin.text.x.x(strT2, "swiggy://", false)) {
                strT = kotlin.text.x.t(strT2, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(strT2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(strT2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(strT2, "toing://", false)) {
                strT = kotlin.text.x.t(strT2, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = kotlin.text.x.x(strT2, "instamart://", false) ? kotlin.text.x.t(strT2, "instamart://", "https://www.swiggy.com/", false) : strT2;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            String strSubstring = "";
            if (kotlin.text.x.x(strT2, "swiggy://", false) || kotlin.text.x.x(strT2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strT2, "instamart://", false) || kotlin.text.x.x(strT2, "swiggydiners://", false) || kotlin.text.x.x(strT2, "toing://", false)) {
                try {
                    int length = strT2.length();
                    int iQ = StringsKt.Q(strT2, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && strT2.charAt(iQ + 1) == '/' && strT2.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = strT2.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        strSubstring = strT2.substring(i3, i4);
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
            if (!StringsKt.K(deepLinkString, "stores/go", false) && !StringsKt.K(deepLinkString, "instamart/reels", false) && !StringsKt.K(deepLinkString, "/instamart/loader", false)) {
                boolean zIsInstamartDotInHost = isInstamartDotInHost(strSubstring);
                if (!com.bumptech.glide.d.a0(strSubstring) && strSubstring.equals("stores")) {
                    return true;
                }
                String str = (String) CollectionsKt.firstOrNull(arrayListL);
                if (Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, "stores", false)) : null, Boolean.TRUE) || zIsInstamartDotInHost) {
                    return true;
                }
            }
        }
        return false;
    }
}
