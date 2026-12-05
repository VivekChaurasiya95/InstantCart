package in.swiggy.android.orderdetails.deeplinks.resolver;

import com.airbnb.lottie.compose.a;
import com.bumptech.glide.d;
import com.google.android.play.core.appupdate.b;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.orderdetails.deeplinks.resolver.interfaces.IOrderDetailLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lin/swiggy/android/orderdetails/deeplinks/resolver/OrderDetailLinkResolver;", "Lin/swiggy/android/orderdetails/deeplinks/resolver/interfaces/IOrderDetailLinkResolver;", "<init>", "()V", "resolve", "", "deepLinkString", "", "orderdetails"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailLinkResolver implements IOrderDetailLinkResolver {
    public static final int $stable = 0;

    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        String strSubstring;
        List<String> listPathSegments;
        if (deepLinkString != null) {
            if (x.x(deepLinkString, "swiggy://", false)) {
                strT = x.t(deepLinkString, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(deepLinkString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(deepLinkString, "toing://", false)) {
                strT = x.t(deepLinkString, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(deepLinkString, "instamart://", false) ? x.t(deepLinkString, "instamart://", "https://www.swiggy.com/", false) : deepLinkString;
            }
            HttpUrl httpUrlV = a.v(strT, HttpUrl.INSTANCE);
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
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("id") : null;
            if (strQueryParameter == null) {
                strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("order_id") : null;
                if (strQueryParameter == null) {
                    strQueryParameter = "";
                }
            }
            String strQueryParameter2 = httpUrlV != null ? httpUrlV.queryParameter("tenant") : null;
            String str = strQueryParameter2 != null ? strQueryParameter2 : "";
            boolean z = strSubstring.equals("order-detail") || strSubstring.equals("order-details");
            if (!d.a0(strSubstring) && z && b.v0(strQueryParameter) && b.v0(str)) {
                return true;
            }
        }
        return false;
    }
}
