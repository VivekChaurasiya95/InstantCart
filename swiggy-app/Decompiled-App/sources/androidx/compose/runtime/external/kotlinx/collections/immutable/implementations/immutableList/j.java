package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import com.facebook.internal.x;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c {
    public static final j b = new j(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f6469a;

    public j(Object[] objArr) {
        this.f6469a = objArr;
        int length = objArr.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c a(int i2, Object obj) {
        x.z(i2, size());
        if (i2 == size()) {
            return b(obj);
        }
        int size = size();
        Object[] objArr = this.f6469a;
        if (size < 32) {
            Object[] objArr2 = new Object[size() + 1];
            u.i(objArr, 0, objArr2, i2, 6);
            u.g(objArr, i2 + 1, objArr2, i2, size());
            objArr2[i2] = obj;
            return new j(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        u.g(objArr, i2 + 1, objArrCopyOf, i2, size() - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new f(size() + 1, 0, objArrCopyOf, objArr3);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c b(Object obj) {
        int size = size();
        Object[] objArr = this.f6469a;
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
            objArrCopyOf[size()] = obj;
            return new j(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new f(size() + 1, 0, objArr, objArr2);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c c(Collection collection) {
        if (collection.size() + size() > 32) {
            g gVarD = d();
            gVarD.addAll(collection);
            return gVarD.a();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6469a, collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new j(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final g d() {
        return new g(this, null, this.f6469a, 0);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c f(b bVar) {
        int size = size();
        int size2 = size();
        Object[] objArr = this.f6469a;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    size = i2;
                }
            } else if (z) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? b : new j(u.k(objArrCopyOf, 0, size));
    }

    @Override // java.util.List
    public final Object get(int i2) {
        x.y(i2, size());
        return this.f6469a[i2];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f6469a.length;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c h(int i2) {
        x.y(i2, size());
        if (size() == 1) {
            return b;
        }
        int size = size() - 1;
        Object[] objArr = this.f6469a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
        u.g(objArr, i2, objArrCopyOf, i2 + 1, size());
        return new j(objArrCopyOf);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c
    public final c i(int i2, Object obj) {
        x.y(i2, size());
        Object[] objArr = this.f6469a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i2] = obj;
        return new j(objArrCopyOf);
    }

    @Override // kotlin.collections.f, java.util.List
    public final int indexOf(Object obj) {
        return kotlin.collections.x.D(this.f6469a, obj);
    }

    @Override // kotlin.collections.f, java.util.List
    public final int lastIndexOf(Object obj) {
        return kotlin.collections.x.I(this.f6469a, obj);
    }

    @Override // kotlin.collections.f, java.util.List
    public final ListIterator listIterator(int i2) {
        x.z(i2, size());
        return new d(this.f6469a, i2, size());
    }
}
