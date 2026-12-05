package androidx.core.util;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9858a;
    public final Object b;

    public b(Object obj, Object obj2) {
        this.f9858a = obj;
        this.b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f9858a, this.f9858a) && Objects.equals(bVar.b, this.b);
    }

    public final int hashCode() {
        Object obj = this.f9858a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.f9858a);
        sb.append(" ");
        return androidx.activity.a.o(sb, this.b, "}");
    }
}
