package androidx.databinding;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient l f10104a = new l();

    public final void a(p pVar) {
        if (this.f10104a == null) {
            this.f10104a = new l();
        }
        this.f10104a.a(pVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        super.add(obj);
        b(size() - 1, 1);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            b(size, size() - size);
        }
        return zAddAll;
    }

    public final void b(int i2, int i3) {
        l lVar = this.f10104a;
        if (lVar != null) {
            lVar.j(this, 2, l.i(i2, i3));
        }
    }

    public final void c(p pVar) {
        l lVar = this.f10104a;
        if (lVar != null) {
            lVar.f(pVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l lVar;
        int size = size();
        super.clear();
        if (size == 0 || (lVar = this.f10104a) == null) {
            return;
        }
        lVar.j(this, 4, l.i(0, size));
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        Object objRemove = super.remove(i2);
        l lVar = this.f10104a;
        if (lVar != null) {
            lVar.j(this, 4, l.i(i2, 1));
        }
        return objRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        super.removeRange(i2, i3);
        int i4 = i3 - i2;
        l lVar = this.f10104a;
        if (lVar != null) {
            lVar.j(this, 4, l.i(i2, i4));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        Object obj2 = super.set(i2, obj);
        l lVar = this.f10104a;
        if (lVar != null) {
            lVar.j(this, 1, l.i(i2, 1));
        }
        return obj2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        super.add(i2, obj);
        b(i2, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        boolean zAddAll = super.addAll(i2, collection);
        if (zAddAll) {
            b(i2, collection.size());
        }
        return zAddAll;
    }
}
