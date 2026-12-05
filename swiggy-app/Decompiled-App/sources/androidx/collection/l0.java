package androidx.collection;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f2162a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j0 f2163c;

    public l0(int i2) {
        this.f2162a = i2 == 0 ? u0.f2201a : new Object[i2];
    }

    public final void a(Object obj) {
        int i2 = this.b + 1;
        Object[] objArr = this.f2162a;
        if (objArr.length < i2) {
            m(i2, objArr);
        }
        Object[] objArr2 = this.f2162a;
        int i3 = this.b;
        objArr2[i3] = obj;
        this.b = i3 + 1;
    }

    public final void b(l0 l0Var) {
        l0Var.getClass();
        if (l0Var.h()) {
            return;
        }
        int i2 = this.b + l0Var.b;
        Object[] objArr = this.f2162a;
        if (objArr.length < i2) {
            m(i2, objArr);
        }
        kotlin.collections.u.g(l0Var.f2162a, this.b, this.f2162a, 0, l0Var.b);
        this.b += l0Var.b;
    }

    public final void c(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i2 = this.b;
        int size = list.size() + i2;
        Object[] objArr = this.f2162a;
        if (objArr.length < size) {
            m(size, objArr);
        }
        Object[] objArr2 = this.f2162a;
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            objArr2[i3 + i2] = list.get(i3);
        }
        this.b = list.size() + this.b;
    }

    public final void d() {
        kotlin.collections.u.l(0, this.b, null, this.f2162a);
        this.b = 0;
    }

    public final Object e() {
        if (!h()) {
            return this.f2162a[0];
        }
        in.swiggy.android.swiggylynx.utils.f.T("ObjectList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l0) {
            l0 l0Var = (l0) obj;
            int i2 = l0Var.b;
            int i3 = this.b;
            if (i2 == i3) {
                Object[] objArr = this.f2162a;
                Object[] objArr2 = l0Var.f2162a;
                IntRange intRangeK = kotlin.ranges.r.k(0, i3);
                int i4 = intRangeK.f87487a;
                int i5 = intRangeK.b;
                if (i4 > i5) {
                    return true;
                }
                while (Intrinsics.e(objArr[i4], objArr2[i4])) {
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

    public final Object f(int i2) {
        if (i2 >= 0 && i2 < this.b) {
            return this.f2162a[i2];
        }
        o(i2);
        throw null;
    }

    public final int g(Object obj) {
        Object[] objArr = this.f2162a;
        int i2 = 0;
        if (obj == null) {
            int i3 = this.b;
            while (i2 < i3) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int i4 = this.b;
        while (i2 < i4) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final boolean h() {
        return this.b == 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f2162a;
        int i2 = this.b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final boolean i() {
        return this.b != 0;
    }

    public final boolean j(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return false;
        }
        k(iG);
        return true;
    }

    public final Object k(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.b)) {
            o(i2);
            throw null;
        }
        Object[] objArr = this.f2162a;
        Object obj = objArr[i2];
        if (i2 != i3 - 1) {
            kotlin.collections.u.g(objArr, i2, objArr, i2 + 1, i3);
        }
        int i4 = this.b - 1;
        this.b = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void l(int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 > (i4 = this.b) || i3 < 0 || i3 > i4) {
            StringBuilder sbU = defpackage.w.u("Start (", ") and end (", i2, i3, ") must be in 0..");
            sbU.append(this.b);
            in.swiggy.android.swiggylynx.utils.f.S(sbU.toString());
            throw null;
        }
        if (i3 < i2) {
            in.swiggy.android.swiggylynx.utils.f.Q("Start (" + i2 + ") is more than end (" + i3 + ')');
            throw null;
        }
        if (i3 != i2) {
            if (i3 < i4) {
                Object[] objArr = this.f2162a;
                kotlin.collections.u.g(objArr, i2, objArr, i3, i4);
            }
            int i5 = this.b;
            int i6 = i5 - (i3 - i2);
            kotlin.collections.u.l(i6, i5, null, this.f2162a);
            this.b = i6;
        }
    }

    public final void m(int i2, Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i2, (length * 3) / 2)];
        kotlin.collections.u.g(objArr, 0, objArr2, 0, length);
        this.f2162a = objArr2;
    }

    public final Object n(int i2, Object obj) {
        if (i2 < 0 || i2 >= this.b) {
            o(i2);
            throw null;
        }
        Object[] objArr = this.f2162a;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final void o(int i2) {
        StringBuilder sbR = defpackage.w.r(i2, "Index ", " must be in 0..");
        sbR.append(this.b - 1);
        in.swiggy.android.swiggylynx.utils.f.S(sbR.toString());
        throw null;
    }

    public final String toString() {
        Function1<Object, CharSequence> function1 = new Function1<Object, CharSequence>() { // from class: androidx.collection.ObjectList$toString$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return obj == this.b ? "(this)" : String.valueOf(obj);
            }
        };
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f2162a;
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) function1.invoke(obj));
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ l0() {
        this(16);
    }
}
