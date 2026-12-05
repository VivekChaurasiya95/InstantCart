package in.swiggy.android.menupage.deeplinks.resolver;

import androidx.transition.h;
import com.airbnb.lottie.compose.a;
import com.bumptech.glide.d;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.menupage.deeplinks.resolver.interfaces.IMenuLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/menupage/deeplinks/resolver/MenuLinkResolver;", "Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IMenuLinkResolver;", "Lin/swiggy/android/differentialapps/b;", "differentialAppExperienceProvider", "<init>", "(Lin/swiggy/android/differentialapps/b;)V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/differentialapps/b;", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuLinkResolver implements IMenuLinkResolver {
    public static final int $stable = 8;

    @NotNull
    private final b differentialAppExperienceProvider;

    public MenuLinkResolver(@NotNull b bVar) {
        bVar.getClass();
        this.differentialAppExperienceProvider = bVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        this.differentialAppExperienceProvider.getClass();
        if (deepLinkString == null) {
            return false;
        }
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
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        if (d.a0(strSubstring) || !strSubstring.equals("menu")) {
            return false;
        }
        if (!h.N(httpUrlV != null ? httpUrlV.queryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID) : null)) {
            if (!h.N(httpUrlV != null ? httpUrlV.queryParameter("restSlug") : null)) {
                if (!h.N(httpUrlV != null ? httpUrlV.queryParameter("brand_id") : null)) {
                    return false;
                }
            }
        }
        return true;
    }
}
