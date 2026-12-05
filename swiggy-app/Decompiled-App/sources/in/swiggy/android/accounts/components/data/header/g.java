package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29322a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29324d;

    public g(String str, Function0 function0, int i2, int i3) {
        str.getClass();
        function0.getClass();
        this.f29322a = str;
        this.b = function0;
        this.f29323c = i2;
        this.f29324d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f29322a, gVar.f29322a) && Intrinsics.e(this.b, gVar.b) && this.f29323c == gVar.f29323c && this.f29324d == gVar.f29324d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29324d) + androidx.camera.camera2.internal.l.b(this.f29323c, androidx.activity.a.e(this.b, this.f29322a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MyVouchersHorizontalUIState(title=");
        sb.append(this.f29322a);
        sb.append(", clickAction=");
        sb.append(this.b);
        sb.append(", iconSize=");
        return androidx.compose.ui.unit.a.h(this.f29323c, this.f29324d, ", iconDrawable=", ")", sb);
    }
}
