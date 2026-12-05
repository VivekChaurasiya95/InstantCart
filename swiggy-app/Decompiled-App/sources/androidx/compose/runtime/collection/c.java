package androidx.compose.runtime.collection;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f6310a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6311c = 0;

    public c(Object[] objArr) {
        this.f6310a = objArr;
    }

    public final void a(int i2, Object obj) {
        int i3 = this.f6311c + 1;
        if (this.f6310a.length < i3) {
            m(i3);
        }
        Object[] objArr = this.f6310a;
        int i4 = this.f6311c;
        if (i2 != i4) {
            System.arraycopy(objArr, i2, objArr, i2 + 1, i4 - i2);
        }
        objArr[i2] = obj;
        this.f6311c++;
    }

    public final void b(Object obj) {
        int i2 = this.f6311c + 1;
        if (this.f6310a.length < i2) {
            m(i2);
        }
        Object[] objArr = this.f6310a;
        int i3 = this.f6311c;
        objArr[i3] = obj;
        this.f6311c = i3 + 1;
    }

    public final void c(int i2, c cVar) {
        int i3 = cVar.f6311c;
        if (i3 == 0) {
            return;
        }
        int i4 = this.f6311c + i3;
        if (this.f6310a.length < i4) {
            m(i4);
        }
        Object[] objArr = this.f6310a;
        int i5 = this.f6311c;
        if (i2 != i5) {
            System.arraycopy(objArr, i2, objArr, i2 + i3, i5 - i2);
        }
        System.arraycopy(cVar.f6310a, 0, objArr, i2, i3);
        this.f6311c += i3;
    }

    public final void d(int i2, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i3 = this.f6311c + size;
        if (this.f6310a.length < i3) {
            m(i3);
        }
        Object[] objArr = this.f6310a;
        int i4 = this.f6311c;
        if (i2 != i4) {
            System.arraycopy(objArr, i2, objArr, i2 + size, i4 - i2);
        }
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            objArr[i2 + i5] = list.get(i5);
        }
        this.f6311c += size;
    }

    public final boolean e(int i2, Collection collection) {
        int i3 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i4 = this.f6311c + size;
        if (this.f6310a.length < i4) {
            m(i4);
        }
        Object[] objArr = this.f6310a;
        int i5 = this.f6311c;
        if (i2 != i5) {
            System.arraycopy(objArr, i2, objArr, i2 + size, i5 - i2);
        }
        for (Object obj : collection) {
            int i6 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            objArr[i3 + i2] = obj;
            i3 = i6;
        }
        this.f6311c += size;
        return true;
    }

    public final List f() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.b = bVar2;
        return bVar2;
    }

    public final void g() {
        Object[] objArr = this.f6310a;
        int i2 = this.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f6311c = 0;
    }

    public final boolean h(Object obj) {
        int i2 = this.f6311c - 1;
        if (i2 >= 0) {
            for (int i3 = 0; !Intrinsics.e(this.f6310a[i3], obj); i3++) {
                if (i3 != i2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.f6310a;
        int i2 = this.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (Intrinsics.e(obj, objArr[i3])) {
                return i3;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i2 = i(obj);
        if (i2 < 0) {
            return false;
        }
        k(i2);
        return true;
    }

    public final Object k(int i2) {
        Object[] objArr = this.f6310a;
        Object obj = objArr[i2];
        int i3 = this.f6311c;
        if (i2 != i3 - 1) {
            int i4 = i2 + 1;
            System.arraycopy(objArr, i4, objArr, i2, i3 - i4);
        }
        int i5 = this.f6311c - 1;
        this.f6311c = i5;
        objArr[i5] = null;
        return obj;
    }

    public final void l(int i2, int i3) {
        if (i3 > i2) {
            int i4 = this.f6311c;
            if (i3 < i4) {
                Object[] objArr = this.f6310a;
                System.arraycopy(objArr, i3, objArr, i2, i4 - i3);
            }
            int i5 = this.f6311c;
            int i6 = i5 - (i3 - i2);
            int i7 = i5 - 1;
            if (i6 <= i7) {
                int i8 = i6;
                while (true) {
                    this.f6310a[i8] = null;
                    if (i8 == i7) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f6311c = i6;
        }
    }

    public final void m(int i2) {
        Object[] objArr = this.f6310a;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i2, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f6310a = objArr2;
    }
}
