package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87294a;
    public Object b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f87294a;
        if (i2 == 0) {
            this.f87294a = 3;
            a();
            return this.f87294a == 1;
        }
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return false;
        }
        com.google.gson.internal.c.t("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f87294a;
        if (i2 == 1) {
            this.f87294a = 0;
            return this.b;
        }
        if (i2 != 2) {
            this.f87294a = 3;
            a();
            if (this.f87294a == 1) {
                this.f87294a = 0;
                return this.b;
            }
        }
        retrofit2.b.a();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
