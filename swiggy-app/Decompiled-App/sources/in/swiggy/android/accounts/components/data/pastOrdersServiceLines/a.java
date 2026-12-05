package in.swiggy.android.accounts.components.data.pastOrdersServiceLines;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.accounts.dataModel.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29423a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29424c;

    public a(String str, boolean z, Function0 function0) {
        str.getClass();
        function0.getClass();
        this.f29423a = str;
        this.b = z;
        this.f29424c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f29423a, aVar.f29423a) && this.b == aVar.b && Intrinsics.e(this.f29424c, aVar.f29424c);
    }

    public final int hashCode() {
        return this.f29424c.hashCode() + w.c(this.f29423a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return x0.o(com.airbnb.lottie.compose.a.r("OrderServiceLineUIState(name=", this.f29423a, ", isSelected=", this.b, ", clickHandleListener="), this.f29424c, ")");
    }
}
