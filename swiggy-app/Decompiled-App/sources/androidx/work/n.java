package androidx.work;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends p {
    @Override // androidx.work.p
    public final g a() {
        return g.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && n.class == obj.getClass();
    }

    public final int hashCode() {
        return n.class.getName().hashCode();
    }

    public final String toString() {
        return "Retry";
    }
}
