package androidx.compose.foundation.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f5274a;
    public static final e1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t2 f5275c;

    static {
        new androidx.compose.runtime.internal.f(new w(0), false, 759698998);
        f5274a = new androidx.compose.runtime.internal.f(new w(1), false, 486633673);
        new androidx.compose.runtime.internal.f(new w(2), false, 444370233);
        b = new e1();
        f5275c = new t2(0, 0);
    }

    public static final androidx.compose.ui.text.input.g0 a(androidx.compose.ui.graphics.a aVar, androidx.compose.ui.text.h hVar) {
        aVar.getClass();
        int length = hVar.b.length();
        int length2 = hVar.b.length();
        int iMin = Math.min(length, 100);
        for (int i2 = 0; i2 < iMin; i2++) {
            d(i2, length2, i2);
        }
        d(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i3 = 0; i3 < iMin2; i3++) {
            e(i3, length, i3);
        }
        e(length2, length, length2);
        return new androidx.compose.ui.text.input.g0(hVar, new t2(hVar.b.length(), hVar.b.length()));
    }

    public static void b(androidx.compose.ui.text.input.y yVar, p1 p1Var, androidx.compose.ui.text.x0 x0Var, androidx.compose.ui.layout.c0 c0Var, androidx.compose.ui.text.input.f0 f0Var, boolean z, androidx.compose.ui.text.input.r rVar) {
        androidx.compose.ui.geometry.c cVarB;
        if (z) {
            int iB = rVar.b(androidx.compose.ui.text.a1.e(yVar.b));
            String str = u1.f5252a;
            if (iB < x0Var.f8700a.f8684a.b.length()) {
                cVarB = x0Var.b(iB);
            } else {
                cVarB = iB != 0 ? x0Var.b(iB - 1) : new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, (int) (u1.a(p1Var.b, p1Var.f5011g, p1Var.f5012h, u1.f5252a, 1) & 4294967295L));
            }
            float f2 = cVarB.b;
            float f3 = cVarB.f6993a;
            long jE0 = c0Var.e0((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            androidx.compose.ui.geometry.c cVarA = kotlin.jvm.internal.u.a((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jE0 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jE0 >> 32)))) << 32), (((long) Float.floatToRawIntBits(cVarB.f6994c - f3)) << 32) | (((long) Float.floatToRawIntBits(cVarB.f6995d - f2)) & 4294967295L));
            if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var.f8506a.b.get(), f0Var)) {
                f0Var.b.h(cVarA);
            }
        }
    }

    public static final void c(int i2, int i3) {
        if (!(i2 > 0 && i3 > 0)) {
            androidx.compose.foundation.internal.a.a("both minLines " + i2 + " and maxLines " + i3 + " must be greater than zero");
        }
        if (i2 <= i3) {
            return;
        }
        androidx.compose.foundation.internal.a.a("minLines " + i2 + " must be less than or equal to maxLines " + i3);
    }

    public static final void d(int i2, int i3, int i4) {
        boolean z = false;
        if (i2 >= 0 && i2 <= i3) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = defpackage.w.u("OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", i4, i2, " is not in range of transformed text [0, ");
        sbU.append(i3);
        sbU.append(']');
        androidx.compose.foundation.internal.a.c(sbU.toString());
    }

    public static final void e(int i2, int i3, int i4) {
        boolean z = false;
        if (i2 >= 0 && i2 <= i3) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = defpackage.w.u("OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", i4, i2, " is not in range of original text [0, ");
        sbU.append(i3);
        sbU.append(']');
        androidx.compose.foundation.internal.a.c(sbU.toString());
    }
}
