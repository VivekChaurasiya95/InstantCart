package androidx.collection;

import java.util.Iterator;
import kotlin.collections.IndexedValue;

/* JADX INFO: loaded from: classes.dex */
public class d1 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2115a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2116c;

    public d1(Object[] objArr) {
        this.f2115a = 3;
        objArr.getClass();
        this.f2116c = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f2115a;
        Object obj = this.f2116c;
        switch (i2) {
            case 0:
                return this.b < ((a1) obj).e();
            case 1:
                return this.b < ((kotlin.collections.f) obj).size();
            case 2:
                return ((Iterator) obj).hasNext();
            default:
                return this.b < ((Object[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f2115a;
        Object obj = this.f2116c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                this.b = i3 + 1;
                return ((a1) obj).f(i3);
            case 1:
                if (!hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                int i4 = this.b;
                this.b = i4 + 1;
                return ((kotlin.collections.f) obj).get(i4);
            case 2:
                int i5 = this.b;
                this.b = i5 + 1;
                if (i5 >= 0) {
                    return new IndexedValue(i5, ((Iterator) obj).next());
                }
                kotlin.collections.a0.p();
                throw null;
            default:
                try {
                    int i6 = this.b;
                    this.b = i6 + 1;
                    return ((Object[]) obj)[i6];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.b--;
                    com.google.gson.internal.c.u(e2.getMessage());
                    return null;
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2115a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ d1(Object obj, int i2) {
        this.f2115a = i2;
        this.f2116c = obj;
    }

    public d1(Iterator it) {
        this.f2115a = 2;
        it.getClass();
        this.f2116c = it;
    }
}
