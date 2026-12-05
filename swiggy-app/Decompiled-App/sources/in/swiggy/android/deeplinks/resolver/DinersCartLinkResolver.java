package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersCartLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DinersCartLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersCartLinkResolver;", "<init>", "()V", "", "deepLink", "", "isDinersCartScreen", "(Ljava/lang/String;)Z", "deepLinkString", "resolve", "Companion", "in/swiggy/android/deeplinks/resolver/h", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersCartLinkResolver implements IDinersCartLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final h Companion = new h();

    @NotNull
    public static final String TAG = "DinersCartLinkResolver";

    private final boolean isDinersCartScreen(String deepLink) {
        Uri uri = Uri.parse(deepLink);
        if (!Intrinsics.e(uri != null ? uri.getScheme() : null, "swiggydiners")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("tab");
        if (queryParameter == null) {
            queryParameter = "";
        }
        boolean zEquals = queryParameter.equals("cart");
        boolean zE = Intrinsics.e(uri.getHost(), "cart");
        boolean zE2 = Intrinsics.e(uri.getHost(), "buydealreview");
        boolean zE3 = Intrinsics.e(uri.getHost(), "deal-detail");
        boolean zE4 = Intrinsics.e(uri.getHost(), "digital-menu");
        boolean zE5 = Intrinsics.e(uri.getHost(), "steal-deal-cart");
        if (zE || zE2 || zE3 || zE5) {
            return true;
        }
        return zE4 && zEquals;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                return isDinersCartScreen(deepLinkString);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.e(TAG, e2.getMessage());
            }
        }
        return false;
    }
}
