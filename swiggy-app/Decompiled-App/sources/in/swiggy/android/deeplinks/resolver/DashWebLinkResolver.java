package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.interfaces.IDashWebLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DashWebLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDashWebLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/InstamartWebLinkResolver;", "instamartWebLinkResolver", "Lin/swiggy/android/deeplinks/resolver/GenieWebLinkResolver;", "genieWebLinkResolver", "Lin/swiggy/android/differentialapps/b;", "differentialAppExperienceProvider", "<init>", "(Lin/swiggy/android/deeplinks/resolver/InstamartWebLinkResolver;Lin/swiggy/android/deeplinks/resolver/GenieWebLinkResolver;Lin/swiggy/android/differentialapps/b;)V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/deeplinks/resolver/InstamartWebLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/GenieWebLinkResolver;", "Lin/swiggy/android/differentialapps/b;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashWebLinkResolver implements IDashWebLinkResolver {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.differentialapps.b differentialAppExperienceProvider;

    @NotNull
    private final GenieWebLinkResolver genieWebLinkResolver;

    @NotNull
    private final InstamartWebLinkResolver instamartWebLinkResolver;

    public DashWebLinkResolver(@NotNull InstamartWebLinkResolver instamartWebLinkResolver, @NotNull GenieWebLinkResolver genieWebLinkResolver, @NotNull in.swiggy.android.differentialapps.b bVar) {
        instamartWebLinkResolver.getClass();
        genieWebLinkResolver.getClass();
        bVar.getClass();
        this.instamartWebLinkResolver = instamartWebLinkResolver;
        this.genieWebLinkResolver = genieWebLinkResolver;
        this.differentialAppExperienceProvider = bVar;
    }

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
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            if (com.bumptech.glide.d.a0(strSubstring) || !strSubstring.equals("insanelygood")) {
                this.differentialAppExperienceProvider.getClass();
                if (this.instamartWebLinkResolver.resolve(deepLinkString) || this.genieWebLinkResolver.resolve(deepLinkString)) {
                    return true;
                }
            }
        }
        return false;
    }
}
