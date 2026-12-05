package androidx.compose.foundation;

import android.widget.Magnifier;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 extends z1 {
    public b2(Magnifier magnifier) {
        super(magnifier);
    }

    @Override // androidx.compose.foundation.z1, androidx.compose.foundation.x1
    public final void a(long j2, long j3) {
        if (!Float.isNaN(Float.NaN)) {
            this.f5336a.setZoom(Float.NaN);
        }
        long j4 = 9223372034707292159L & j3;
        Magnifier magnifier = this.f5336a;
        if (j4 != 9205357640488583168L) {
            magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
        } else {
            magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        }
    }
}
