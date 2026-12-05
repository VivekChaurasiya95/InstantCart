package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.s1;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6385a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f6387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p0 f6393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6396m;
    public boolean n;

    public g(h hVar) {
        this.f6385a = hVar;
        this.b = hVar.f6397a;
        int i2 = hVar.b;
        this.f6386c = i2;
        this.f6387d = hVar.f6398c;
        this.f6388e = hVar.f6399d;
        this.f6391h = i2;
        this.f6392i = -1;
        this.f6393j = new p0();
    }

    public final b a(int i2) {
        ArrayList arrayList = this.f6385a.f6404i;
        int iE = j.e(arrayList, i2, this.f6386c);
        if (iE >= 0) {
            return (b) arrayList.get(iE);
        }
        b bVar = new b(i2);
        arrayList.add(-(iE + 1), bVar);
        return bVar;
    }

    public final Object b(int i2, int[] iArr) {
        int i3 = i2 * 5;
        int i4 = iArr[i3 + 1];
        if ((268435456 & i4) != 0) {
            return this.f6387d[i3 >= iArr.length ? iArr.length : iArr[i3 + 4] + Integer.bitCount(i4 >> 29)];
        }
        return androidx.compose.runtime.l.f6605a;
    }

    public final void c() {
        this.f6389f = true;
        h hVar = this.f6385a;
        if (hVar.f6400e <= 0) {
            o.a("Unexpected reader close()");
        }
        hVar.f6400e--;
        this.f6387d = new Object[0];
    }

    public final boolean d(int i2) {
        return (this.b[(i2 * 5) + 1] & 67108864) != 0;
    }

    public final void e() {
        if (this.f6394k == 0) {
            if (this.f6390g != this.f6391h) {
                o.a("endGroup() not called at the end of a group");
            }
            int i2 = (this.f6392i * 5) + 2;
            int[] iArr = this.b;
            int i3 = iArr[i2];
            this.f6392i = i3;
            int i4 = this.f6386c;
            this.f6391h = i3 < 0 ? i4 : iArr[(i3 * 5) + 3] + i3;
            int iB = this.f6393j.b();
            if (iB < 0) {
                this.f6395l = 0;
                this.f6396m = 0;
            } else {
                this.f6395l = iB;
                this.f6396m = i3 >= i4 + (-1) ? this.f6388e : iArr[((i3 + 1) * 5) + 4];
            }
        }
    }

    public final Object f() {
        int i2 = this.f6390g;
        if (i2 < this.f6391h) {
            return b(i2, this.b);
        }
        return 0;
    }

    public final int g() {
        int i2 = this.f6390g;
        if (i2 >= this.f6391h) {
            return 0;
        }
        return this.b[i2 * 5];
    }

    public final Object h(int i2, int i3) {
        int[] iArr = this.b;
        int iB = j.b(i2, iArr);
        int i4 = i2 + 1;
        int i5 = iB + i3;
        return i5 < (i4 < this.f6386c ? iArr[(i4 * 5) + 4] : this.f6388e) ? this.f6387d[i5] : androidx.compose.runtime.l.f6605a;
    }

    public final int i(int i2) {
        return this.b[i2 * 5];
    }

    public final boolean j(int i2) {
        return (this.b[(i2 * 5) + 1] & 134217728) != 0;
    }

    public final boolean k(int i2) {
        return (this.b[(i2 * 5) + 1] & 536870912) != 0;
    }

    public final boolean l(int i2) {
        return (this.b[(i2 * 5) + 1] & 1073741824) != 0;
    }

    public final Object m() {
        int i2;
        if (this.f6394k > 0 || (i2 = this.f6395l) >= this.f6396m) {
            this.n = false;
            return androidx.compose.runtime.l.f6605a;
        }
        this.n = true;
        Object[] objArr = this.f6387d;
        this.f6395l = i2 + 1;
        return objArr[i2];
    }

    public final Object n(int i2) {
        int i3 = i2 * 5;
        int[] iArr = this.b;
        int i4 = iArr[i3 + 1] & 1073741824;
        if (i4 != 0) {
            return i4 != 0 ? this.f6387d[iArr[i3 + 4]] : androidx.compose.runtime.l.f6605a;
        }
        return null;
    }

    public final int o(int i2) {
        return this.b[(i2 * 5) + 1] & 67108863;
    }

    public final Object p(int i2, int[] iArr) {
        int i3 = i2 * 5;
        int i4 = iArr[i3 + 1];
        if ((536870912 & i4) == 0) {
            return null;
        }
        return this.f6387d[Integer.bitCount(i4 >> 30) + iArr[i3 + 4]];
    }

    public final int q(int i2) {
        return this.b[(i2 * 5) + 2];
    }

    public final void r(int i2) {
        if (this.f6394k != 0) {
            o.a("Cannot reposition while in an empty region");
        }
        this.f6390g = i2;
        int[] iArr = this.b;
        int i3 = this.f6386c;
        int i4 = i2 < i3 ? iArr[(i2 * 5) + 2] : -1;
        if (i4 != this.f6392i) {
            this.f6392i = i4;
            if (i4 < 0) {
                this.f6391h = i3;
            } else {
                this.f6391h = iArr[(i4 * 5) + 3] + i4;
            }
            this.f6395l = 0;
            this.f6396m = 0;
        }
    }

    public final int s() {
        if (this.f6394k != 0) {
            o.a("Cannot skip while in an empty region");
        }
        int i2 = this.f6390g;
        int i3 = i2 * 5;
        int[] iArr = this.b;
        int i4 = iArr[i3 + 1];
        int i5 = (1073741824 & i4) != 0 ? 1 : i4 & 67108863;
        this.f6390g = iArr[i3 + 3] + i2;
        return i5;
    }

    public final void t() {
        if (!(this.f6394k == 0)) {
            o.a("Cannot skip the enclosing group while in an empty region");
        }
        this.f6390g = this.f6391h;
        this.f6395l = 0;
        this.f6396m = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f6390g);
        sb.append(", key=");
        sb.append(g());
        sb.append(", parent=");
        sb.append(this.f6392i);
        sb.append(", end=");
        return w.o(sb, this.f6391h, ')');
    }

    public final void u() {
        if (this.f6394k <= 0) {
            int i2 = this.f6392i;
            int i3 = this.f6390g;
            int i4 = i3 * 5;
            int[] iArr = this.b;
            if (iArr[i4 + 2] != i2) {
                s1.a("Invalid slot table detected");
            }
            int i5 = this.f6395l;
            int i6 = this.f6396m;
            p0 p0Var = this.f6393j;
            if (i5 == 0 && i6 == 0) {
                p0Var.c(-1);
            } else {
                p0Var.c(i5);
            }
            this.f6392i = i3;
            this.f6391h = iArr[i4 + 3] + i3;
            int i7 = i3 + 1;
            this.f6390g = i7;
            this.f6395l = j.b(i3, iArr);
            this.f6396m = i3 >= this.f6386c + (-1) ? this.f6388e : iArr[(i7 * 5) + 4];
        }
    }
}
