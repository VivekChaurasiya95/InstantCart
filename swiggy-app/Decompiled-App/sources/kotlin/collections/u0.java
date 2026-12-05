package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87351a = 0;
    public final Object b;

    public u0(List list) {
        list.getClass();
        this.b = list;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f87351a) {
            case 1:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f87351a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                return ((List) obj).get(g0.E(i2, this));
            default:
                String strGroup = ((kotlin.text.n) obj).f87564a.group(i2);
                return strGroup == null ? "" : strGroup;
        }
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        int i2 = this.f87351a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((List) obj).size();
            default:
                return ((kotlin.text.n) obj).f87564a.groupCount() + 1;
        }
    }

    @Override // kotlin.collections.f, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f87351a) {
            case 1:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // kotlin.collections.f, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f87351a) {
            case 0:
                return new t0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // kotlin.collections.f, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f87351a) {
            case 1:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // kotlin.collections.f, java.util.List
    public ListIterator listIterator() {
        switch (this.f87351a) {
            case 0:
                return new t0(this, 0);
            default:
                return super.listIterator();
        }
    }

    public u0(kotlin.text.n nVar) {
        this.b = nVar;
    }

    @Override // kotlin.collections.f, java.util.List
    public ListIterator listIterator(int i2) {
        switch (this.f87351a) {
            case 0:
                return new t0(this, i2);
            default:
                return super.listIterator(i2);
        }
    }
}
