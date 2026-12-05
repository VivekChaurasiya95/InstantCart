package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IIrctcLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/IrctcLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IIrctcLinkResolver;", "<init>", "()V", "resolve", "", "deepLinkString", "", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcLinkResolver implements IIrctcLinkResolver {
    public static final int $stable = 0;

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString == null) {
            return false;
        }
        Uri uri = Uri.parse(deepLinkString);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        return (!com.bumptech.glide.d.a0(scheme) && Intrinsics.e(scheme, "swiggyirctc") && !com.bumptech.glide.d.a0(host) && Intrinsics.e(host, "irctchome")) || (Intrinsics.e(host, "www.swiggy.com") && StringsKt.K(path, "order-food-online-in-train", false));
    }
}
