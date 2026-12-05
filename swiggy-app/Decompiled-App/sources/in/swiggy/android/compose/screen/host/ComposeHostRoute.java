package in.swiggy.android.compose.screen.host;

import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Lin/swiggy/android/deeplink/e;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ComposeHostRoute extends in.swiggy.android.deeplink.e, Parcelable {
    /* JADX INFO: renamed from: Q */
    String getC0();

    /* JADX INFO: renamed from: getRequestId */
    String getA0();

    default ComposeHostRoute h0(String str, String str2) {
        str.getClass();
        if (str.equals(getC0()) && Intrinsics.e(str2, getA0())) {
            return this;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.o(kotlin.jvm.internal.q.a(getClass()).e(), " cannot be copied with a different host entry identity"));
        return null;
    }

    ComposeHostRoute r0(String str);

    default String u() {
        return null;
    }
}
