package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Comparable {

    @NotNull
    public static final g b = new g(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f87381c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87382a = 132096;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        return this.f87382a - hVar.f87382a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h hVar = obj instanceof h ? (h) obj : null;
        return hVar != null && this.f87382a == hVar.f87382a;
    }

    public final int hashCode() {
        return this.f87382a;
    }

    public final String toString() {
        return "2.4.0";
    }
}
