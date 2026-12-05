package in.swiggy.android.instamart_base.store;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54207a;
    public final double b;

    public /* synthetic */ c(double d2, int i2, int i3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f54206a.getDescriptor());
            throw null;
        }
        this.f54207a = i3;
        this.b = d2;
    }

    public final int a() {
        return this.f54207a;
    }

    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f54207a == cVar.f54207a && Double.compare(this.b, cVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.f54207a) * 31);
    }

    public final String toString() {
        return "BulkCartConstraints(minItemCount=" + this.f54207a + ", minWeightInGrams=" + this.b + ")";
    }

    public c(int i2, double d2) {
        this.f54207a = i2;
        this.b = d2;
    }
}
