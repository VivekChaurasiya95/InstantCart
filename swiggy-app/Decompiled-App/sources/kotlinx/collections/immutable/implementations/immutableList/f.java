package kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f87621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f87623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87624g;

    public f(d dVar, int i2) {
        super(i2, dVar.size(), 1);
        this.f87621d = dVar;
        this.f87622e = dVar.c();
        this.f87624g = -1;
        b();
    }

    public final void a() {
        if (this.f87622e == this.f87621d.c()) {
            return;
        }
        defpackage.e.h();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.b;
        d dVar = this.f87621d;
        dVar.add(i2, obj);
        this.b++;
        this.f6448c = dVar.size();
        this.f87622e = dVar.c();
        this.f87624g = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        d dVar = this.f87621d;
        Object[] objArr = dVar.f87616f;
        if (objArr == null) {
            this.f87623f = null;
            return;
        }
        int size = (dVar.size() - 1) & (-32);
        int i2 = this.b;
        if (i2 > size) {
            i2 = size;
        }
        int i3 = (dVar.f87614d / 5) + 1;
        h hVar = this.f87623f;
        if (hVar == null) {
            this.f87623f = new h(objArr, i2, size, i3);
            return;
        }
        hVar.b = i2;
        hVar.f6448c = size;
        hVar.f87626d = i3;
        if (hVar.f87627e.length < i3) {
            hVar.f87627e = new Object[i3];
        }
        hVar.f87627e[0] = objArr;
        ?? r0 = i2 == size ? 1 : 0;
        hVar.f87628f = r0;
        hVar.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        this.f87624g = i2;
        h hVar = this.f87623f;
        d dVar = this.f87621d;
        if (hVar == null) {
            Object[] objArr = dVar.f87617g;
            this.b = i2 + 1;
            return objArr[i2];
        }
        if (hVar.hasNext()) {
            this.b++;
            return hVar.next();
        }
        Object[] objArr2 = dVar.f87617g;
        int i3 = this.b;
        this.b = i3 + 1;
        return objArr2[i3 - hVar.f6448c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        this.f87624g = i2 - 1;
        h hVar = this.f87623f;
        d dVar = this.f87621d;
        if (hVar == null) {
            Object[] objArr = dVar.f87617g;
            int i3 = i2 - 1;
            this.b = i3;
            return objArr[i3];
        }
        int i4 = hVar.f6448c;
        if (i2 <= i4) {
            this.b = i2 - 1;
            return hVar.previous();
        }
        Object[] objArr2 = dVar.f87617g;
        int i5 = i2 - 1;
        this.b = i5;
        return objArr2[i5 - i4];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f87624g;
        if (i2 == -1) {
            kotlinx.io.a.z();
            return;
        }
        d dVar = this.f87621d;
        dVar.remove(i2);
        int i3 = this.f87624g;
        if (i3 < this.b) {
            this.b = i3;
        }
        this.f6448c = dVar.size();
        this.f87622e = dVar.c();
        this.f87624g = -1;
        b();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f87624g;
        if (i2 == -1) {
            kotlinx.io.a.z();
            return;
        }
        d dVar = this.f87621d;
        dVar.set(i2, obj);
        this.f87622e = dVar.c();
        b();
    }
}
