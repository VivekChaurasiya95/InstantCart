package androidx.room.util;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11894a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11896d;

    public b(int i2, int i3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f11894a = i2;
        this.b = i3;
        this.f11895c = str;
        this.f11896d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b bVar = (b) obj;
        bVar.getClass();
        int i2 = this.f11894a - bVar.f11894a;
        return i2 == 0 ? this.b - bVar.b : i2;
    }
}
