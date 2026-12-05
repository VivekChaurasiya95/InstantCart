package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoWebLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/SeoWebLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoWebLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "path", "isFoodHomeRedirect", "isAccountRedirect", "Companion", "in/swiggy/android/deeplinks/resolver/x", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoWebLinkResolver implements ISeoWebLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final x Companion = new x();

    @NotNull
    private static final String PATH_AUTH = "/auth";

    @NotNull
    private static final String PATH_HELP_CONVERSATIONS = "/help/conversations";

    @NotNull
    private static final String PATH_INVOICE_DOWNLOAD = "/invoice/download";

    @NotNull
    private static final String PATH_MY_ACCOUNT_ORDERS = "/my-account/orders";

    @NotNull
    private static final String PATH_MY_ACCOUNT_PAYMENTS = "/my-account/payments";

    @NotNull
    private static final String PATH_REFUND_POLICY = "/refund-policy";

    @NotNull
    private static final String TAG = "SeoWebLinkResolver";

    public final boolean isAccountRedirect(@NotNull String path) {
        path.getClass();
        return kotlin.text.x.x(path, PATH_HELP_CONVERSATIONS, false) || kotlin.text.x.x(path, PATH_INVOICE_DOWNLOAD, false) || path.equals(PATH_MY_ACCOUNT_ORDERS) || path.equals(PATH_MY_ACCOUNT_PAYMENTS) || path.equals(PATH_REFUND_POLICY);
    }

    public final boolean isFoodHomeRedirect(@NotNull String path) {
        path.getClass();
        return Intrinsics.e(path, PATH_AUTH);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        if (deepLinkString != null && deepLinkString.length() != 0) {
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
                if (strEncodedPath != null && !com.bumptech.glide.d.a0(strSubstring) && strSubstring.equals("www.swiggy.com") && (isFoodHomeRedirect(strEncodedPath) || isAccountRedirect(strEncodedPath))) {
                    return true;
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
        }
        return false;
    }
}
