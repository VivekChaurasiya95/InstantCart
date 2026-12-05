package in.swiggy.android.menupage.deeplinks.resolver;

import com.airbnb.lottie.compose.a;
import com.bumptech.glide.d;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dodigitalmenu.deeplink.DineoutDigitalMenuResolver;
import in.swiggy.android.menupage.deeplinks.resolver.interfaces.IRestLinkResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lin/swiggy/android/menupage/deeplinks/resolver/RestLinkResolver;", "Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IRestLinkResolver;", "<init>", "()V", "resolve", "", "deepLinkString", "", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestLinkResolver implements IRestLinkResolver {
    public static final int $stable = 0;

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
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
            String strSubstring = "";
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
            if (!arrayListL.isEmpty()) {
                Iterator it = arrayListL.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e((String) it.next(), "dineout")) {
                    }
                }
                if (d.a0(strSubstring)) {
                }
            } else if ((d.a0(strSubstring) && strSubstring.equals("restaurants") && arrayListL.size() >= 1) || ((arrayListL.size() >= 2 && (StringsKt.K((CharSequence) arrayListL.get(0), "restaurants", false) || (StringsKt.K((CharSequence) arrayListL.get(0), "menu", false) && !Intrinsics.e(arrayListL.get(0), DineoutDigitalMenuResolver.DINEOUT_MENU_WEB_PATH)))) || (arrayListL.size() >= 3 && StringsKt.K((CharSequence) arrayListL.get(0), "direct", false) && StringsKt.K((CharSequence) arrayListL.get(1), "brand", false)))) {
                return true;
            }
        }
        return false;
    }
}
