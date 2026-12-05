package androidx.collection;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2149a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2150c;

    public i0(int i2, int i3, List list) {
        this.f2149a = i3;
        switch (i3) {
            case 1:
                this.b = list;
                this.f2150c = i2;
                break;
            default:
                this.b = list;
                this.f2150c = i2 - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                int i3 = this.f2150c + 1;
                this.f2150c = i3;
                list.add(i3, obj);
                break;
            default:
                list.add(this.f2150c, obj);
                this.f2150c++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                return this.f2150c < list.size() - 1;
            default:
                return this.f2150c < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f2149a) {
            case 0:
                return this.f2150c >= 0;
            default:
                return this.f2150c > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                int i3 = this.f2150c + 1;
                this.f2150c = i3;
                return list.get(i3);
            default:
                int i4 = this.f2150c;
                this.f2150c = i4 + 1;
                return list.get(i4);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f2149a) {
            case 0:
                return this.f2150c + 1;
            default:
                return this.f2150c;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                int i3 = this.f2150c;
                this.f2150c = i3 - 1;
                return list.get(i3);
            default:
                int i4 = this.f2150c - 1;
                this.f2150c = i4;
                return list.get(i4);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f2149a) {
            case 0:
                return this.f2150c;
            default:
                return this.f2150c - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                list.remove(this.f2150c);
                this.f2150c--;
                break;
            default:
                int i3 = this.f2150c - 1;
                this.f2150c = i3;
                list.remove(i3);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i2 = this.f2149a;
        List list = this.b;
        switch (i2) {
            case 0:
                list.set(this.f2150c, obj);
                break;
            default:
                list.set(this.f2150c, obj);
                break;
        }
    }
}
