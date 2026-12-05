package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70899a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f70901d;

    public h0(String str, float f2, float f3, Map map) {
        map.getClass();
        this.f70899a = str;
        this.b = f2;
        this.f70900c = f3;
        this.f70901d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f70899a.equals(h0Var.f70899a) && Float.compare(this.b, h0Var.b) == 0 && Float.compare(this.f70900c, h0Var.f70900c) == 0 && Intrinsics.e(this.f70901d, h0Var.f70901d);
    }

    public final int hashCode() {
        return this.f70901d.hashCode() + a1.c(this.f70900c, a1.c(this.b, this.f70899a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("Lottie(url=", this.f70899a, ", widthDp=", this.b, ", heightDp=");
        sbJ.append(this.f70900c);
        sbJ.append(", dynamicText=");
        sbJ.append(this.f70901d);
        sbJ.append(")");
        return sbJ.toString();
    }
}
