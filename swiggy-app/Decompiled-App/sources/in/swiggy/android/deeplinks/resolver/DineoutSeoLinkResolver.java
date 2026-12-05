package in.swiggy.android.deeplinks.resolver;

import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.deeplink.IDeepLinkResolver;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/DineoutSeoLinkResolver;", "Lin/swiggy/android/deeplink/IDeepLinkResolver;", "<init>", "()V", "Lin/swiggy/android/commons/utils/g0;", "uri", "", "isDineoutCategoryUrl", "(Lin/swiggy/android/commons/utils/g0;)Z", "isDineoutPathUrl", "", "deepLinkString", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/g", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutSeoLinkResolver implements IDeepLinkResolver {
    public static final int $stable = 0;

    @NotNull
    private static final String CATEGORY_QUERY_PARAM = "category";

    @NotNull
    public static final g Companion = new g();

    @NotNull
    private static final String DINEOUT = "dineout";

    private final boolean isDineoutCategoryUrl(g0 uri) {
        String strX0;
        String strA = uri.a("category");
        return (strA == null || (strX0 = StringsKt.x0(strA, IOUtils.DIR_SEPARATOR_UNIX)) == null || !strX0.equalsIgnoreCase(DINEOUT)) ? false : true;
    }

    private final boolean isDineoutPathUrl(g0 uri) {
        String str = (String) CollectionsKt.firstOrNull(uri.f31973d);
        return str != null && str.equalsIgnoreCase(DINEOUT);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString == null || StringsKt.T(deepLinkString)) {
            return false;
        }
        g0 g0Var = new g0(deepLinkString);
        if (Intrinsics.e(g0Var.f31972c, "www.swiggy.com")) {
            return isDineoutCategoryUrl(g0Var) || isDineoutPathUrl(g0Var);
        }
        return false;
    }
}
