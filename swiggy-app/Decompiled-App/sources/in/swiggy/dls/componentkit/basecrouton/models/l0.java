package in.swiggy.dls.componentkit.basecrouton.models;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 extends n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f80077a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f80078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f80079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GradientDrawable.Orientation f80080e;

    public l0(b0 b0Var, c0 c0Var, Integer num, List list, GradientDrawable.Orientation orientation) {
        orientation.getClass();
        this.f80077a = b0Var;
        this.b = c0Var;
        this.f80078c = num;
        this.f80079d = list;
        this.f80080e = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.e(this.f80077a, l0Var.f80077a) && Intrinsics.e(this.b, l0Var.b) && Intrinsics.e(this.f80078c, l0Var.f80078c) && Intrinsics.e(this.f80079d, l0Var.f80079d) && this.f80080e == l0Var.f80080e;
    }

    public final int hashCode() {
        b0 b0Var = this.f80077a;
        int iHashCode = (b0Var == null ? 0 : b0Var.hashCode()) * 31;
        c0 c0Var = this.b;
        int iHashCode2 = (iHashCode + (c0Var == null ? 0 : c0Var.hashCode())) * 31;
        Integer num = this.f80078c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 961;
        List list = this.f80079d;
        return this.f80080e.hashCode() + ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "EtaPill(etaPillValue=" + this.f80077a + ", etaImageConfig=" + this.b + ", etaBackgroundDrawableRes=" + this.f80078c + ", padding=null, etaPillBgColors=" + this.f80079d + ", etaPillBgOrientation=" + this.f80080e + ")";
    }
}
