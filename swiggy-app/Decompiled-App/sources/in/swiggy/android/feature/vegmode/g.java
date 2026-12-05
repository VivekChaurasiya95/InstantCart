package in.swiggy.android.feature.vegmode;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements z0 {
    @Override // androidx.compose.ui.graphics.z0
    public final i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        layoutDirection.getClass();
        dVar.getClass();
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        int i2 = (int) (j2 >> 32);
        int iB = kotlin.math.c.b(Float.intBitsToFloat(i2) / dVar.v0(5.0f));
        float fIntBitsToFloat = Float.intBitsToFloat(i2) / iB;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat / 2.0f) << 32);
        for (int i3 = 0; i3 < iB; i3++) {
            androidx.compose.ui.graphics.l.c(lVarA, kotlin.jvm.internal.u.a((((long) Float.floatToRawIntBits(i3 * fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), jFloatToRawIntBits));
        }
        lVarA.e();
        return new o0(lVarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && androidx.compose.ui.unit.g.c(5.0f, 5.0f);
    }

    public final int hashCode() {
        return Float.hashCode(5.0f);
    }

    public final String toString() {
        return defpackage.w.D("DottedShape(step=", androidx.compose.ui.unit.g.d(5.0f), ")");
    }
}
