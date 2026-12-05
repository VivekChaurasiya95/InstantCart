package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.interfaces.IAppLinkResolver;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/AppLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IAppLinkResolver;", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "<init>", "(Lin/swiggy/android/commons/utils/a;)V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/commons/utils/a;", "getAppBuildDetails", "()Lin/swiggy/android/commons/utils/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppLinkResolver implements IAppLinkResolver {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    public AppLinkResolver(@NotNull in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    @NotNull
    public final in.swiggy.android.commons.utils.a getAppBuildDetails() {
        return this.appBuildDetails;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x01b6 A[RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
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
            if (!com.bumptech.glide.d.a0(strSubstring)) {
                switch (strSubstring.hashCode()) {
                    case -1274492040:
                        if (strSubstring.equals("filter")) {
                            return true;
                        }
                        break;
                    case -1183699191:
                        if (strSubstring.equals("invite")) {
                            return true;
                        }
                        break;
                    case -1019793001:
                        if (strSubstring.equals("offers")) {
                            return true;
                        }
                        break;
                    case -858742088:
                        if (strSubstring.equals("file_storage")) {
                            return true;
                        }
                        break;
                    case -513725238:
                        if (strSubstring.equals("paymentModes")) {
                            return true;
                        }
                        break;
                    case -309425751:
                        if (strSubstring.equals("profile")) {
                            return true;
                        }
                        break;
                    case 110621003:
                        if (strSubstring.equals("track")) {
                            if (androidx.transition.h.N(httpUrlV != null ? httpUrlV.queryParameter("ordId") : null) || arrayListL.size() >= 1) {
                                return true;
                            }
                        }
                        break;
                    case 156303701:
                        if (strSubstring.equals("toing_referral")) {
                            return true;
                        }
                        break;
                    case 586052842:
                        if (strSubstring.equals(CTAData.TYPE_FAVORITES)) {
                            return true;
                        }
                        break;
                    case 983597686:
                        if (strSubstring.equals("ratings")) {
                            return androidx.transition.h.N(httpUrlV != null ? httpUrlV.queryParameter("order_id") : null);
                        }
                        break;
                    case 1382682413:
                        if (strSubstring.equals("payments")) {
                            return true;
                        }
                        break;
                    case 1434631203:
                        if (strSubstring.equals("settings")) {
                            return true;
                        }
                        break;
                    case 1671642405:
                        if (strSubstring.equals(CTAData.TYPE_HIDDEN)) {
                            return true;
                        }
                        break;
                    case 1768899832:
                        if (strSubstring.equals("referrerLanding")) {
                            return true;
                        }
                        break;
                    case 1946608069:
                        if (strSubstring.equals("super-landing")) {
                            return true;
                        }
                        break;
                    case 1963382620:
                        if (strSubstring.equals("new_referral")) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }
}
