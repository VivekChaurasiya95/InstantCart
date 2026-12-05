package androidx.collection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f2099a;
    public /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f2100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f2101d;

    public a1(int i2) {
        int i3;
        int i4 = 4;
        while (true) {
            i3 = 40;
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (40 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 4;
        this.b = new int[i6];
        this.f2100c = new Object[i6];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a1 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        a1 a1Var = (a1) objClone;
        a1Var.b = (int[]) this.b.clone();
        a1Var.f2100c = (Object[]) this.f2100c.clone();
        return a1Var;
    }

    public final Object b(int i2) {
        Object obj;
        int iA = androidx.collection.internal.a.a(this.f2101d, i2, this.b);
        if (iA < 0 || (obj = this.f2100c[iA]) == b1.f2104a) {
            return null;
        }
        return obj;
    }

    public final int c(int i2) {
        if (this.f2099a) {
            b1.a(this);
        }
        return this.b[i2];
    }

    public final void d(int i2, Object obj) {
        int iA = androidx.collection.internal.a.a(this.f2101d, i2, this.b);
        if (iA >= 0) {
            this.f2100c[iA] = obj;
            return;
        }
        int i3 = ~iA;
        int i4 = this.f2101d;
        if (i3 < i4) {
            Object[] objArr = this.f2100c;
            if (objArr[i3] == b1.f2104a) {
                this.b[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f2099a && i4 >= this.b.length) {
            b1.a(this);
            i3 = ~androidx.collection.internal.a.a(this.f2101d, i2, this.b);
        }
        int i5 = this.f2101d;
        if (i5 >= this.b.length) {
            int i6 = (i5 + 1) * 4;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 4;
            this.b = Arrays.copyOf(this.b, i9);
            this.f2100c = Arrays.copyOf(this.f2100c, i9);
        }
        int i10 = this.f2101d;
        if (i10 - i3 != 0) {
            int[] iArr = this.b;
            int i11 = i3 + 1;
            kotlin.collections.u.e(i11, iArr, i3, iArr, i10);
            Object[] objArr2 = this.f2100c;
            kotlin.collections.u.g(objArr2, i11, objArr2, i3, this.f2101d);
        }
        this.b[i3] = i2;
        this.f2100c[i3] = obj;
        this.f2101d++;
    }

    public final int e() {
        if (this.f2099a) {
            b1.a(this);
        }
        return this.f2101d;
    }

    public final Object f(int i2) {
        if (this.f2099a) {
            b1.a(this);
        }
        Object[] objArr = this.f2100c;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2101d * 28);
        sb.append('{');
        int i2 = this.f2101d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(c(i3));
            sb.append('=');
            Object objF = f(i3);
            if (objF != this) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
