package androidx.compose.ui.text;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements androidx.compose.ui.graphics.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f8563a = new o();

    @Override // androidx.compose.ui.graphics.z0
    public final androidx.compose.ui.graphics.i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        float fC = androidx.compose.ui.geometry.e.c(j2) / 2.0f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L);
        androidx.compose.ui.geometry.c cVarA = kotlin.jvm.internal.u.a(0L, j2);
        return new androidx.compose.ui.graphics.q0(new androidx.compose.ui.geometry.d(cVarA.f6993a, cVarA.b, cVarA.f6994c, cVarA.f6995d, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
    }
}
