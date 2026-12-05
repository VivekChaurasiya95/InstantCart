package in.swiggy.android.deeplinks.resolver;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IDiscoveryScreenLinkResolver;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DiscoveryScreenLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDiscoveryScreenLinkResolver;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "pageSkeletonDataManager", "Ldagger/a;", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "<init>", "(Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Lin/swiggy/android/discovery/pageskeleton/datamanager/b;Ldagger/a;)V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "getFeatureFlags", "()Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "getPageSkeletonDataManager", "()Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "Ldagger/a;", "getAppBuildDetails", "()Ldagger/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryScreenLinkResolver implements IDiscoveryScreenLinkResolver {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a appBuildDetails;

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final in.swiggy.android.discovery.pageskeleton.datamanager.b pageSkeletonDataManager;

    public DiscoveryScreenLinkResolver(@NotNull IFeatureFlags iFeatureFlags, @NotNull in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, @NotNull dagger.a aVar) {
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar.getClass();
        this.featureFlags = iFeatureFlags;
        this.pageSkeletonDataManager = bVar;
        this.appBuildDetails = aVar;
    }

    @NotNull
    public final dagger.a getAppBuildDetails() {
        return this.appBuildDetails;
    }

    @NotNull
    public final IFeatureFlags getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b getPageSkeletonDataManager() {
        return this.pageSkeletonDataManager;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        String strT;
        List<String> listPathSegments;
        String host;
        if (!androidx.camera.core.c.v(this.featureFlags, deepLinkString)) {
            boolean zG = in.swiggy.android.commons.utils.c.G(this.featureFlags, ((in.swiggy.android.discovery.datamanager.c) this.pageSkeletonDataManager).r(), com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.appBuildDetails.get())).a()));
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
                boolean zE = Intrinsics.e(httpUrlV != null ? httpUrlV.queryParameter("screen_type") : null, DiscoveryType.COLLECTION.getValue());
                boolean zE2 = Intrinsics.e(httpUrlV != null ? httpUrlV.queryParameter("layout_type") : null, LayoutType.EVENTS.getValue());
                if (!zG || !zE2 || zE) {
                    return strSubstring.equals("discovery");
                }
            }
        }
        return false;
    }
}
