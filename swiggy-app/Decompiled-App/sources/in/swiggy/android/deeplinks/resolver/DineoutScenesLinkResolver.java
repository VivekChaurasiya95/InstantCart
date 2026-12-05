package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.resolver.interfaces.IDineoutScenesLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DineoutScenesLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDineoutScenesLinkResolver;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "pageSkeletonDataManager", "<init>", "(Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Lin/swiggy/android/discovery/pageskeleton/datamanager/b;)V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "getFeatureFlags", "()Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "getPageSkeletonDataManager", "()Lin/swiggy/android/discovery/pageskeleton/datamanager/b;", "Companion", "in/swiggy/android/deeplinks/resolver/f", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutScenesLinkResolver implements IDineoutScenesLinkResolver {
    public static final int $stable = 8;

    @NotNull
    public static final f Companion = new f();

    @NotNull
    public static final String TAG = "DineoutScenesLinkResolver";

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final in.swiggy.android.discovery.pageskeleton.datamanager.b pageSkeletonDataManager;

    public DineoutScenesLinkResolver(@NotNull IFeatureFlags iFeatureFlags, @NotNull in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        iFeatureFlags.getClass();
        bVar.getClass();
        this.featureFlags = iFeatureFlags;
        this.pageSkeletonDataManager = bVar;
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
        boolean zG = in.swiggy.android.commons.utils.c.G(this.featureFlags, ((in.swiggy.android.discovery.datamanager.c) this.pageSkeletonDataManager).r(), com.bumptech.glide.d.Z(AppType.Swiggy));
        if (deepLinkString == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(deepLinkString);
            String authority = uri.getAuthority();
            boolean zE = Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.COLLECTION.getValue());
            boolean zE2 = Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.EVENTS.getValue());
            if (Intrinsics.e(uri.getHost(), "discovery") && zG && zE2 && !zE) {
                return true;
            }
            return Intrinsics.e(authority, "events_home");
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.e(TAG, e2.getMessage());
            return false;
        }
    }
}
