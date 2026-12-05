package in.swiggy.android.dodigitalmenu.ui.bottomsheet.state;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46105a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f46108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f46109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f46110g;

    public a(String str, int i2, String str2, String str3, boolean z, Function1 function1, Function0 function0) {
        str.getClass();
        this.f46105a = str;
        this.b = i2;
        this.f46106c = str2;
        this.f46107d = str3;
        this.f46108e = z;
        this.f46109f = function1;
        this.f46110g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f46105a, aVar.f46105a) && this.b == aVar.b && Intrinsics.e(this.f46106c, aVar.f46106c) && Intrinsics.e(this.f46107d, aVar.f46107d) && this.f46108e == aVar.f46108e && Intrinsics.e(this.f46109f, aVar.f46109f) && Intrinsics.e(this.f46110g, aVar.f46110g);
    }

    public final int hashCode() {
        int iB = l.b(this.b, this.f46105a.hashCode() * 31, 31);
        String str = this.f46106c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f46107d;
        return this.f46110g.hashCode() + androidx.activity.a.b(w.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f46108e), 31, this.f46109f);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "EnterPinState(hostName=", this.f46105a, ", pinLength=", ", errorMessage=");
        androidx.compose.ui.unit.a.z(sbR, this.f46106c, ", buttonText=", this.f46107d, ", isLoading=");
        sbR.append(this.f46108e);
        sbR.append(", onPinEntered=");
        sbR.append(this.f46109f);
        sbR.append(", onDismiss=");
        return x0.o(sbR, this.f46110g, ")");
    }

    public /* synthetic */ a(String str, int i2, Function1 function1, Function0 function0, int i3) {
        this(str, i2, null, null, (i3 & 16) == 0, function1, function0);
    }
}
