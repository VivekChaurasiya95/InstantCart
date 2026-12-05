package in.swiggy.kmm.asseturlbuilder.util;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends kotlin.collections.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f84705c = new g(null, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f84706a;
    public final int b;

    public g(String[] strArr, int i2) {
        this.f84706a = strArr;
        this.b = i2;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        String str;
        if (i2 >= size()) {
            throw new IndexOutOfBoundsException();
        }
        String[] strArr = this.f84706a;
        return (strArr == null || (str = strArr[i2]) == null) ? "" : str;
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.b;
    }

    @Override // kotlin.collections.f, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.f, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final int size() {
        return size();
    }
}
