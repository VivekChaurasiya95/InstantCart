package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.s1;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f6453a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6455d;

    public f(int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f6453a = objArr;
        this.b = objArr2;
        this.f6454c = i2;
        this.f6455d = i3;
        if (!(size() > 32)) {
            s1.a("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        size();
        size();
        int length = objArr2.length;
    }

    public static Object[] j(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        if (i2 == 0) {
            Object[] objArrCopyOf = iS0 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            u.g(objArr, iS0 + 1, objArrCopyOf, iS0, 31);
            eVar.f6452a = objArr[31];
            objArrCopyOf[iS0] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i2 - 5;
        Object obj2 = objArr[iS0];
        obj2.getClass();
        objArrCopyOf2[iS0] = j((Object[]) obj2, i4, i3, obj, eVar);
        while (true) {
            iS0++;
            if (iS0 >= 32 || objArrCopyOf2[iS0] == null) {
                break;
            }
            Object obj3 = objArr[iS0];
            obj3.getClass();
            objArrCopyOf2[iS0] = j((Object[]) obj3, i4, 0, eVar.f6452a, eVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] l(Object[] objArr, int i2, int i3, e eVar) {
        Object[] objArrL;
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        if (i2 == 5) {
            eVar.f6452a = objArr[iS0];
            objArrL = null;
        } else {
            Object obj = objArr[iS0];
            obj.getClass();
            objArrL = l((Object[]) obj, i2 - 5, i3, eVar);
        }
        if (objArrL == null && iS0 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iS0] = objArrL;
        return objArrCopyOf;
    }

    public static Object[] r(int i2, int i3, Object obj, Object[] objArr) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i2 == 0) {
            objArrCopyOf[iS0] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iS0];
        obj2.getClass();
        objArrCopyOf[iS0] = r(i2 - 5, i3, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c a(int i2, Object obj) {
        x.z(i2, size());
        if (i2 == size()) {
            return b(obj);
        }
        int iQ = q();
        Object[] objArr = this.f6453a;
        if (i2 >= iQ) {
            return k(obj, objArr, i2 - iQ);
        }
        e eVar = new e(null);
        return k(eVar.f6452a, j(objArr, this.f6455d, i2, obj, eVar), 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c b(Object obj) {
        int size = size() - q();
        Object[] objArr = this.f6453a;
        Object[] objArr2 = this.b;
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[size] = obj;
            return new f(size() + 1, this.f6455d, objArr, objArrCopyOf);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return m(objArr, objArr2, objArr3);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final g d() {
        return new g(this, this.f6453a, this.b, this.f6455d);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c f(b bVar) {
        g gVar = new g(this, this.f6453a, this.b, this.f6455d);
        gVar.y(bVar);
        return gVar.a();
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        x.y(i2, size());
        if (q() <= i2) {
            objArr = this.b;
        } else {
            Object[] objArr2 = this.f6453a;
            for (int i3 = this.f6455d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[com.google.android.play.core.appupdate.b.s0(i2, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f6454c;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c h(int i2) {
        x.y(i2, size());
        int iQ = q();
        int i3 = this.f6455d;
        Object[] objArr = this.f6453a;
        return i2 >= iQ ? p(objArr, iQ, i3, i2 - iQ) : p(o(objArr, i3, i2, new e(this.b[0])), iQ, i3, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c i(int i2, Object obj) {
        x.y(i2, size());
        int iQ = q();
        Object[] objArr = this.f6453a;
        Object[] objArr2 = this.b;
        int i3 = this.f6455d;
        if (iQ > i2) {
            return new f(size(), i3, r(i3, i2, obj, objArr), objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i2 & 31] = obj;
        return new f(size(), i3, objArr, objArrCopyOf);
    }

    public final f k(Object obj, Object[] objArr, int i2) {
        int size = size() - q();
        Object[] objArr2 = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (size < 32) {
            u.g(objArr2, i2 + 1, objArrCopyOf, i2, size);
            objArrCopyOf[i2] = obj;
            return new f(size() + 1, this.f6455d, objArr, objArrCopyOf);
        }
        Object obj2 = objArr2[31];
        u.g(objArr2, i2 + 1, objArrCopyOf, i2, size - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m(objArr, objArrCopyOf, objArr3);
    }

    @Override // kotlin.collections.f, java.util.List
    public final ListIterator listIterator(int i2) {
        x.z(i2, size());
        return new h(this.f6453a, i2, this.b, size(), (this.f6455d / 5) + 1);
    }

    public final f m(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i2 = this.f6455d;
        if (size <= (1 << i2)) {
            return new f(size() + 1, i2, n(i2, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i3 = i2 + 5;
        return new f(size() + 1, i3, n(i3, objArr4, objArr2), objArr3);
    }

    public final Object[] n(int i2, Object[] objArr, Object[] objArr2) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(size() - 1, i2);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i2 == 5) {
            objArrCopyOf[iS0] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iS0] = n(i2 - 5, (Object[]) objArrCopyOf[iS0], objArr2);
        return objArrCopyOf;
    }

    public final Object[] o(Object[] objArr, int i2, int i3, e eVar) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        if (i2 == 0) {
            Object[] objArrCopyOf = iS0 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            u.g(objArr, iS0, objArrCopyOf, iS0 + 1, 32);
            objArrCopyOf[31] = eVar.f6452a;
            eVar.f6452a = objArr[iS0];
            return objArrCopyOf;
        }
        int iS1 = objArr[31] == null ? com.google.android.play.core.appupdate.b.s0(q() - 1, i2) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i2 - 5;
        int i5 = iS0 + 1;
        if (i5 <= iS1) {
            while (true) {
                Object obj = objArrCopyOf2[iS1];
                obj.getClass();
                objArrCopyOf2[iS1] = o((Object[]) obj, i4, 0, eVar);
                if (iS1 == i5) {
                    break;
                }
                iS1--;
            }
        }
        Object obj2 = objArrCopyOf2[iS0];
        obj2.getClass();
        objArrCopyOf2[iS0] = o((Object[]) obj2, i4, i3, eVar);
        return objArrCopyOf2;
    }

    public final c p(Object[] objArr, int i2, int i3, int i4) {
        int size = size() - i2;
        if (size != 1) {
            Object[] objArr2 = this.b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = size - 1;
            if (i4 < i5) {
                u.g(objArr2, i4, objArrCopyOf, i4 + 1, size);
            }
            objArrCopyOf[i5] = null;
            return new f((i2 + size) - 1, i3, objArr, objArrCopyOf);
        }
        if (i3 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new j(objArr);
        }
        e eVar = new e(null);
        Object[] objArrL = l(objArr, i3, i2 - 1, eVar);
        objArrL.getClass();
        Object obj = eVar.f6452a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrL[1] != null) {
            return new f(i2, i3, objArrL, objArr3);
        }
        Object obj2 = objArrL[0];
        obj2.getClass();
        return new f(i2, i3 - 5, (Object[]) obj2, objArr3);
    }

    public final int q() {
        return (size() - 1) & (-32);
    }
}
