package kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f87619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f87620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        super(i2, i3, 1);
        objArr.getClass();
        objArr2.getClass();
        this.f87619d = objArr2;
        int i5 = (i3 - 1) & (-32);
        this.f87620e = new h(objArr, i2 > i5 ? i5 : i2, i5, i4);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        h hVar = this.f87620e;
        if (hVar.hasNext()) {
            this.b++;
            return hVar.next();
        }
        int i2 = this.b;
        this.b = i2 + 1;
        return this.f87619d[i2 - hVar.f6448c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        h hVar = this.f87620e;
        int i3 = hVar.f6448c;
        if (i2 <= i3) {
            this.b = i2 - 1;
            return hVar.previous();
        }
        int i4 = i2 - 1;
        this.b = i4;
        return this.f87619d[i4 - i3];
    }
}
