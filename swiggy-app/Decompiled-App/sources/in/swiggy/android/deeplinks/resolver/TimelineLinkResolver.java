package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.ITimelineLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/TimelineLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ITimelineLinkResolver;", "<init>", "()V", "resolve", "", "deepLinkString", "", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimelineLinkResolver implements ITimelineLinkResolver {
    public static final int $stable = 0;

    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        String strSubstring;
        List<String> listPathSegments;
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
            String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("orderJobId") : null;
            String str = strQueryParameter != null ? strQueryParameter : "";
            if (((!com.bumptech.glide.d.a0(strSubstring) && strSubstring.equals("timeline")) || (arrayListL.size() >= 1 && StringsKt.K((CharSequence) arrayListL.get(0), "timeline", false))) && com.bumptech.glide.d.e0(str)) {
                return true;
            }
        }
        return false;
    }
}
