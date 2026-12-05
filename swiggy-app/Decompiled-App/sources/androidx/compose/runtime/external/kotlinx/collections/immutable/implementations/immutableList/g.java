package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.collection.d1;
import androidx.compose.runtime.s1;
import com.facebook.internal.x;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends kotlin.collections.k implements Collection, kotlin.jvm.internal.markers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6456a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f6457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b f6459e = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f6460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f6461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6462h;

    public g(c cVar, Object[] objArr, Object[] objArr2, int i2) {
        this.f6456a = cVar;
        this.b = objArr;
        this.f6457c = objArr2;
        this.f6458d = i2;
        this.f6460f = objArr;
        this.f6461g = objArr2;
        this.f6462h = cVar.size();
    }

    public static void b(Object[] objArr, int i2, Iterator it) {
        while (i2 < 32 && it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
    }

    public final Object A(Object[] objArr, int i2, int i3, int i4) {
        int size = size() - i2;
        Object[] objArr2 = this.f6461g;
        if (size == 1) {
            Object obj = objArr2[0];
            q(objArr, i2, i3);
            return obj;
        }
        Object obj2 = objArr2[i4];
        Object[] objArrK = k(objArr2);
        u.g(objArr2, i4, objArrK, i4 + 1, size);
        objArrK[size - 1] = null;
        this.f6460f = objArr;
        this.f6461g = objArrK;
        this.f6462h = (i2 + size) - 1;
        this.f6458d = i3;
        return obj2;
    }

    public final int B() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        Object[] objArrK = k(objArr);
        if (i2 != 0) {
            Object obj2 = objArrK[iS0];
            obj2.getClass();
            objArrK[iS0] = C((Object[]) obj2, i2 - 5, i3, obj, eVar);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.f6452a = objArrK[iS0];
        objArrK[iS0] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i2, Object[] objArr, int i3, Object[][] objArr2, int i4, Object[] objArr3) {
        Object[] objArrM;
        if (i4 < 1) {
            s1.a("requires at least one nullBuffer");
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i5 = i2 & 31;
        int size = ((collection.size() + i2) - 1) & 31;
        int i6 = (i3 - i5) + size;
        if (i6 < 32) {
            u.g(objArrK, size + 1, objArr3, i5, i3);
        } else {
            int i7 = i6 - 31;
            if (i4 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i4--;
                objArr2[i4] = objArrM;
            }
            int i8 = i3 - i7;
            u.g(objArrK, 0, objArr3, i8, i3);
            u.g(objArrK, size + 1, objArrM, i5, i8);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        b(objArrK, i5, it);
        for (int i9 = 1; i9 < i4; i9++) {
            Object[] objArrM2 = m();
            b(objArrM2, 0, it);
            objArr2[i9] = objArrM2;
        }
        b(objArr3, 0, it);
    }

    public final int E() {
        int size = size();
        return size <= 32 ? size : size - ((size - 1) & (-32));
    }

    public final c a() {
        c fVar;
        Object[] objArr = this.f6460f;
        if (objArr == this.b && this.f6461g == this.f6457c) {
            fVar = this.f6456a;
        } else {
            this.f6459e = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b();
            this.b = objArr;
            Object[] objArr2 = this.f6461g;
            this.f6457c = objArr2;
            if (objArr == null) {
                fVar = objArr2.length == 0 ? j.b : new j(Arrays.copyOf(this.f6461g, size()));
            } else {
                Object[] objArr3 = this.f6460f;
                objArr3.getClass();
                fVar = new f(size(), this.f6458d, objArr3, this.f6461g);
            }
        }
        this.f6456a = fVar;
        return fVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        x.z(i2, size());
        if (i2 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            h(obj, this.f6460f, i2 - iB);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f6460f;
        objArr.getClass();
        h(eVar.f6452a, f(objArr, this.f6458d, i2, obj, eVar), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Collection collection2;
        Object[] objArrM;
        x.z(i2, size());
        if (i2 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i3 = (i2 >> 5) << 5;
        int size = ((collection.size() + (size() - i3)) - 1) / 32;
        if (size == 0) {
            B();
            int i4 = i2 & 31;
            int size2 = ((collection.size() + i2) - 1) & 31;
            Object[] objArr = this.f6461g;
            Object[] objArrK = k(objArr);
            u.g(objArr, size2 + 1, objArrK, i4, E());
            b(objArrK, i4, collection.iterator());
            this.f6461g = objArrK;
            this.f6462h = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i2 >= B()) {
            objArrM = m();
            collection2 = collection;
            D(collection2, i2, this.f6461g, iE, objArr2, size, objArrM);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.f6461g;
            if (size3 > iE) {
                int i5 = size3 - iE;
                Object[] objArrL = l(i5, objArr3);
                d(collection2, i2, i5, objArr2, size, objArrL);
                objArr2 = objArr2;
                objArrM = objArrL;
            } else {
                objArrM = m();
                int i6 = iE - size3;
                u.g(objArr3, 0, objArrM, i6, iE);
                int i7 = 32 - i6;
                Object[] objArrL2 = l(i7, this.f6461g);
                int i8 = size - 1;
                objArr2[i8] = objArrL2;
                d(collection2, i2, i7, objArr2, i8, objArrL2);
                collection2 = collection2;
            }
        }
        this.f6460f = s(this.f6460f, i3, objArr2);
        this.f6461g = objArrM;
        this.f6462h = collection2.size() + size();
        return true;
    }

    public final int c() {
        return ((AbstractList) this).modCount;
    }

    public final void d(Collection collection, int i2, int i3, Object[][] objArr, int i4, Object[] objArr2) {
        if (this.f6460f == null) {
            defpackage.e.f("root is null");
            return;
        }
        int i5 = i2 >> 5;
        a aVarJ = j(B() >> 5);
        int i6 = i4;
        Object[] objArrL = objArr2;
        while (aVarJ.b - 1 != i5) {
            Object[] objArr3 = (Object[]) aVarJ.previous();
            u.g(objArr3, 0, objArrL, 32 - i3, 32);
            objArrL = l(i3, objArr3);
            i6--;
            objArr[i6] = objArrL;
        }
        Object[] objArr4 = (Object[]) aVarJ.previous();
        int iB = i4 - (((B() >> 5) - 1) - i5);
        if (iB < i4) {
            objArr2 = objArr[iB];
            objArr2.getClass();
        }
        D(collection, i2, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] f(Object[] objArr, int i2, int i3, Object obj, e eVar) {
        Object obj2;
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        if (i2 == 0) {
            eVar.f6452a = objArr[31];
            Object[] objArrK = k(objArr);
            u.g(objArr, iS0 + 1, objArrK, iS0, 31);
            objArrK[iS0] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        Object obj3 = objArrK2[iS0];
        obj3.getClass();
        objArrK2[iS0] = f((Object[]) obj3, i4, i3, obj, eVar);
        while (true) {
            iS0++;
            if (iS0 >= 32 || (obj2 = objArrK2[iS0]) == null) {
                break;
            }
            objArrK2[iS0] = f((Object[]) obj2, i4, 0, eVar.f6452a, eVar);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        x.y(i2, size());
        if (B() <= i2) {
            objArr = this.f6461g;
        } else {
            Object[] objArr2 = this.f6460f;
            objArr2.getClass();
            for (int i3 = this.f6458d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[com.google.android.play.core.appupdate.b.s0(i2, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // kotlin.collections.k
    /* JADX INFO: renamed from: getSize */
    public final int getB() {
        return this.f6462h;
    }

    public final void h(Object obj, Object[] objArr, int i2) {
        int iE = E();
        Object[] objArrK = k(this.f6461g);
        Object[] objArr2 = this.f6461g;
        if (iE >= 32) {
            Object obj2 = objArr2[31];
            u.g(objArr2, i2 + 1, objArrK, i2, 31);
            objArrK[i2] = obj;
            t(objArr, objArrK, n(obj2));
            return;
        }
        u.g(objArr2, i2 + 1, objArrK, i2, iE);
        objArrK[i2] = obj;
        this.f6460f = objArr;
        this.f6461g = objArrK;
        this.f6462h = size() + 1;
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f6459e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(int i2) {
        Object[] objArr = this.f6460f;
        if (objArr == null) {
            defpackage.e.f("Invalid root");
            return null;
        }
        int iB = B() >> 5;
        x.z(i2, iB);
        int i3 = this.f6458d;
        return i3 == 0 ? new d(objArr, i2) : new k(objArr, i2, iB, i3 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        u.i(objArr, 0, objArrM, length, 6);
        return objArrM;
    }

    public final Object[] l(int i2, Object[] objArr) {
        if (i(objArr)) {
            u.g(objArr, i2, objArr, 0, 32 - i2);
            return objArr;
        }
        Object[] objArrM = m();
        u.g(objArr, i2, objArrM, 0, 32 - i2);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        x.z(i2, size());
        return new i(this, i2);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f6459e;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f6459e;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i2, int i3) {
        if (i3 < 0) {
            s1.a("shift should be positive");
        }
        if (i3 == 0) {
            return objArr;
        }
        int iS0 = com.google.android.play.core.appupdate.b.s0(i2, i3);
        Object obj = objArr[iS0];
        obj.getClass();
        Object objO = o((Object[]) obj, i2, i3 - 5);
        if (iS0 < 31) {
            int i4 = iS0 + 1;
            if (objArr[i4] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrM = m();
                u.g(objArr, 0, objArrM, 0, i4);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iS0]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iS0] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i2, int i3, e eVar) {
        Object[] objArrP;
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3 - 1, i2);
        if (i2 == 5) {
            eVar.f6452a = objArr[iS0];
            objArrP = null;
        } else {
            Object obj = objArr[iS0];
            obj.getClass();
            objArrP = p((Object[]) obj, i2 - 5, i3, eVar);
        }
        if (objArrP == null && iS0 == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iS0] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i2, int i3) {
        if (i3 == 0) {
            this.f6460f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f6461g = objArr;
            this.f6462h = i2;
            this.f6458d = i3;
            return;
        }
        e eVar = new e(null);
        objArr.getClass();
        Object[] objArrP = p(objArr, i3, i2, eVar);
        objArrP.getClass();
        Object obj = eVar.f6452a;
        obj.getClass();
        this.f6461g = (Object[]) obj;
        this.f6462h = i2;
        if (objArrP[1] == null) {
            this.f6460f = (Object[]) objArrP[0];
            this.f6458d = i3 - 5;
        } else {
            this.f6460f = objArrP;
            this.f6458d = i3;
        }
    }

    public final Object[] r(Object[] objArr, int i2, int i3, Iterator it) {
        if (!it.hasNext()) {
            s1.a("invalid buffersIterator");
        }
        if (!(i3 >= 0)) {
            s1.a("negative shift");
        }
        if (i3 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iS0 = com.google.android.play.core.appupdate.b.s0(i2, i3);
        int i4 = i3 - 5;
        objArrK[iS0] = r((Object[]) objArrK[iS0], i2, i4, it);
        while (true) {
            iS0++;
            if (iS0 >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iS0] = r((Object[]) objArrK[iS0], 0, i4, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new b(1, collection));
    }

    @Override // kotlin.collections.k
    public final Object removeAt(int i2) {
        x.y(i2, size());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            return A(this.f6460f, iB, this.f6458d, i2 - iB);
        }
        e eVar = new e(this.f6461g[0]);
        Object[] objArr = this.f6460f;
        objArr.getClass();
        A(z(objArr, this.f6458d, i2, eVar), iB, this.f6458d, 0);
        return eVar.f6452a;
    }

    public final Object[] s(Object[] objArr, int i2, Object[][] objArr2) {
        d1 d1Var = new d1(objArr2);
        int i3 = i2 >> 5;
        int i4 = this.f6458d;
        Object[] objArrR = i3 < (1 << i4) ? r(objArr, i2, i4, d1Var) : k(objArr);
        while (d1Var.hasNext()) {
            this.f6458d += 5;
            objArrR = n(objArrR);
            int i5 = this.f6458d;
            r(objArrR, 1 << i5, i5, d1Var);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        x.y(i2, size());
        if (B() > i2) {
            e eVar = new e(null);
            Object[] objArr = this.f6460f;
            objArr.getClass();
            this.f6460f = C(objArr, this.f6458d, i2, obj, eVar);
            return eVar.f6452a;
        }
        Object[] objArrK = k(this.f6461g);
        if (objArrK != this.f6461g) {
            ((AbstractList) this).modCount++;
        }
        int i3 = i2 & 31;
        Object obj2 = objArrK[i3];
        objArrK[i3] = obj;
        this.f6461g = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i2 = this.f6458d;
        if (size > (1 << i2)) {
            this.f6460f = u(this.f6458d + 5, n(objArr), objArr2);
            this.f6461g = objArr3;
            this.f6458d += 5;
            this.f6462h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f6460f = objArr2;
            this.f6461g = objArr3;
            this.f6462h = size() + 1;
        } else {
            this.f6460f = u(i2, objArr, objArr2);
            this.f6461g = objArr3;
            this.f6462h = size() + 1;
        }
    }

    public final Object[] u(int i2, Object[] objArr, Object[] objArr2) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(size() - 1, i2);
        Object[] objArrK = k(objArr);
        if (i2 == 5) {
            objArrK[iS0] = objArr2;
            return objArrK;
        }
        objArrK[iS0] = u(i2 - 5, (Object[]) objArrK[iS0], objArr2);
        return objArrK;
    }

    public final int v(Function1 function1, Object[] objArr, int i2, int i3, e eVar, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = eVar.f6452a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj2 = objArr[i4];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i3 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i3 = 0;
                }
                objArrM[i3] = obj2;
                i3++;
            }
        }
        eVar.f6452a = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i3;
    }

    public final int w(Function1 function1, Object[] objArr, int i2, e eVar) {
        Object[] objArrK = objArr;
        int i3 = i2;
        boolean z = false;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrK = k(objArr);
                    z = true;
                    i3 = i4;
                }
            } else if (z) {
                objArrK[i3] = obj;
                i3++;
            }
        }
        eVar.f6452a = objArrK;
        return i3;
    }

    public final int x(Function1 function1, int i2, e eVar) {
        int iW = w(function1, this.f6461g, i2, eVar);
        Object obj = eVar.f6452a;
        if (iW == i2) {
            return i2;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i2, (Object) null);
        this.f6461g = objArr;
        this.f6462h = size() - (i2 - iW);
        return iW;
    }

    public final boolean y(Function1 function1) {
        int i2;
        Function1 function2 = function1;
        int iE = E();
        Object[] objArrO = null;
        e eVar = new e(null);
        boolean z = false;
        if (this.f6460f != null) {
            a aVarJ = j(0);
            int iW = 32;
            while (iW == 32 && aVarJ.hasNext()) {
                iW = w(function2, (Object[]) aVarJ.next(), 32, eVar);
            }
            if (iW == 32) {
                int iX = x(function2, iE, eVar);
                if (iX == 0) {
                    q(this.f6460f, size(), this.f6458d);
                }
                if (iX != iE) {
                }
            } else {
                int i3 = (aVarJ.b - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (aVarJ.hasNext()) {
                    iV = v(function2, (Object[]) aVarJ.next(), 32, iV, eVar, arrayList2, arrayList);
                    function2 = function1;
                }
                int iV2 = v(function1, this.f6461g, iE, iV, eVar, arrayList2, arrayList);
                Object obj = eVar.f6452a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrR = this.f6460f;
                if (zIsEmpty) {
                    objArrR.getClass();
                } else {
                    objArrR = r(objArrR, i3, this.f6458d, arrayList.iterator());
                }
                int size = i3 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    s1.a("invalid size");
                }
                if (size == 0) {
                    this.f6458d = 0;
                } else {
                    int i4 = size - 1;
                    while (true) {
                        i2 = this.f6458d;
                        if ((i4 >> i2) != 0) {
                            break;
                        }
                        this.f6458d = i2 - 5;
                        Object[] objArr2 = objArrR[0];
                        objArr2.getClass();
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i4, i2);
                }
                this.f6460f = objArrO;
                this.f6461g = objArr;
                this.f6462h = size + iV2;
            }
            z = true;
        } else if (x(function2, iE, eVar) != iE) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] z(Object[] objArr, int i2, int i3, e eVar) {
        int iS0 = com.google.android.play.core.appupdate.b.s0(i3, i2);
        if (i2 == 0) {
            Object obj = objArr[iS0];
            Object[] objArrK = k(objArr);
            u.g(objArr, iS0, objArrK, iS0 + 1, 32);
            objArrK[31] = eVar.f6452a;
            eVar.f6452a = obj;
            return objArrK;
        }
        int iS1 = objArr[31] == null ? com.google.android.play.core.appupdate.b.s0(B() - 1, i2) : 31;
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        int i5 = iS0 + 1;
        if (i5 <= iS1) {
            while (true) {
                Object obj2 = objArrK2[iS1];
                obj2.getClass();
                objArrK2[iS1] = z((Object[]) obj2, i4, 0, eVar);
                if (iS1 == i5) {
                    break;
                }
                iS1--;
            }
        }
        Object obj3 = objArrK2[iS0];
        obj3.getClass();
        objArrK2[iS0] = z((Object[]) obj3, i4, i3, eVar);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.f6461g);
            objArrK[iE] = obj;
            this.f6461g = objArrK;
            this.f6462h = size() + 1;
        } else {
            t(this.f6460f, this.f6461g, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.f6461g);
            b(objArrK, iE, it);
            this.f6461g = objArrK;
            this.f6462h = collection.size() + size();
            return true;
        }
        int size = ((collection.size() + iE) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrK2 = k(this.f6461g);
        b(objArrK2, iE, it);
        objArr[0] = objArrK2;
        for (int i2 = 1; i2 < size; i2++) {
            Object[] objArrM = m();
            b(objArrM, 0, it);
            objArr[i2] = objArrM;
        }
        this.f6460f = s(this.f6460f, B(), objArr);
        Object[] objArrM2 = m();
        b(objArrM2, 0, it);
        this.f6461g = objArrM2;
        this.f6462h = collection.size() + size();
        return true;
    }
}
