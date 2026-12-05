package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IPayBillDineoutLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/PayBillDineoutLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IPayBillDineoutLinkResolver;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "isPayBillScreen", "(Landroid/net/Uri;)Z", "", "deepLinkString", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/q", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillDineoutLinkResolver implements IPayBillDineoutLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final q Companion = new q();

    @NotNull
    public static final String TAG = "PayBillDineoutLinkResolver";

    private final boolean isPayBillScreen(Uri uri) {
        String queryParameter;
        String authority = uri != null ? uri.getAuthority() : null;
        boolean zE = Intrinsics.e(authority, "pay");
        boolean zE2 = Intrinsics.e(authority, "details");
        boolean z = (uri == null || (queryParameter = uri.getQueryParameter("isExpressPayment")) == null) ? false : Boolean.parseBoolean(queryParameter);
        if (zE) {
            return true;
        }
        return zE2 && z;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                return isPayBillScreen(Uri.parse(deepLinkString));
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.e(TAG, e2.getMessage());
            }
        }
        return false;
    }
}
