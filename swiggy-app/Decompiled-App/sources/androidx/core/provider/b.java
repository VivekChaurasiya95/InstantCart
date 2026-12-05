package androidx.core.provider;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9810a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f9811c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f9810a, bVar.f9810a) && Objects.equals(this.b, bVar.b) && Objects.equals(this.f9811c, bVar.f9811c);
    }

    public final int hashCode() {
        return Objects.hash(this.f9810a, this.b, this.f9811c);
    }
}
