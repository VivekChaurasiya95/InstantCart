package in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38964a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f38966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f38970h;

    public a(String str, Function0 function0, Function0 function1, Function0 function2, String str2, String str3, String str4, String str5) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.f38964a = str;
        this.b = function0;
        this.f38965c = function1;
        this.f38966d = function2;
        this.f38967e = str2;
        this.f38968f = str3;
        this.f38969g = str4;
        this.f38970h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f38964a.equals(aVar.f38964a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f38965c, aVar.f38965c) && Intrinsics.e(this.f38966d, aVar.f38966d) && Intrinsics.e(this.f38967e, aVar.f38967e) && Intrinsics.e(this.f38968f, aVar.f38968f) && Intrinsics.e(this.f38969g, aVar.f38969g) && Intrinsics.e(this.f38970h, aVar.f38970h);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f38966d, androidx.activity.a.e(this.f38965c, androidx.activity.a.e(this.b, this.f38964a.hashCode() * 31, 31), 31), 31);
        String str = this.f38967e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38968f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38969g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f38970h;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginLimitErrorUiState(deviceCount=");
        sb.append(this.f38964a);
        sb.append(", actionFairUsagePolicy=");
        sb.append(this.b);
        sb.append(", actionManageDevices=");
        x0.C(sb, this.f38965c, ", actionLogout=", this.f38966d, ", title=");
        androidx.compose.ui.unit.a.z(sb, this.f38967e, ", subtitle=", this.f38968f, ", primaryCtaText=");
        return l.w(sb, this.f38969g, ", secondaryCtaText=", this.f38970h, ")");
    }
}
