package in.swiggy.android.deeplinks.resolver;

import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.deeplinks.processor.TrackLinkProcessor;
import in.swiggy.android.deeplinks.processor.l0;
import in.swiggy.android.deeplinks.resolver.interfaces.ITrackLinkResolver;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/TrackLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ITrackLinkResolver;", "<init>", "()V", "Lin/swiggy/android/commons/utils/g0;", "uri", "", "checkOrderId", "(Lin/swiggy/android/commons/utils/g0;)Z", "", "deepLinkString", "resolve", "(Ljava/lang/String;)Z", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackLinkResolver implements ITrackLinkResolver {
    public static final int $stable = 0;

    private final boolean checkOrderId(g0 uri) {
        String strA;
        if (uri == null || (strA = uri.a("ordId")) == null) {
            strA = uri != null ? uri.a("ordid") : null;
            if (strA == null) {
                strA = uri != null ? uri.a("orderId") : null;
                if (strA == null) {
                    strA = uri != null ? uri.a("orderid") : null;
                    if (strA == null) {
                        strA = uri != null ? uri.a("order_id") : null;
                    }
                }
            }
        }
        return com.google.android.play.core.appupdate.b.v0(strA != null ? StringsKt.u0(strA).toString() : null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        boolean z;
        if (deepLinkString != null) {
            g0 g0Var = new g0(deepLinkString);
            boolean zCheckOrderId = checkOrderId(g0Var);
            ArrayList arrayList = g0Var.f31973d;
            if (zCheckOrderId) {
                z = true;
            } else {
                TrackLinkProcessor.Companion.getClass();
                if (com.google.android.play.core.appupdate.b.v0(l0.a(arrayList))) {
                    z = true;
                } else {
                    z = false;
                }
            }
            String str = g0Var.f31972c;
            boolean z2 = com.google.android.play.core.appupdate.b.v0(str) && (Intrinsics.e(str, "track-order") || Intrinsics.e(str, "order-track"));
            boolean z3 = !arrayList.isEmpty() && (Intrinsics.e(arrayList.get(0), "track-order") || Intrinsics.e(arrayList.get(0), "order-track"));
            if (z && (z2 || z3)) {
                return true;
            }
        }
        return false;
    }
}
