package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements List, kotlin.jvm.internal.markers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2157a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2159d;

    public /* synthetic */ k0(List list, int i2, int i3, int i4) {
        this.f2157a = i4;
        this.b = list;
        this.f2158c = i2;
        this.f2159d = i3;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        int i3 = this.f2157a;
        int i4 = this.f2158c;
        List list = this.b;
        switch (i3) {
            case 0:
                list.add(i2 + i4, obj);
                this.f2159d++;
                break;
            default:
                list.add(i2 + i4, obj);
                this.f2159d++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        int i3 = this.f2157a;
        int i4 = this.f2158c;
        List list = this.b;
        switch (i3) {
            case 0:
                collection.getClass();
                list.addAll(i2 + i4, collection);
                this.f2159d = collection.size() + this.f2159d;
                return collection.size() > 0;
            default:
                list.addAll(i2 + i4, collection);
                int size = collection.size();
                this.f2159d += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i2 = this.f2157a;
        List list = this.b;
        int i3 = this.f2158c;
        switch (i2) {
            case 0:
                int i4 = this.f2159d - 1;
                if (i3 <= i4) {
                    while (true) {
                        list.remove(i4);
                        if (i4 != i3) {
                            i4--;
                        }
                    }
                }
                this.f2159d = i3;
                break;
            default:
                int i5 = this.f2159d - 1;
                if (i3 <= i5) {
                    while (true) {
                        list.remove(i5);
                        if (i5 != i3) {
                            i5--;
                        }
                    }
                }
                this.f2159d = i3;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i2 = this.f2157a;
        List list = this.b;
        int i3 = this.f2158c;
        switch (i2) {
            case 0:
                int i4 = this.f2159d;
                while (i3 < i4) {
                    if (Intrinsics.e(list.get(i3), obj)) {
                        return true;
                    }
                    i3++;
                }
                return false;
            default:
                int i5 = this.f2159d;
                while (i3 < i5) {
                    if (Intrinsics.e(list.get(i3), obj)) {
                        return true;
                    }
                    i3++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f2157a) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f2157a;
        int i4 = this.f2158c;
        List list = this.b;
        switch (i3) {
            case 0:
                u0.a(i2, this);
                break;
            default:
                androidx.compose.runtime.collection.d.a(i2, this);
                break;
        }
        return list.get(i2 + i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i2 = this.f2157a;
        List list = this.b;
        int i3 = this.f2158c;
        switch (i2) {
            case 0:
                int i4 = this.f2159d;
                for (int i5 = i3; i5 < i4; i5++) {
                    if (Intrinsics.e(list.get(i5), obj)) {
                        return i5 - i3;
                    }
                }
                return -1;
            default:
                int i6 = this.f2159d;
                for (int i7 = i3; i7 < i6; i7++) {
                    if (Intrinsics.e(list.get(i7), obj)) {
                        return i7 - i3;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f2157a) {
            case 0:
                return this.f2159d == this.f2158c;
            default:
                return this.f2159d == this.f2158c;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2157a) {
            case 0:
                return new i0(0, 0, this);
            default:
                return new i0(0, 1, this);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i2 = this.f2157a;
        List list = this.b;
        int i3 = this.f2158c;
        switch (i2) {
            case 0:
                int i4 = this.f2159d - 1;
                if (i3 > i4) {
                    return -1;
                }
                while (!Intrinsics.e(list.get(i4), obj)) {
                    if (i4 == i3) {
                        return -1;
                    }
                    i4--;
                }
                return i4 - i3;
            default:
                int i5 = this.f2159d - 1;
                if (i3 > i5) {
                    return -1;
                }
                while (!Intrinsics.e(list.get(i5), obj)) {
                    if (i5 == i3) {
                        return -1;
                    }
                    i5--;
                }
                return i5 - i3;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f2157a) {
            case 0:
                return new i0(0, 0, this);
            default:
                return new i0(0, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2 = this.f2157a;
        int i3 = this.f2158c;
        List list = this.b;
        switch (i2) {
            case 0:
                int i4 = this.f2159d;
                while (i3 < i4) {
                    if (Intrinsics.e(list.get(i3), obj)) {
                        list.remove(i3);
                        this.f2159d--;
                        return true;
                    }
                    i3++;
                }
                return false;
            default:
                int i5 = this.f2159d;
                while (i3 < i5) {
                    if (Intrinsics.e(list.get(i3), obj)) {
                        list.remove(i3);
                        this.f2159d--;
                        return true;
                    }
                    i3++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f2157a) {
            case 0:
                collection.getClass();
                int i2 = this.f2159d;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i2 != this.f2159d;
            default:
                int i3 = this.f2159d;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i3 != this.f2159d;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2 = this.f2157a;
        int i3 = this.f2158c;
        List list = this.b;
        switch (i2) {
            case 0:
                collection.getClass();
                int i4 = this.f2159d;
                int i5 = i4 - 1;
                if (i3 <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.f2159d--;
                        }
                        if (i5 != i3) {
                            i5--;
                        }
                    }
                }
                return i4 != this.f2159d;
            default:
                int i6 = this.f2159d;
                int i7 = i6 - 1;
                if (i3 <= i7) {
                    while (true) {
                        if (!collection.contains(list.get(i7))) {
                            list.remove(i7);
                            this.f2159d--;
                        }
                        if (i7 != i3) {
                            i7--;
                        }
                    }
                }
                return i6 != this.f2159d;
        }
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        int i3 = this.f2157a;
        int i4 = this.f2158c;
        List list = this.b;
        switch (i3) {
            case 0:
                u0.a(i2, this);
                break;
            default:
                androidx.compose.runtime.collection.d.a(i2, this);
                break;
        }
        return list.set(i2 + i4, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i2;
        int i3;
        switch (this.f2157a) {
            case 0:
                i2 = this.f2159d;
                i3 = this.f2158c;
                break;
            default:
                i2 = this.f2159d;
                i3 = this.f2158c;
                break;
        }
        return i2 - i3;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        switch (this.f2157a) {
            case 0:
                u0.b(i2, i3, this);
                return new k0(this, i2, i3, 0);
            default:
                androidx.compose.runtime.collection.d.b(i2, i3, this);
                return new k0(this, i2, i3, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f2157a) {
            case 0:
                objArr.getClass();
                break;
        }
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f2157a) {
            case 0:
                break;
        }
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        switch (this.f2157a) {
            case 0:
                return new i0(i2, 0, this);
            default:
                return new i0(i2, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i2 = this.f2157a;
        List list = this.b;
        switch (i2) {
            case 0:
                int i3 = this.f2159d;
                this.f2159d = i3 + 1;
                list.add(i3, obj);
                break;
            default:
                int i4 = this.f2159d;
                this.f2159d = i4 + 1;
                list.add(i4, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i2 = this.f2157a;
        List list = this.b;
        switch (i2) {
            case 0:
                collection.getClass();
                list.addAll(this.f2159d, collection);
                this.f2159d = collection.size() + this.f2159d;
                return collection.size() > 0;
            default:
                list.addAll(this.f2159d, collection);
                int size = collection.size();
                this.f2159d += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        int i3 = this.f2157a;
        int i4 = this.f2158c;
        List list = this.b;
        switch (i3) {
            case 0:
                u0.a(i2, this);
                Object objRemove = list.remove(i2 + i4);
                this.f2159d--;
                return objRemove;
            default:
                androidx.compose.runtime.collection.d.a(i2, this);
                Object objRemove2 = list.remove(i2 + i4);
                this.f2159d--;
                return objRemove2;
        }
    }
}
