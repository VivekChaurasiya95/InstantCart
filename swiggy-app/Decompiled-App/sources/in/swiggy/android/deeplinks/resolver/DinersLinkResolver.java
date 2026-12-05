package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersLinkResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u000fJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R(\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010*\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DinersLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersLinkResolver;", "Lin/swiggy/android/differentialapps/b;", "differentialAppExperienceProvider", "<init>", "(Lin/swiggy/android/differentialapps/b;)V", "", "", "pathSegments", "deepLinkString", "", "isValidSwiggyDeepLink", "(Ljava/util/List;Ljava/lang/String;)Z", PaymentConstants.URL, "isValidDineoutShellDeepLink", "(Ljava/lang/String;)Z", "navigateToRnBookings", "()Z", "navigateToRnGalleryPage", "Landroid/net/Uri;", "uri", "navigateToRnDealCart", "(Landroid/net/Uri;)Z", "deepLink", "navigateToRnCart", "navigateToRn", "isDineoutRxUrl", "isBookingListUrl", "isCameraScreenUrl", "isGalleryPageUrl", "resolve", "Lin/swiggy/android/differentialapps/b;", "getDifferentialAppExperienceProvider", "()Lin/swiggy/android/differentialapps/b;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "getFeatureFlags", "()Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "setFeatureFlags", "(Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", "getFeatureFlags$annotations", "()V", "Ldagger/a;", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "Ldagger/a;", "getAppBuildDetails", "()Ldagger/a;", "setAppBuildDetails", "(Ldagger/a;)V", "Companion", "in/swiggy/android/deeplinks/resolver/i", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersLinkResolver implements IDinersLinkResolver {
    public static final int $stable = 8;

    @NotNull
    public static final i Companion = new i();

    @NotNull
    public static final String SWIGGY_DINEOUT_LEGACY_APP_URL = "https://www.dineout.co.in/";

    @NotNull
    public static final String SWIGGY_DINEOUT_LEGACY_PATH = "dineout://";

    @NotNull
    public static final String SWIGGY_DINEOUT_PATH = "swiggy-dineout";

    @NotNull
    public static final String SWIGGY_DINERS_PATH = "swiggy-diners";

    @NotNull
    public static final String SWIGGY_DINNER_DEEPLINK_PREFIX = "swiggydiners://";

    @NotNull
    public static final String TAG = "DinersLinkResolver";
    public dagger.a appBuildDetails;

    @NotNull
    private final in.swiggy.android.differentialapps.b differentialAppExperienceProvider;
    public IFeatureFlags featureFlags;

    public DinersLinkResolver(@NotNull in.swiggy.android.differentialapps.b bVar) {
        bVar.getClass();
        this.differentialAppExperienceProvider = bVar;
    }

    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    private final boolean isBookingListUrl(String url) {
        return url != null && kotlin.text.x.x(url, "swiggydiners://", false) && StringsKt.K(url, "swiggydiners://bookings", false);
    }

    private final boolean isCameraScreenUrl(String url) {
        return url != null && kotlin.text.x.x(url, "swiggy.onelink.me", false) && StringsKt.K(url, "swiggydiners://cart", false);
    }

    private final boolean isDineoutRxUrl(String url) {
        return kotlin.text.x.x(url, "https://www.swiggy.com/restaurants", false) && StringsKt.K(url, "/dineout", false);
    }

    private final boolean isGalleryPageUrl(String url) {
        if (url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        return Intrinsics.e(uri.getScheme(), "swiggydiners://") && Intrinsics.e(uri.getPathSegments().get(0), "gallery");
    }

    private final boolean isValidDineoutShellDeepLink(String url) {
        return com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) getAppBuildDetails().get())).a()) && (kotlin.text.x.x(url, SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(url, SWIGGY_DINEOUT_LEGACY_APP_URL, false));
    }

    private final boolean isValidSwiggyDeepLink(List<String> pathSegments, String deepLinkString) {
        return (!pathSegments.isEmpty() && (Intrinsics.e(pathSegments.get(0), SWIGGY_DINERS_PATH) || Intrinsics.e(pathSegments.get(0), SWIGGY_DINEOUT_PATH))) || kotlin.text.x.x(deepLinkString, "swiggydiners://", false) || isDineoutRxUrl(deepLinkString) || isBookingListUrl(deepLinkString) || isGalleryPageUrl(deepLinkString) || isCameraScreenUrl(deepLinkString) || isValidDineoutShellDeepLink(deepLinkString);
    }

    private final boolean navigateToRn(Uri uri) {
        String queryParameter = uri.getQueryParameter("isExpressPayment");
        if (!(queryParameter != null ? Boolean.parseBoolean(queryParameter) : false)) {
            return false;
        }
        in.swiggy.android.commons.utils.c.H(getFeatureFlags());
        return true;
    }

    private final boolean navigateToRnBookings() {
        in.swiggy.android.commons.utils.c.E(getFeatureFlags());
        return true;
    }

    private final boolean navigateToRnCart(String deepLink) {
        List<String> pathSegments = Uri.parse(deepLink).getPathSegments();
        pathSegments.getClass();
        if (!isValidSwiggyDeepLink(pathSegments, deepLink)) {
            return false;
        }
        in.swiggy.android.commons.utils.c.D(getFeatureFlags());
        return true;
    }

    private final boolean navigateToRnDealCart(Uri uri) {
        in.swiggy.android.commons.utils.c.J(getFeatureFlags(), uri);
        return true;
    }

    private final boolean navigateToRnGalleryPage() {
        in.swiggy.android.commons.utils.c.F(getFeatureFlags());
        return true;
    }

    @NotNull
    public final dagger.a getAppBuildDetails() {
        dagger.a aVar = this.appBuildDetails;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.differentialapps.b getDifferentialAppExperienceProvider() {
        return this.differentialAppExperienceProvider;
    }

    @NotNull
    public final IFeatureFlags getFeatureFlags() {
        IFeatureFlags iFeatureFlags = this.featureFlags;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                if (deepLinkString.length() != 0 && !kotlin.text.x.x(deepLinkString, "swiggy://", false)) {
                    this.differentialAppExperienceProvider.getClass();
                    Uri uri = Uri.parse(deepLinkString);
                    String authority = uri.getAuthority();
                    List<String> pathSegments = uri.getPathSegments();
                    if (authority != null && authority.length() != 0) {
                        switch (authority.hashCode()) {
                            case -2011237166:
                                if (authority.equals("deal-detail")) {
                                    if (!navigateToRnDealCart(uri)) {
                                        return true;
                                    }
                                }
                                pathSegments.getClass();
                                return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                            case -1813806646:
                                if (!authority.equals("buydealreview")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                if (!navigateToRnDealCart(uri)) {
                                    return true;
                                }
                                break;
                            case -1298275357:
                                if (!authority.equals("entity")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case -473945353:
                                if (!authority.equals("fullScreenGallery")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case -196315310:
                                if (!authority.equals("gallery")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                if (!navigateToRnGalleryPage()) {
                                    return true;
                                }
                                break;
                            case 110760:
                                if (!authority.equals("pay")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case 3046176:
                                if (!authority.equals("cart")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                if (!navigateToRnCart(deepLinkString)) {
                                    return true;
                                }
                                break;
                            case 84760564:
                                if (!authority.equals("digital-menu")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case 245483506:
                                if (!authority.equals("buydeal")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case 674767075:
                                if (!authority.equals("steal-deal-cart")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case 1003590725:
                                if (!authority.equals("events_home")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                break;
                            case 1557721666:
                                if (!authority.equals("details")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                if (!navigateToRn(uri)) {
                                    return true;
                                }
                                break;
                            case 2005271354:
                                if (!authority.equals("bookings")) {
                                    pathSegments.getClass();
                                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                                }
                                if (!navigateToRnBookings()) {
                                    return true;
                                }
                                break;
                            default:
                                pathSegments.getClass();
                                return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                        }
                    }
                    pathSegments.getClass();
                    return isValidSwiggyDeepLink(pathSegments, deepLinkString);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
        }
        return false;
    }

    public final void setAppBuildDetails(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    public final void setFeatureFlags(@NotNull IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.featureFlags = iFeatureFlags;
    }
}
