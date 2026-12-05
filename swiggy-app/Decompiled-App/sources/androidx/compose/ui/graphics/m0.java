package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f7191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7195g;

    public m0(int i2, long j2, long j3, ArrayList arrayList, List list) {
        this.f7191c = list;
        this.f7192d = arrayList;
        this.f7193e = j2;
        this.f7194f = j3;
        this.f7195g = i2;
    }

    @Override // androidx.compose.ui.graphics.x0
    public final Shader b(long j2) {
        long j3 = this.f7193e;
        int i2 = (int) (j3 >> 32);
        if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
            i2 = (int) (j2 >> 32);
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        int i3 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i3) == Float.POSITIVE_INFINITY) {
            i3 = (int) (j2 & 4294967295L);
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat(i3);
        long j4 = this.f7194f;
        int i4 = (int) (j4 >> 32);
        if (Float.intBitsToFloat(i4) == Float.POSITIVE_INFINITY) {
            i4 = (int) (j2 >> 32);
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat(i4);
        int i5 = (int) (j4 & 4294967295L);
        if (Float.intBitsToFloat(i5) == Float.POSITIVE_INFINITY) {
            i5 = (int) (j2 & 4294967295L);
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat(i5);
        return in.swiggy.android.widget.list.expandable.cta.di.a.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), this.f7191c, this.f7192d, this.f7195g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.e(this.f7191c, m0Var.f7191c) && Intrinsics.e(this.f7192d, m0Var.f7192d) && androidx.compose.ui.geometry.b.b(this.f7193e, m0Var.f7193e) && androidx.compose.ui.geometry.b.b(this.f7194f, m0Var.f7194f) && this.f7195g == m0Var.f7195g;
    }

    public final int hashCode() {
        int iHashCode = this.f7191c.hashCode() * 31;
        List list = this.f7192d;
        return Integer.hashCode(this.f7195g) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.f7193e), 31, this.f7194f);
    }

    public final String toString() {
        String str;
        long j2 = this.f7193e;
        String str2 = "";
        if (((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) androidx.compose.ui.geometry.b.i(j2)) + ", ";
        } else {
            str = "";
        }
        long j3 = this.f7194f;
        if (((((j3 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) androidx.compose.ui.geometry.b.i(j3)) + ", ";
        }
        StringBuilder sb = new StringBuilder("LinearGradient(colors=");
        sb.append(this.f7191c);
        sb.append(", stops=");
        androidx.activity.a.B(sb, this.f7192d, ", ", str, str2);
        sb.append("tileMode=");
        sb.append((Object) in.swiggy.android.dodineoutwidgets.di.a.T(this.f7195g));
        sb.append(')');
        return sb.toString();
    }
}
