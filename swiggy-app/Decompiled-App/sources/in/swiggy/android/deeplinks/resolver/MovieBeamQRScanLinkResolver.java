package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IMovieBeamQRScanLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/MovieBeamQRScanLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IMovieBeamQRScanLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/o", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MovieBeamQRScanLinkResolver implements IMovieBeamQRScanLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final o Companion = new o();

    @NotNull
    private static final String TAG = "MovieBeamQRScanLinkResolver";

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                return Intrinsics.e(Uri.parse(deepLinkString).getHost(), "movieBeamQRScan");
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.i(TAG, "Error resolving MovieBeam QR scan deeplink", e2);
            }
        }
        return false;
    }
}
