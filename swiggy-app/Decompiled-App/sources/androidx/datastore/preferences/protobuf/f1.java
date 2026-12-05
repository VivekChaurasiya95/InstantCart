package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f1 f10410f = new f1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10411a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f10412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10413d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10414e;

    public f1(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.f10411a = i2;
        this.b = iArr;
        this.f10412c = objArr;
        this.f10414e = z;
    }

    public final void a(int i2) {
        int[] iArr = this.b;
        if (i2 > iArr.length) {
            int i3 = this.f10411a;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.b = Arrays.copyOf(iArr, i2);
            this.f10412c = Arrays.copyOf(this.f10412c, i2);
        }
    }

    public final int b() {
        int iH;
        int iJ;
        int iH2;
        int i2 = this.f10413d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f10411a; i4++) {
            int i5 = this.b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.f10412c[i4]).getClass();
                    iH2 = m.h(i6) + 8;
                } else if (i7 == 2) {
                    iH2 = m.f(i6, (ByteString) this.f10412c[i4]);
                } else if (i7 == 3) {
                    iH = m.h(i6) * 2;
                    iJ = ((f1) this.f10412c[i4]).b();
                } else {
                    if (i7 != 5) {
                        kotlinx.io.a.v(InvalidProtocolBufferException.b());
                        return 0;
                    }
                    ((Integer) this.f10412c[i4]).getClass();
                    iH2 = m.h(i6) + 4;
                }
                i3 = iH2 + i3;
            } else {
                long jLongValue = ((Long) this.f10412c[i4]).longValue();
                iH = m.h(i6);
                iJ = m.j(jLongValue);
            }
            i3 = iJ + iH + i3;
        }
        this.f10413d = i3;
        return i3;
    }

    public final void c(int i2, Object obj) {
        if (!this.f10414e) {
            androidx.work.impl.model.p.k();
            return;
        }
        a(this.f10411a + 1);
        int[] iArr = this.b;
        int i3 = this.f10411a;
        iArr[i3] = i2;
        this.f10412c[i3] = obj;
        this.f10411a = i3 + 1;
    }

    public final void d(j0 j0Var) {
        if (this.f10411a == 0) {
            return;
        }
        j0Var.getClass();
        m mVar = (m) j0Var.f10433a;
        Writer$FieldOrder writer$FieldOrder = Writer$FieldOrder.ASCENDING;
        for (int i2 = 0; i2 < this.f10411a; i2++) {
            int i3 = this.b[i2];
            Object obj = this.f10412c[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                mVar.E(i4, ((Long) obj).longValue());
            } else if (i5 == 1) {
                mVar.t(i4, ((Long) obj).longValue());
            } else if (i5 == 2) {
                j0Var.a(i4, (ByteString) obj);
            } else if (i5 == 3) {
                Writer$FieldOrder writer$FieldOrder2 = Writer$FieldOrder.ASCENDING;
                mVar.B(i4, 3);
                ((f1) obj).d(j0Var);
                mVar.B(i4, 4);
            } else {
                if (i5 != 5) {
                    kotlinx.io.a.n(InvalidProtocolBufferException.b());
                    return;
                }
                mVar.r(i4, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        int i2 = this.f10411a;
        if (i2 == f1Var.f10411a) {
            int[] iArr = this.b;
            int[] iArr2 = f1Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.f10412c;
            Object[] objArr2 = f1Var.f10412c;
            int i4 = this.f10411a;
            for (int i5 = 0; i5 < i4; i5++) {
                if (objArr[i5].equals(objArr2[i5])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.f10411a;
        int i3 = (527 + i2) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.f10412c;
        int i7 = this.f10411a;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }
}
