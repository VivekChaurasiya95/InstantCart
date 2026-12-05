package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IMovieBeamAddAddressLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/MovieBeamAddAddressLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IMovieBeamAddAddressLinkResolver;", "<init>", "()V", "", "deepLinkString", "", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/n", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MovieBeamAddAddressLinkResolver implements IMovieBeamAddAddressLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final n Companion = new n();

    @NotNull
    private static final String HOST_ADD_ADDRESS = "add-address";

    @NotNull
    private static final String QUERY_PARAM_TAG = "tag";

    @NotNull
    private static final String TAG = "MovieBeamAddAddressLinkResolver";

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null && deepLinkString.length() != 0) {
            try {
                Uri uri = Uri.parse(deepLinkString);
                return Intrinsics.e(uri.getHost(), HOST_ADD_ADDRESS) && Intrinsics.e(uri.getQueryParameter(QUERY_PARAM_TAG), "moviebeam");
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.i(TAG, "Error resolving MovieBeam add address deeplink", e2);
            }
        }
        return false;
    }
}
