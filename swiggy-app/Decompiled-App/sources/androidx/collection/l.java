package androidx.collection;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2160a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2161c;

    public l(int i2) {
        this.f2160a = i2;
    }

    public abstract Object a(int i2);

    public abstract void b(int i2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f2160a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object objA = a(this.b);
        this.b++;
        this.f2161c = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2161c) {
            in.swiggy.android.swiggylynx.utils.f.R("Call next() before removing an element.");
            throw null;
        }
        int i2 = this.b - 1;
        this.b = i2;
        b(i2);
        this.f2160a--;
        this.f2161c = false;
    }
}
