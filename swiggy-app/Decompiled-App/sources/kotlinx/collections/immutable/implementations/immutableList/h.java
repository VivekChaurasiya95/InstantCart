package kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f87627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f87628f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public h(Object[] objArr, int i2, int i3, int i4) {
        super(i2, i3, 1);
        objArr.getClass();
        this.f87626d = i4;
        Object[] objArr2 = new Object[i4];
        this.f87627e = objArr2;
        ?? r5 = i2 == i3 ? 1 : 0;
        this.f87628f = r5;
        objArr2[0] = objArr;
        b(i2 - r5, 1);
    }

    public final Object a() {
        int i2 = this.b & 31;
        Object obj = this.f87627e[this.f87626d - 1];
        obj.getClass();
        return ((Object[]) obj)[i2];
    }

    public final void b(int i2, int i3) {
        int i4 = (this.f87626d - i3) * 5;
        while (i3 < this.f87626d) {
            Object[] objArr = this.f87627e;
            Object obj = objArr[i3 - 1];
            obj.getClass();
            objArr[i3] = ((Object[]) obj)[org.jetbrains.compose.resources.a.b(i2, i4)];
            i4 -= 5;
            i3++;
        }
    }

    public final void c(int i2) {
        int i3 = 0;
        while (org.jetbrains.compose.resources.a.b(this.b, i3) == i2) {
            i3 += 5;
        }
        if (i3 > 0) {
            b(this.b, ((this.f87626d - 1) - (i3 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        Object objA = a();
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == this.f6448c) {
            this.f87628f = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        this.b--;
        if (this.f87628f) {
            this.f87628f = false;
            return a();
        }
        c(31);
        return a();
    }
}
