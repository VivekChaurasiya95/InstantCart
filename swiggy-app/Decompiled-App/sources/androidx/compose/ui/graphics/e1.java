package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7096e;

    public e1(long j2, List list, ArrayList arrayList) {
        this.f7094c = j2;
        this.f7095d = list;
        this.f7096e = arrayList;
    }

    @Override // androidx.compose.ui.graphics.x0
    public final Shader b(long j2) {
        long jFloatToRawIntBits;
        long j3 = this.f7094c;
        if ((9223372034707292159L & j3) == 9205357640488583168L) {
            jFloatToRawIntBits = com.bumptech.glide.e.l(j2);
        } else {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j3 >> 32)) == Float.POSITIVE_INFINITY ? j2 >> 32 : j3 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j3 & 4294967295L)) == Float.POSITIVE_INFINITY ? j2 & 4294967295L : j3 & 4294967295L));
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        }
        List list = this.f7095d;
        List list2 = this.f7096e;
        com.google.android.play.core.splitinstall.l.g0(list, list2);
        int iJ = com.google.android.play.core.splitinstall.l.j(list);
        return new SweepGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), com.google.android.play.core.splitinstall.l.U(iJ, list), com.google.android.play.core.splitinstall.l.V(iJ, list2, list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return androidx.compose.ui.geometry.b.b(this.f7094c, e1Var.f7094c) && Intrinsics.e(this.f7095d, e1Var.f7095d) && Intrinsics.e(this.f7096e, e1Var.f7096e);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(Long.hashCode(this.f7094c) * 31, 31, this.f7095d);
        List list = this.f7096e;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str;
        long j2 = this.f7094c;
        if ((9223372034707292159L & j2) != 9205357640488583168L) {
            str = "center=" + ((Object) androidx.compose.ui.geometry.b.i(j2)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbV = defpackage.w.v("SweepGradient(", str, "colors=");
        sbV.append(this.f7095d);
        sbV.append(", stops=");
        return androidx.activity.a.p(sbV, this.f7096e, ')');
    }
}
