package kotlinx.collections.immutable.implementations.immutableList;

import androidx.collection.d1;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.k;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends k implements List, Collection, kotlin.jvm.internal.markers.b, kotlin.jvm.internal.markers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f87612a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f87613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlinx.collections.immutable.internal.b f87615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f87616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f87617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f87618h;

    public d(a aVar, Object[] objArr, Object[] objArr2, int i2) {
        objArr2.getClass();
        this.f87612a = aVar;
        this.b = objArr;
        this.f87613c = objArr2;
        this.f87614d = i2;
        this.f87615e = new kotlinx.collections.immutable.internal.b();
        this.f87616f = objArr;
        this.f87617g = objArr2;
        this.f87618h = aVar.size();
    }

    public static void b(Object[] objArr, int i2, Iterator it) {
        while (i2 < 32 && it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
    }

    public final int A() {
        if (size() <= 32) {
            return 0;
        }
        return (size() - 1) & (-32);
    }

    public final Object[] B(Object[] objArr, int i2, int i3, Object obj, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        int iB = org.jetbrains.compose.resources.a.b(i3, i2);
        Object[] objArrK = k(objArr);
        if (i2 != 0) {
            Object obj2 = objArrK[iB];
            obj2.getClass();
            objArrK[iB] = B((Object[]) obj2, i2 - 5, i3, obj, dVar);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        dVar.b = objArrK[iB];
        objArrK[iB] = obj;
        return objArrK;
    }

    public final void C(Collection collection, int i2, Object[] objArr, int i3, Object[][] objArr2, int i4, Object[] objArr3) {
        Object[] objArrM;
        if (i4 < 1) {
            defpackage.e.f("Check failed.");
            return;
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

    public final int D() {
        int size = size();
        return size <= 32 ? size : size - ((size - 1) & (-32));
    }

    public final a a() {
        a cVar;
        Object[] objArr = this.f87616f;
        if (objArr == this.b && this.f87617g == this.f87613c) {
            cVar = this.f87612a;
        } else {
            this.f87615e = new kotlinx.collections.immutable.internal.b();
            this.b = objArr;
            Object[] objArr2 = this.f87617g;
            this.f87613c = objArr2;
            if (objArr == null) {
                cVar = objArr2.length == 0 ? g.b : new g(Arrays.copyOf(this.f87617g, size()));
            } else {
                Object[] objArr3 = this.f87616f;
                objArr3.getClass();
                cVar = new c(size(), this.f87614d, objArr3, this.f87617g);
            }
        }
        this.f87612a = cVar;
        return cVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        androidx.camera.core.c.i(i2, size());
        if (i2 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iA = A();
        if (i2 >= iA) {
            h(obj, this.f87616f, i2 - iA);
            return;
        }
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(null, 5);
        Object[] objArr = this.f87616f;
        objArr.getClass();
        h(dVar.b, d(objArr, this.f87614d, i2, obj, dVar), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Collection collection2;
        Object[] objArrM;
        collection.getClass();
        androidx.camera.core.c.i(i2, size());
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
            A();
            int i4 = i2 & 31;
            int size2 = ((collection.size() + i2) - 1) & 31;
            Object[] objArr = this.f87617g;
            Object[] objArrK = k(objArr);
            u.g(objArr, size2 + 1, objArrK, i4, D());
            b(objArrK, i4, collection.iterator());
            this.f87617g = objArrK;
            this.f87618h = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iD = D();
        int size3 = collection.size() + size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i2 >= A()) {
            objArrM = m();
            collection2 = collection;
            C(collection2, i2, this.f87617g, iD, objArr2, size, objArrM);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.f87617g;
            if (size3 > iD) {
                int i5 = size3 - iD;
                Object[] objArrL = l(i5, objArr3);
                f(collection2, i2, i5, objArr2, size, objArrL);
                objArr2 = objArr2;
                objArrM = objArrL;
            } else {
                objArrM = m();
                int i6 = iD - size3;
                u.g(objArr3, 0, objArrM, i6, iD);
                int i7 = 32 - i6;
                Object[] objArrL2 = l(i7, this.f87617g);
                int i8 = size - 1;
                objArr2[i8] = objArrL2;
                f(collection2, i2, i7, objArr2, i8, objArrL2);
                collection2 = collection2;
            }
        }
        this.f87616f = s(this.f87616f, i3, objArr2);
        this.f87617g = objArrM;
        this.f87618h = collection2.size() + size();
        return true;
    }

    public final int c() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] d(Object[] objArr, int i2, int i3, Object obj, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        Object obj2;
        int iB = org.jetbrains.compose.resources.a.b(i3, i2);
        if (i2 == 0) {
            dVar.b = objArr[31];
            Object[] objArrK = k(objArr);
            u.g(objArr, iB + 1, objArrK, iB, 31);
            objArrK[iB] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        Object obj3 = objArrK2[iB];
        obj3.getClass();
        objArrK2[iB] = d((Object[]) obj3, i4, i3, obj, dVar);
        while (true) {
            iB++;
            if (iB >= 32 || (obj2 = objArrK2[iB]) == null) {
                break;
            }
            objArrK2[iB] = d((Object[]) obj2, i4, 0, dVar.b, dVar);
        }
        return objArrK2;
    }

    public final void f(Collection collection, int i2, int i3, Object[][] objArr, int i4, Object[] objArr2) {
        if (this.f87616f == null) {
            defpackage.e.f("Required value was null.");
            return;
        }
        int i5 = i2 >> 5;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarJ = j(A() >> 5);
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
        int iA = i4 - (((A() >> 5) - 1) - i5);
        if (iA < i4) {
            objArr2 = objArr[iA];
            objArr2.getClass();
        }
        C(collection, i2, objArr4, 32, objArr, iA, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        androidx.camera.core.c.h(i2, size());
        if (A() <= i2) {
            objArr = this.f87617g;
        } else {
            Object[] objArr2 = this.f87616f;
            objArr2.getClass();
            for (int i3 = this.f87614d; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[org.jetbrains.compose.resources.a.b(i2, i3)];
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
        return this.f87618h;
    }

    public final void h(Object obj, Object[] objArr, int i2) {
        int iD = D();
        Object[] objArrK = k(this.f87617g);
        Object[] objArr2 = this.f87617g;
        if (iD >= 32) {
            Object obj2 = objArr2[31];
            u.g(objArr2, i2 + 1, objArrK, i2, 31);
            objArrK[i2] = obj;
            t(objArr, objArrK, n(obj2));
            return;
        }
        u.g(objArr2, i2 + 1, objArrK, i2, iD);
        objArrK[i2] = obj;
        this.f87616f = objArr;
        this.f87617g = objArrK;
        this.f87618h = size() + 1;
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f87615e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a j(int i2) {
        if (this.f87616f == null) {
            defpackage.e.f("Required value was null.");
            return null;
        }
        int iA = A() >> 5;
        androidx.camera.core.c.i(i2, iA);
        int i3 = this.f87614d;
        Object[] objArr = this.f87616f;
        if (i3 == 0) {
            objArr.getClass();
            return new b(objArr, i2);
        }
        objArr.getClass();
        return new h(objArr, i2, iA, i3 / 5);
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
        androidx.camera.core.c.i(i2, size());
        return new f(this, i2);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f87615e;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f87615e;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i2, int i3) {
        if (i3 < 0) {
            defpackage.e.f("Check failed.");
            return null;
        }
        if (i3 == 0) {
            return objArr;
        }
        int iB = org.jetbrains.compose.resources.a.b(i2, i3);
        Object obj = objArr[iB];
        obj.getClass();
        Object objO = o((Object[]) obj, i2, i3 - 5);
        if (iB < 31) {
            int i4 = iB + 1;
            if (objArr[i4] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrM = m();
                u.g(objArr, 0, objArrM, 0, i4);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iB]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iB] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i2, int i3, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        Object[] objArrP;
        int iB = org.jetbrains.compose.resources.a.b(i3 - 1, i2);
        if (i2 == 5) {
            dVar.b = objArr[iB];
            objArrP = null;
        } else {
            Object obj = objArr[iB];
            obj.getClass();
            objArrP = p((Object[]) obj, i2 - 5, i3, dVar);
        }
        if (objArrP == null && iB == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iB] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i2, int i3) {
        if (i3 == 0) {
            this.f87616f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f87617g = objArr;
            this.f87618h = i2;
            this.f87614d = i3;
            return;
        }
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(null, 5);
        objArr.getClass();
        Object[] objArrP = p(objArr, i3, i2, dVar);
        objArrP.getClass();
        Object obj = dVar.b;
        obj.getClass();
        this.f87617g = (Object[]) obj;
        this.f87618h = i2;
        if (objArrP[1] == null) {
            this.f87616f = (Object[]) objArrP[0];
            this.f87614d = i3 - 5;
        } else {
            this.f87616f = objArrP;
            this.f87614d = i3;
        }
    }

    public final Object[] r(Object[] objArr, int i2, int i3, Iterator it) {
        if (!it.hasNext()) {
            defpackage.e.f("Check failed.");
            return null;
        }
        if (i3 < 0) {
            defpackage.e.f("Check failed.");
            return null;
        }
        if (i3 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iB = org.jetbrains.compose.resources.a.b(i2, i3);
        int i4 = i3 - 5;
        objArrK[iB] = r((Object[]) objArrK[iB], i2, i4, it);
        while (true) {
            iB++;
            if (iB >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iB] = r((Object[]) objArrK[iB], 0, i4, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i2;
        collection.getClass();
        PersistentVectorBuilder$removeAll$1 persistentVectorBuilder$removeAll$1 = new PersistentVectorBuilder$removeAll$1(collection);
        int iD = D();
        Object[] objArrO = null;
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(null, 5);
        boolean z = false;
        if (this.f87616f != null) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a aVarJ = j(0);
            int iW = 32;
            while (iW == 32 && aVarJ.hasNext()) {
                iW = w(persistentVectorBuilder$removeAll$1, (Object[]) aVarJ.next(), 32, dVar);
            }
            if (iW == 32) {
                int iX = x(persistentVectorBuilder$removeAll$1, iD, dVar);
                if (iX == 0) {
                    q(this.f87616f, size(), this.f87614d);
                }
                if (iX != iD) {
                }
            } else {
                int i3 = (aVarJ.b - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (aVarJ.hasNext()) {
                    iV = v(persistentVectorBuilder$removeAll$1, (Object[]) aVarJ.next(), 32, iV, dVar, arrayList2, arrayList);
                }
                int iV2 = v(persistentVectorBuilder$removeAll$1, this.f87617g, iD, iV, dVar, arrayList2, arrayList);
                Object obj = dVar.b;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrR = this.f87616f;
                if (zIsEmpty) {
                    objArrR.getClass();
                } else {
                    objArrR = r(objArrR, i3, this.f87614d, arrayList.iterator());
                }
                int size = i3 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    defpackage.e.f("Check failed.");
                    return false;
                }
                if (size == 0) {
                    this.f87614d = 0;
                } else {
                    int i4 = size - 1;
                    while (true) {
                        i2 = this.f87614d;
                        if ((i4 >> i2) != 0) {
                            break;
                        }
                        this.f87614d = i2 - 5;
                        Object[] objArr2 = objArrR[0];
                        objArr2.getClass();
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i4, i2);
                }
                this.f87616f = objArrO;
                this.f87617g = objArr;
                this.f87618h = size + iV2;
            }
            z = true;
        } else if (x(persistentVectorBuilder$removeAll$1, iD, dVar) != iD) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    @Override // kotlin.collections.k
    public final Object removeAt(int i2) {
        androidx.camera.core.c.h(i2, size());
        ((AbstractList) this).modCount++;
        int iA = A();
        if (i2 >= iA) {
            return z(this.f87616f, iA, this.f87614d, i2 - iA);
        }
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(this.f87617g[0], 5);
        Object[] objArr = this.f87616f;
        objArr.getClass();
        z(y(objArr, this.f87614d, i2, dVar), iA, this.f87614d, 0);
        return dVar.b;
    }

    public final Object[] s(Object[] objArr, int i2, Object[][] objArr2) {
        d1 d1Var = new d1(objArr2);
        int i3 = i2 >> 5;
        int i4 = this.f87614d;
        Object[] objArrR = i3 < (1 << i4) ? r(objArr, i2, i4, d1Var) : k(objArr);
        while (d1Var.hasNext()) {
            this.f87614d += 5;
            objArrR = n(objArrR);
            int i5 = this.f87614d;
            r(objArrR, 1 << i5, i5, d1Var);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        androidx.camera.core.c.h(i2, size());
        if (A() > i2) {
            in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(null, 5);
            Object[] objArr = this.f87616f;
            objArr.getClass();
            this.f87616f = B(objArr, this.f87614d, i2, obj, dVar);
            return dVar.b;
        }
        Object[] objArrK = k(this.f87617g);
        if (objArrK != this.f87617g) {
            ((AbstractList) this).modCount++;
        }
        int i3 = i2 & 31;
        Object obj2 = objArrK[i3];
        objArrK[i3] = obj;
        this.f87617g = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i2 = this.f87614d;
        if (size > (1 << i2)) {
            this.f87616f = u(this.f87614d + 5, n(objArr), objArr2);
            this.f87617g = objArr3;
            this.f87614d += 5;
            this.f87618h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f87616f = objArr2;
            this.f87617g = objArr3;
            this.f87618h = size() + 1;
        } else {
            this.f87616f = u(i2, objArr, objArr2);
            this.f87617g = objArr3;
            this.f87618h = size() + 1;
        }
    }

    public final Object[] u(int i2, Object[] objArr, Object[] objArr2) {
        int iB = org.jetbrains.compose.resources.a.b(size() - 1, i2);
        Object[] objArrK = k(objArr);
        if (i2 == 5) {
            objArrK[iB] = objArr2;
            return objArrK;
        }
        objArrK[iB] = u(i2 - 5, (Object[]) objArrK[iB], objArr2);
        return objArrK;
    }

    public final int v(Function1 function1, Object[] objArr, int i2, int i3, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = dVar.b;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj2 = objArr[i4];
            if (!((Boolean) ((PersistentVectorBuilder$removeAll$1) function1).invoke(obj2)).booleanValue()) {
                if (i3 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i3 = 0;
                }
                objArrM[i3] = obj2;
                i3++;
            }
        }
        dVar.b = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i3;
    }

    public final int w(Function1 function1, Object[] objArr, int i2, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        Object[] objArrK = objArr;
        int i3 = i2;
        boolean z = false;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) ((PersistentVectorBuilder$removeAll$1) function1).invoke(obj)).booleanValue()) {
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
        dVar.b = objArrK;
        return i3;
    }

    public final int x(Function1 function1, int i2, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        int iW = w(function1, this.f87617g, i2, dVar);
        Object obj = dVar.b;
        if (iW == i2) {
            return i2;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i2, (Object) null);
        this.f87617g = objArr;
        this.f87618h = size() - (i2 - iW);
        return iW;
    }

    public final Object[] y(Object[] objArr, int i2, int i3, in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar) {
        int iB = org.jetbrains.compose.resources.a.b(i3, i2);
        if (i2 == 0) {
            Object obj = objArr[iB];
            Object[] objArrK = k(objArr);
            u.g(objArr, iB, objArrK, iB + 1, 32);
            objArrK[31] = dVar.b;
            dVar.b = obj;
            return objArrK;
        }
        int iB2 = objArr[31] == null ? org.jetbrains.compose.resources.a.b(A() - 1, i2) : 31;
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        int i5 = iB + 1;
        if (i5 <= iB2) {
            while (true) {
                Object obj2 = objArrK2[iB2];
                obj2.getClass();
                objArrK2[iB2] = y((Object[]) obj2, i4, 0, dVar);
                if (iB2 == i5) {
                    break;
                }
                iB2--;
            }
        }
        Object obj3 = objArrK2[iB];
        obj3.getClass();
        objArrK2[iB] = y((Object[]) obj3, i4, i3, dVar);
        return objArrK2;
    }

    public final Object z(Object[] objArr, int i2, int i3, int i4) {
        int size = size() - i2;
        Object[] objArr2 = this.f87617g;
        if (size == 1) {
            Object obj = objArr2[0];
            q(objArr, i2, i3);
            return obj;
        }
        Object obj2 = objArr2[i4];
        Object[] objArrK = k(objArr2);
        u.g(objArr2, i4, objArrK, i4 + 1, size);
        objArrK[size - 1] = null;
        this.f87616f = objArr;
        this.f87617g = objArrK;
        this.f87618h = (i2 + size) - 1;
        this.f87614d = i3;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iD = D();
        if (iD < 32) {
            Object[] objArrK = k(this.f87617g);
            objArrK[iD] = obj;
            this.f87617g = objArrK;
            this.f87618h = size() + 1;
        } else {
            t(this.f87616f, this.f87617g, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iD = D();
        Iterator it = collection.iterator();
        if (32 - iD >= collection.size()) {
            Object[] objArrK = k(this.f87617g);
            b(objArrK, iD, it);
            this.f87617g = objArrK;
            this.f87618h = collection.size() + size();
            return true;
        }
        int size = ((collection.size() + iD) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrK2 = k(this.f87617g);
        b(objArrK2, iD, it);
        objArr[0] = objArrK2;
        for (int i2 = 1; i2 < size; i2++) {
            Object[] objArrM = m();
            b(objArrM, 0, it);
            objArr[i2] = objArrM;
        }
        this.f87616f = s(this.f87616f, A(), objArr);
        Object[] objArrM2 = m();
        b(objArrM2, 0, it);
        this.f87617g = objArrM2;
        this.f87618h = collection.size() + size();
        return true;
    }
}
