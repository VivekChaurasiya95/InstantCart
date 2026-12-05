package androidx.compose.animation.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f2594a;

    public m0(l0 l0Var) {
        this.f2594a = l0Var;
    }

    @Override // androidx.compose.animation.core.i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final f2 a(x1 x1Var) {
        int[] iArr;
        Object[] objArr;
        l0 l0Var = this.f2594a;
        androidx.collection.b0 b0Var = l0Var.b;
        androidx.collection.a0 a0Var = new androidx.collection.a0(b0Var.f2181e + 2);
        androidx.collection.b0 b0Var2 = new androidx.collection.b0(b0Var.f2181e);
        int[] iArr2 = b0Var.b;
        Object[] objArr2 = b0Var.f2179c;
        long[] jArr = b0Var.f2178a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j2) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            k0 k0Var = (k0) objArr2[i6];
                            a0Var.a(i7);
                            b0Var2.i(i7, new e2((o) x1Var.f2695a.invoke(k0Var.f2586a), k0Var.b));
                        }
                        j2 >>= i3;
                        i5++;
                        i3 = i3;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!b0Var.a(0)) {
            int i8 = a0Var.b;
            if (i8 < 0) {
                in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
                throw null;
            }
            a0Var.b(i8 + 1);
            int[] iArr3 = a0Var.f2098a;
            int i9 = a0Var.b;
            if (i9 != 0) {
                kotlin.collections.u.e(1, iArr3, 0, iArr3, i9);
            }
            iArr3[0] = 0;
            a0Var.b++;
        }
        if (!b0Var.a(l0Var.f2591a)) {
            a0Var.a(l0Var.f2591a);
        }
        int i10 = a0Var.b;
        if (i10 != 0) {
            int[] iArr4 = a0Var.f2098a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i10);
        }
        return new f2(a0Var, b0Var2, l0Var.f2591a, a0.f2464d);
    }
}
