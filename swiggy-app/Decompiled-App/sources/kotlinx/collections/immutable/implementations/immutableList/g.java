package kotlinx.collections.immutable.implementations.immutableList;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends a {
    public static final g b = new g(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f87625a;

    public g(Object[] objArr) {
        this.f87625a = objArr;
    }

    public final a a(Collection collection) {
        collection.getClass();
        if (collection.size() + size() > 32) {
            d dVarB = b();
            dVarB.addAll(collection);
            return dVarB.a();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f87625a, collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new g(objArrCopyOf);
    }

    public final d b() {
        return new d(this, null, this.f87625a, 0);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        androidx.camera.core.c.h(i2, size());
        return this.f87625a[i2];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f87625a.length;
    }

    @Override // kotlin.collections.f, java.util.List
    public final int indexOf(Object obj) {
        return x.D(this.f87625a, obj);
    }

    @Override // kotlin.collections.f, java.util.List
    public final int lastIndexOf(Object obj) {
        return x.I(this.f87625a, obj);
    }

    @Override // kotlin.collections.f, java.util.List
    public final ListIterator listIterator(int i2) {
        androidx.camera.core.c.i(i2, size());
        return new b(this.f87625a, i2, size());
    }
}
