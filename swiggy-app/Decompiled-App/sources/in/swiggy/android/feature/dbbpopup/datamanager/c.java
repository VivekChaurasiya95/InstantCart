package in.swiggy.android.feature.dbbpopup.datamanager;

import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f48284a;
    public int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f48284a == cVar.f48284a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.f48284a) * 31);
    }

    public final String toString() {
        return "LastShownInfo(lastShownTime=" + this.f48284a + ", totalCount=" + this.b + ")";
    }
}
