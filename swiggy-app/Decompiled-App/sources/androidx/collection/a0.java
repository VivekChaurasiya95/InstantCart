package androidx.collection;

import java.util.Arrays;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2098a;
    public int b;

    public a0(int i2) {
        this.f2098a = i2 == 0 ? r.f2192a : new int[i2];
    }

    public final void a(int i2) {
        b(this.b + 1);
        int[] iArr = this.f2098a;
        int i3 = this.b;
        iArr[i3] = i2;
        this.b = i3 + 1;
    }

    public final void b(int i2) {
        int[] iArr = this.f2098a;
        if (iArr.length < i2) {
            this.f2098a = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
        }
    }

    public final int c(int i2) {
        if (i2 >= 0 && i2 < this.b) {
            return this.f2098a[i2];
        }
        in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
        throw null;
    }

    public final int d() {
        int i2 = this.b;
        if (i2 != 0) {
            return this.f2098a[i2 - 1];
        }
        in.swiggy.android.swiggylynx.utils.f.T("IntList is empty.");
        throw null;
    }

    public final void e(int i2) {
        int[] iArr = this.f2098a;
        int i3 = this.b;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                i4 = -1;
                break;
            } else if (i2 == iArr[i4]) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            f(i4);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            int i2 = a0Var.b;
            int i3 = this.b;
            if (i2 == i3) {
                int[] iArr = this.f2098a;
                int[] iArr2 = a0Var.f2098a;
                IntRange intRangeK = kotlin.ranges.r.k(0, i3);
                int i4 = intRangeK.f87487a;
                int i5 = intRangeK.b;
                if (i4 > i5) {
                    return true;
                }
                while (iArr[i4] == iArr2[i4]) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final void f(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.b)) {
            in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f2098a;
        int i4 = iArr[i2];
        if (i2 != i3 - 1) {
            kotlin.collections.u.e(i2, iArr, i2 + 1, iArr, i3);
        }
        this.b--;
    }

    public final void g(int i2, int i3) {
        if (i2 < 0 || i2 >= this.b) {
            in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f2098a;
        int i4 = iArr[i2];
        iArr[i2] = i3;
    }

    public final int hashCode() {
        int[] iArr = this.f2098a;
        int i2 = this.b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += Integer.hashCode(iArr[i3]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f2098a;
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i4);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ a0() {
        this(16);
    }
}
