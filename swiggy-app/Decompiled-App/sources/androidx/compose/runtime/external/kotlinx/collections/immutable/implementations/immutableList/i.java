package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f6465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f6467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6468g;

    public i(g gVar, int i2) {
        super(i2, gVar.size(), 0);
        this.f6465d = gVar;
        this.f6466e = gVar.c();
        this.f6468g = -1;
        b();
    }

    public final void a() {
        if (this.f6466e == this.f6465d.c()) {
            return;
        }
        defpackage.e.h();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.b;
        g gVar = this.f6465d;
        gVar.add(i2, obj);
        this.b++;
        this.f6448c = gVar.size();
        this.f6466e = gVar.c();
        this.f6468g = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        g gVar = this.f6465d;
        Object[] objArr = gVar.f6460f;
        if (objArr == null) {
            this.f6467f = null;
            return;
        }
        int size = (gVar.size() - 1) & (-32);
        int i2 = this.b;
        if (i2 > size) {
            i2 = size;
        }
        int i3 = (gVar.f6458d / 5) + 1;
        k kVar = this.f6467f;
        if (kVar == null) {
            this.f6467f = new k(objArr, i2, size, i3);
            return;
        }
        kVar.b = i2;
        kVar.f6448c = size;
        kVar.f6470d = i3;
        if (kVar.f6471e.length < i3) {
            kVar.f6471e = new Object[i3];
        }
        kVar.f6471e[0] = objArr;
        ?? r0 = i2 == size ? 1 : 0;
        kVar.f6472f = r0;
        kVar.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        this.f6468g = i2;
        k kVar = this.f6467f;
        g gVar = this.f6465d;
        if (kVar == null) {
            Object[] objArr = gVar.f6461g;
            this.b = i2 + 1;
            return objArr[i2];
        }
        if (kVar.hasNext()) {
            this.b++;
            return kVar.next();
        }
        Object[] objArr2 = gVar.f6461g;
        int i3 = this.b;
        this.b = i3 + 1;
        return objArr2[i3 - kVar.f6448c];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            retrofit2.b.a();
            return null;
        }
        int i2 = this.b;
        this.f6468g = i2 - 1;
        k kVar = this.f6467f;
        g gVar = this.f6465d;
        if (kVar == null) {
            Object[] objArr = gVar.f6461g;
            int i3 = i2 - 1;
            this.b = i3;
            return objArr[i3];
        }
        int i4 = kVar.f6448c;
        if (i2 <= i4) {
            this.b = i2 - 1;
            return kVar.previous();
        }
        Object[] objArr2 = gVar.f6461g;
        int i5 = i2 - 1;
        this.b = i5;
        return objArr2[i5 - i4];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f6468g;
        if (i2 == -1) {
            kotlinx.io.a.z();
            return;
        }
        g gVar = this.f6465d;
        gVar.remove(i2);
        int i3 = this.f6468g;
        if (i3 < this.b) {
            this.b = i3;
        }
        this.f6448c = gVar.size();
        this.f6466e = gVar.c();
        this.f6468g = -1;
        b();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f6468g;
        if (i2 == -1) {
            kotlinx.io.a.z();
            return;
        }
        g gVar = this.f6465d;
        gVar.set(i2, obj);
        this.f6466e = gVar.c();
        b();
    }
}
