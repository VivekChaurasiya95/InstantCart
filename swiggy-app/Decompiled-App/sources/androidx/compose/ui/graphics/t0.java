package androidx.compose.ui.graphics;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7223g;

    public t0(List list, ArrayList arrayList, long j2, float f2, int i2) {
        this.f7219c = list;
        this.f7220d = arrayList;
        this.f7221e = j2;
        this.f7222f = f2;
        this.f7223g = i2;
    }

    @Override // androidx.compose.ui.graphics.x0
    public final Shader b(long j2) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j3 = this.f7221e;
        if ((9223372034707292159L & j3) == 9205357640488583168L) {
            long jL = com.bumptech.glide.e.l(j2);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL & 4294967295L));
        } else {
            int i2 = (int) (j3 >> 32);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j2 >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i2);
            int i3 = (int) (j3 & 4294967295L);
            if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
                i3 = (int) (j2 & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i3);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        float fC = this.f7222f;
        if (fC == Float.POSITIVE_INFINITY) {
            fC = androidx.compose.ui.geometry.e.c(j2) / 2.0f;
        }
        float f2 = fC;
        List list = this.f7219c;
        List list2 = this.f7220d;
        com.google.android.play.core.splitinstall.l.g0(list, list2);
        int iJ = com.google.android.play.core.splitinstall.l.j(list);
        return new RadialGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), f2, com.google.android.play.core.splitinstall.l.U(iJ, list), com.google.android.play.core.splitinstall.l.V(iJ, list2, list), in.swiggy.android.nux.loginlimit.h.X(this.f7223g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f7219c, t0Var.f7219c) && Intrinsics.e(this.f7220d, t0Var.f7220d) && androidx.compose.ui.geometry.b.b(this.f7221e, t0Var.f7221e) && this.f7222f == t0Var.f7222f && this.f7223g == t0Var.f7223g;
    }

    public final int hashCode() {
        int iHashCode = this.f7219c.hashCode() * 31;
        List list = this.f7220d;
        return Integer.hashCode(this.f7223g) + androidx.appcompat.widget.a1.c(this.f7222f, androidx.camera.camera2.internal.l.c((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.f7221e), 31);
    }

    public final String toString() {
        String str;
        long j2 = this.f7221e;
        if ((9223372034707292159L & j2) != 9205357640488583168L) {
            str = "center=" + ((Object) androidx.compose.ui.geometry.b.i(j2)) + ", ";
        } else {
            str = "";
        }
        float f2 = this.f7222f;
        String strJ = (Float.floatToRawIntBits(f2) & Integer.MAX_VALUE) < 2139095040 ? androidx.appcompat.widget.a1.j("radius=", f2, ", ") : "";
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.f7219c);
        sb.append(", stops=");
        androidx.activity.a.B(sb, this.f7220d, ", ", str, strJ);
        sb.append("tileMode=");
        sb.append((Object) in.swiggy.android.dodineoutwidgets.di.a.T(this.f7223g));
        sb.append(')');
        return sb.toString();
    }
}
