package in.swiggy.android.deeplinks.resolver;

import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.deeplinks.resolver.interfaces.IEventDetailLinkResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/EventsDetailLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IEventDetailLinkResolver;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "deepLinkString", "", "isEventsDetailScreen", "(Landroid/net/Uri;Ljava/lang/String;)Z", "resolve", "(Ljava/lang/String;)Z", "Companion", "in/swiggy/android/deeplinks/resolver/j", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventsDetailLinkResolver implements IEventDetailLinkResolver {
    public static final int $stable = 0;

    @NotNull
    public static final j Companion = new j();

    @NotNull
    public static final String SWIGGY_DINNER_DEEPLINK_PREFIX = "swiggydiners://";

    @NotNull
    public static final String TAG = "EventsDetailLinkResolver";

    private final boolean isEventsDetailScreen(Uri uri, String deepLinkString) {
        boolean zE = Intrinsics.e(uri.getAuthority(), "entity");
        Boolean boolValueOf = deepLinkString != null ? Boolean.valueOf(kotlin.text.x.x(deepLinkString, "swiggydiners://", false)) : null;
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        return !pathSegments.isEmpty() && kotlin.text.x.q(pathSegments.get(0), "DINEOUT_EVENT", true) && Intrinsics.e(boolValueOf, Boolean.TRUE) && zE;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString != null) {
            try {
                if (deepLinkString.length() != 0) {
                    Uri uri = Uri.parse(deepLinkString);
                    uri.getClass();
                    return isEventsDetailScreen(uri, deepLinkString);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
        }
        return false;
    }
}
