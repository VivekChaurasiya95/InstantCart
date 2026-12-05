package in.swiggy.android.screenshotcapture.internal.upload;

import java.io.IOException;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f63292a = x.U(new Integer[]{Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_REQUEST_TIMEOUT), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), 504});
    public static final Set b = x.U(new Integer[]{Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL_SECONDARY), 404, Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE), 410});

    public static final g a(Integer num, Throwable th) {
        if (th instanceof IOException) {
            return new e(num, th);
        }
        if (CollectionsKt.N(f63292a, num)) {
            return new e(num, null, 2);
        }
        if (CollectionsKt.N(b, num)) {
            return new d(2, num);
        }
        if (num == null) {
            return new e(null, th, 1);
        }
        int iIntValue = num.intValue();
        if (500 <= iIntValue && iIntValue < 600) {
            return new e(num, null, 2);
        }
        int iIntValue2 = num.intValue();
        return (400 > iIntValue2 || iIntValue2 >= 500) ? new e(num, null, 2) : new d(2, num);
    }
}
