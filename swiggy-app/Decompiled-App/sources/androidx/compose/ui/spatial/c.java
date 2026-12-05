package androidx.compose.ui.spatial;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.p;
import androidx.compose.ui.unit.k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8282a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f8286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f8287g;

    public c(long j2, long j3, long j4, long j5, long j6, p pVar, float[] fArr) {
        this.f8282a = j2;
        this.b = j3;
        this.f8283c = j4;
        this.f8284d = j5;
        this.f8285e = j6;
        this.f8286f = fArr;
        this.f8287g = pVar;
    }

    public final float a(int i2, int i3, int i4, int i5) {
        long j2 = this.f8282a;
        int i6 = (int) (j2 >> 32);
        int iMin = Math.min(Math.max(i6, i2), i4);
        int i7 = (int) j2;
        int iMin2 = Math.min(Math.max(i7, i3), i5);
        long j3 = this.b;
        int i8 = (int) (j3 >> 32);
        int iMax = Math.max(Math.min(i8, i4), i2);
        int i9 = (int) j3;
        return Math.max((Math.max(Math.min(i9, i5), i3) - iMin2) * (iMax - iMin), 0) / Math.min((i5 - i3) * (i4 - i2), (i9 - i7) * (i8 - i6));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f8282a == cVar.f8282a && this.b == cVar.b && this.f8285e == cVar.f8285e && k.b(this.f8283c, cVar.f8283c) && k.b(this.f8284d, cVar.f8284d)) {
                    float[] fArr = cVar.f8286f;
                    float[] fArr2 = this.f8286f;
                    if (fArr2 == null) {
                        if (fArr == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (fArr == null) {
                        zEquals = false;
                    } else {
                        zEquals = fArr2.equals(fArr);
                    }
                    if (zEquals && this.f8287g.equals(cVar.f8287g)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iC = l.c(l.c(l.c(l.c(Long.hashCode(this.f8282a) * 31, 31, this.b), 31, this.f8285e), 31, this.f8283c), 31, this.f8284d);
        float[] fArr = this.f8286f;
        return this.f8287g.hashCode() + ((iC + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
