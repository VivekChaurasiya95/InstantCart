package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f2198a;
    public /* synthetic */ long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f2199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f2200d;

    public u(int i2) {
        if (i2 == 0) {
            this.b = androidx.collection.internal.a.b;
            this.f2199c = androidx.collection.internal.a.f2152c;
            return;
        }
        int i3 = i2 * 8;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        int i6 = i3 / 8;
        this.b = new long[i6];
        this.f2199c = new Object[i6];
    }

    public final void a() {
        int i2 = this.f2200d;
        Object[] objArr = this.f2199c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f2200d = 0;
        this.f2198a = false;
    }

    public final Object b(long j2) {
        Object obj;
        int iB = androidx.collection.internal.a.b(this.f2200d, j2, this.b);
        if (iB < 0 || (obj = this.f2199c[iB]) == v.f2202a) {
            return null;
        }
        return obj;
    }

    public final int c(long j2) {
        if (this.f2198a) {
            int i2 = this.f2200d;
            long[] jArr = this.b;
            Object[] objArr = this.f2199c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != v.f2202a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f2198a = false;
            this.f2200d = i3;
        }
        return androidx.collection.internal.a.b(this.f2200d, j2, this.b);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        u uVar = (u) objClone;
        uVar.b = (long[]) this.b.clone();
        uVar.f2199c = (Object[]) this.f2199c.clone();
        return uVar;
    }

    public final boolean d() {
        return h() == 0;
    }

    public final long e(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f2200d)) {
            in.swiggy.android.swiggylynx.utils.f.Q("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f2198a) {
            long[] jArr = this.b;
            Object[] objArr = this.f2199c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != v.f2202a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f2198a = false;
            this.f2200d = i4;
        }
        return this.b[i2];
    }

    public final void f(long j2, Object obj) {
        int iB = androidx.collection.internal.a.b(this.f2200d, j2, this.b);
        if (iB >= 0) {
            this.f2199c[iB] = obj;
            return;
        }
        int i2 = ~iB;
        int i3 = this.f2200d;
        Object obj2 = v.f2202a;
        if (i2 < i3) {
            Object[] objArr = this.f2199c;
            if (objArr[i2] == obj2) {
                this.b[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f2198a) {
            long[] jArr = this.b;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.f2199c;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f2198a = false;
                this.f2200d = i4;
                i2 = ~androidx.collection.internal.a.b(i4, j2, this.b);
            }
        }
        int i6 = this.f2200d;
        if (i6 >= this.b.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            this.b = Arrays.copyOf(this.b, i10);
            this.f2199c = Arrays.copyOf(this.f2199c, i10);
        }
        int i11 = this.f2200d;
        if (i11 - i2 != 0) {
            long[] jArr2 = this.b;
            int i12 = i2 + 1;
            kotlin.collections.u.d(i12, i2, i11, jArr2, jArr2);
            Object[] objArr3 = this.f2199c;
            kotlin.collections.u.g(objArr3, i12, objArr3, i2, this.f2200d);
        }
        this.b[i2] = j2;
        this.f2199c[i2] = obj;
        this.f2200d++;
    }

    public final void g(long j2) {
        int iB = androidx.collection.internal.a.b(this.f2200d, j2, this.b);
        if (iB >= 0) {
            Object[] objArr = this.f2199c;
            Object obj = objArr[iB];
            Object obj2 = v.f2202a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f2198a = true;
            }
        }
    }

    public final int h() {
        if (this.f2198a) {
            int i2 = this.f2200d;
            long[] jArr = this.b;
            Object[] objArr = this.f2199c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != v.f2202a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f2198a = false;
            this.f2200d = i3;
        }
        return this.f2200d;
    }

    public final Object i(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f2200d)) {
            in.swiggy.android.swiggylynx.utils.f.Q("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f2198a) {
            long[] jArr = this.b;
            Object[] objArr = this.f2199c;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != v.f2202a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f2198a = false;
            this.f2200d = i4;
        }
        return this.f2199c[i2];
    }

    public final String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2200d * 28);
        sb.append('{');
        int i2 = this.f2200d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(e(i3));
            sb.append('=');
            Object objI = i(i3);
            if (objI != sb) {
                sb.append(objI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ u(Object obj) {
        this(10);
    }
}
