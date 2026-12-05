package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6450d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6451e;

    public d(Object obj, int i2) {
        super(i2, 1, 0);
        this.f6451e = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f6450d) {
            case 0:
                if (!hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                Object[] objArr = (Object[]) this.f6451e;
                int i2 = this.b;
                this.b = i2 + 1;
                return objArr[i2];
            default:
                if (hasNext()) {
                    this.b++;
                    return this.f6451e;
                }
                retrofit2.b.a();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f6450d) {
            case 0:
                if (!hasPrevious()) {
                    retrofit2.b.a();
                    return null;
                }
                Object[] objArr = (Object[]) this.f6451e;
                int i2 = this.b - 1;
                this.b = i2;
                return objArr[i2];
            default:
                if (hasPrevious()) {
                    this.b--;
                    return this.f6451e;
                }
                retrofit2.b.a();
                return null;
        }
    }

    public d(Object[] objArr, int i2, int i3) {
        super(i2, i3, 0);
        this.f6451e = objArr;
    }
}
