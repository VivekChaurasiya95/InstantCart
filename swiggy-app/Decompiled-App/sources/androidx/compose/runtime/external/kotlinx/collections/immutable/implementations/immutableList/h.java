package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f6463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f6464e;

    public h(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        super(i2, i3, 0);
        this.f6463d = objArr2;
        int i5 = (i3 - 1) & (-32);
        this.f6464e = new k(objArr, i2 > i5 ? i5 : i2, i5, i4);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        k kVar = this.f6464e;
        if (kVar.hasNext()) {
            this.b++;
            return kVar.next();
        }
        int i2 = this.b;
        this.b = i2 + 1;
        return this.f6463d[i2 - kVar.f6448c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        k kVar = this.f6464e;
        int i3 = kVar.f6448c;
        if (i2 <= i3) {
            this.b = i2 - 1;
            return kVar.previous();
        }
        int i4 = i2 - 1;
        this.b = i4;
        return this.f6463d[i4 - i3];
    }
}
