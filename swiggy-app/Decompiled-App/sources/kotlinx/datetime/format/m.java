package kotlinx.datetime.format;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends kotlinx.datetime.internal.format.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f88321e = kotlin.collections.a0.j(0, 0, 0, 0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f88322f = kotlin.collections.a0.j(2, 1, 0, 2, 1, 0, 2, 1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f88324d;

    /* JADX WARN: Illegal instructions before constructor call */
    public m() {
        List list = f88321e;
        list.getClass();
        super(i0.f88314d, list);
        this.f88323c = 1;
        this.f88324d = 9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f88323c == mVar.f88323c && this.f88324d == mVar.f88324d;
    }

    public final int hashCode() {
        return (this.f88323c * 31) + this.f88324d;
    }
}
