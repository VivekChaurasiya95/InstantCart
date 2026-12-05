package kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87607d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f87608e;

    public b(Object[] objArr, int i2, int i3) {
        super(i2, i3, 1);
        this.f87608e = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f87607d;
        Object obj = this.f87608e;
        switch (i2) {
            case 0:
                if (!hasNext()) {
                    retrofit2.b.a();
                    return null;
                }
                int i3 = this.b;
                this.b = i3 + 1;
                return ((Object[]) obj)[i3];
            default:
                if (hasNext()) {
                    this.b++;
                    return obj;
                }
                retrofit2.b.a();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f87607d;
        Object obj = this.f87608e;
        switch (i2) {
            case 0:
                if (!hasPrevious()) {
                    retrofit2.b.a();
                    return null;
                }
                int i3 = this.b - 1;
                this.b = i3;
                return ((Object[]) obj)[i3];
            default:
                if (hasPrevious()) {
                    this.b--;
                    return obj;
                }
                retrofit2.b.a();
                return null;
        }
    }

    public b(Object obj, int i2) {
        super(i2, 1, 1);
        this.f87608e = obj;
    }
}
