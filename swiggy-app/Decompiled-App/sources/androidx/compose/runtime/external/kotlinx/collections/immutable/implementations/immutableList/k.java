package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f6471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6472f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public k(Object[] objArr, int i2, int i3, int i4) {
        super(i2, i3, 0);
        this.f6470d = i4;
        Object[] objArr2 = new Object[i4];
        this.f6471e = objArr2;
        ?? r5 = i2 == i3 ? 1 : 0;
        this.f6472f = r5;
        objArr2[0] = objArr;
        b(i2 - r5, 1);
    }

    public final Object a() {
        int i2 = this.b & 31;
        Object obj = this.f6471e[this.f6470d - 1];
        obj.getClass();
        return ((Object[]) obj)[i2];
    }

    public final void b(int i2, int i3) {
        int i4 = (this.f6470d - i3) * 5;
        while (i3 < this.f6470d) {
            Object[] objArr = this.f6471e;
            Object obj = objArr[i3 - 1];
            obj.getClass();
            objArr[i3] = ((Object[]) obj)[com.google.android.play.core.appupdate.b.s0(i2, i4)];
            i4 -= 5;
            i3++;
        }
    }

    public final void c(int i2) {
        int i3 = 0;
        while (com.google.android.play.core.appupdate.b.s0(this.b, i3) == i2) {
            i3 += 5;
        }
        if (i3 > 0) {
            b(this.b, ((this.f6470d - 1) - (i3 / 5)) + 1);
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
            this.f6472f = true;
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
        if (this.f6472f) {
            this.f6472f = false;
            return a();
        }
        c(31);
        return a();
    }
}
