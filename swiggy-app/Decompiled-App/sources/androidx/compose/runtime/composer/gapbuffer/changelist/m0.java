package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6351a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6353d;

    public m0(int i2) {
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(i2 - 1));
        this.f6351a = iNumberOfLeadingZeros - 1;
        this.f6352c = (int) (0.75f * iNumberOfLeadingZeros);
        this.f6353d = new Object[iNumberOfLeadingZeros];
    }

    public void a(io.reactivex.disposables.b bVar) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f6353d;
        int i2 = this.f6351a;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i3 = (iHashCode ^ (iHashCode >>> 16)) & i2;
        Object obj3 = objArr[i3];
        if (obj3 != null) {
            if (obj3.equals(bVar)) {
                return;
            }
            do {
                i3 = (i3 + 1) & i2;
                obj2 = objArr[i3];
                if (obj2 == null) {
                }
            } while (!obj2.equals(bVar));
            return;
        }
        objArr[i3] = bVar;
        int i4 = this.b + 1;
        this.b = i4;
        if (i4 < this.f6352c) {
            return;
        }
        Object[] objArr2 = (Object[]) this.f6353d;
        int length = objArr2.length;
        int i5 = length << 1;
        int i6 = i5 - 1;
        Object[] objArr3 = new Object[i5];
        while (true) {
            int i7 = i4 - 1;
            if (i4 == 0) {
                this.f6351a = i6;
                this.f6352c = (int) (i5 * 0.75f);
                this.f6353d = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int iHashCode2 = obj.hashCode() * (-1640531527);
            int i8 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i6;
            if (objArr3[i8] != null) {
                do {
                    i8 = (i8 + 1) & i6;
                } while (objArr3[i8] != null);
            }
            objArr3[i8] = objArr2[length];
            i4 = i7;
        }
    }

    public void b(int i2, int i3) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("Layout positions must be non-negative");
            return;
        }
        if (i3 < 0) {
            com.google.gson.internal.c.t("Pixel distance must be non-negative");
            return;
        }
        int i4 = this.f6352c;
        int i5 = i4 * 2;
        int[] iArr = (int[]) this.f6353d;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f6353d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i5 >= iArr.length) {
            int[] iArr3 = new int[i4 * 4];
            this.f6353d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.f6353d;
        iArr4[i5] = i2;
        iArr4[i5 + 1] = i3;
        this.f6352c++;
    }

    public void c(RecyclerView recyclerView, boolean z) {
        this.f6352c = 0;
        int[] iArr = (int[]) this.f6353d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        d1 d1Var = recyclerView.n;
        if (recyclerView.f11358m == null || d1Var == null || !d1Var.f11426i) {
            return;
        }
        if (z) {
            if (!recyclerView.f11350e.t()) {
                d1Var.u(recyclerView.f11358m.e(), this);
            }
        } else if (!recyclerView.W()) {
            d1Var.t(this.f6351a, this.b, recyclerView.p1, this);
        }
        int i2 = this.f6352c;
        if (i2 > d1Var.f11427j) {
            d1Var.f11427j = i2;
            d1Var.f11428k = z;
            recyclerView.f11348c.n();
        }
    }

    public int d(int i2) {
        return ((n0) this.f6353d).f6357f[this.b + i2];
    }

    public Object e(int i2) {
        return ((n0) this.f6353d).f6359h[this.f6352c + i2];
    }

    public void f(Object[] objArr, int i2, int i3) {
        int i4;
        Object obj;
        this.b--;
        while (true) {
            int i5 = i2 + 1;
            while (true) {
                i4 = i5 & i3;
                obj = objArr[i4];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i6 = (iHashCode ^ (iHashCode >>> 16)) & i3;
                    if (i2 > i4) {
                        if (i2 >= i6 && i6 > i4) {
                            break;
                        } else {
                            i5 = i4 + 1;
                        }
                    } else if (i2 >= i6 || i6 > i4) {
                        break;
                    } else {
                        i5 = i4 + 1;
                    }
                } else {
                    objArr[i2] = null;
                    return;
                }
            }
            objArr[i2] = obj;
            i2 = i4;
        }
    }
}
