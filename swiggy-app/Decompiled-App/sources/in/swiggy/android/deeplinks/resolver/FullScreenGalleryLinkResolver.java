package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IFullScreenGalleryLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/FullScreenGalleryLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IFullScreenGalleryLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/k", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullScreenGalleryLinkResolver implements IFullScreenGalleryLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final k Companion = new k();

    @NotNull
    public static final String TAG = "FullScreenGalleryLinkResolver";

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                return Intrinsics.e(Uri.parse(deepLinkString).getAuthority(), "fullScreenGallery");
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.e(TAG, e2.getMessage());
            }
        }
        return false;
    }
}
