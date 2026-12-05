package in.swiggy.android.widget.tooltip.compose;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78938a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f78940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78941e;

    public p(float f2, float f3, float f4, float f5, boolean z) {
        this.f78938a = f2;
        this.b = f3;
        this.f78939c = f4;
        this.f78940d = z;
        this.f78941e = f5;
    }

    @Override // androidx.compose.ui.graphics.z0
    public final i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        float f2;
        boolean z;
        layoutDirection.getClass();
        dVar.getClass();
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        long j3 = 4294967295L;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
        float f3 = this.b;
        float f4 = fIntBitsToFloat2 - f3;
        float f5 = this.f78941e;
        androidx.compose.ui.graphics.l.d(lVarA, com.bumptech.glide.d.q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, fIntBitsToFloat, f4, f5, f5));
        int i2 = 3;
        int i3 = 0;
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        float f6 = this.f78938a;
        float f7 = f6 / 2.0f;
        androidx.compose.ui.geometry.b bVar = null;
        while (true) {
            f2 = this.f78939c;
            z = this.f78940d;
            if (i3 >= i2) {
                break;
            }
            char c3 = c2;
            float f8 = (i3 * f7) + f2;
            float f9 = z ? f3 - fArr[i3] : fArr[i3] + f4;
            float[] fArr2 = fArr;
            long j4 = j3;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f8)) << c3) | (((long) Float.floatToRawIntBits(f9)) & j4);
            if (bVar != null) {
                long j5 = bVar.f6991a;
                int i4 = (int) (j5 >> c3);
                int i5 = (int) (jFloatToRawIntBits >> c3);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4)) * 0.4f) + Float.intBitsToFloat(i4))) << c3) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 & j4)))) & j4);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i5) - ((Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4)) * 0.4f);
                int i6 = (int) (jFloatToRawIntBits & j4);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i6))) & j4) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << c3);
                lVarA.f(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> c3)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & j4)), Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> c3)), Float.intBitsToFloat((int) (jFloatToRawIntBits3 & j4)), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
            } else {
                lVarA.i(f8, f9);
            }
            bVar = new androidx.compose.ui.geometry.b(jFloatToRawIntBits);
            i3++;
            fArr = fArr2;
            c2 = c3;
            f3 = f3;
            j3 = j4;
            i2 = 3;
        }
        float f10 = z ? f3 : f4;
        lVarA.h(f6 + f2, f10);
        lVarA.h(f2, f10);
        lVarA.e();
        return new o0(lVarA);
    }
}
