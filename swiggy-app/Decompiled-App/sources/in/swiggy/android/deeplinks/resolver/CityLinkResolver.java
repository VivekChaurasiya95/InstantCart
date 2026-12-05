package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.ICityLinkResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/CityLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICityLinkResolver;", "<init>", "()V", "cities", "", "", "getCities", "()Ljava/util/Set;", "cities$delegate", "Lkotlin/Lazy;", "resolve", "", "deepLinkString", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CityLinkResolver implements ICityLinkResolver {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: cities$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cities = LazyKt.lazy(new in.swiggy.android.commons.utils.q(16));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set cities_delegate$lambda$0() {
        return kotlin.collections.x.U(new String[]{"bangalore", "gurgaon", "hyderabad", "delhi", "mumbai", "pune", "kolkata", "chennai", "ahmedabad", "chandigarh", "jaipur", "coimbatore", "kochi", "nagpur", "indore", "lucknow", "vadodara", "guwahati", "vizag", "surat", "dehradun"});
    }

    private final Set<String> getCities() {
        return (Set) this.cities.getF87262a();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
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
                        deepLinkString.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null) {
                httpUrlV.getHost();
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            if (arrayListL.size() >= 2) {
                Set<String> cities = getCities();
                String str = (String) arrayListL.get(0);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                if (cities.contains(lowerCase) && com.google.android.gms.ads.y.M((String) arrayListL.get(1))) {
                    return true;
                }
            }
        }
        return false;
    }
}
