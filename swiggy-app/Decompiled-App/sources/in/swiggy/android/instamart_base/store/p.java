package in.swiggy.android.instamart_base.store;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54255a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f54256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f54257d;

    public /* synthetic */ p(int i2, int i3, double d2, double d3, c cVar) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, n.f54254a.getDescriptor());
            throw null;
        }
        this.f54255a = i3;
        this.b = d2;
        this.f54256c = d3;
        this.f54257d = cVar;
    }

    public final c a() {
        return this.f54257d;
    }

    public final double b() {
        return this.f54256c;
    }

    public final double c() {
        return this.b;
    }

    public final int d() {
        return this.f54255a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f54255a == pVar.f54255a && Double.compare(this.b, pVar.b) == 0 && Double.compare(this.f54256c, pVar.f54256c) == 0 && Intrinsics.e(this.f54257d, pVar.f54257d);
    }

    public final int hashCode() {
        return this.f54257d.hashCode() + a1.b(this.f54256c, a1.b(this.b, Integer.hashCode(this.f54255a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TertiaryCartConstraints(maxItemsCount=");
        sb.append(this.f54255a);
        sb.append(", maxCartWeight=");
        sb.append(this.b);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", maxCartVolume=", this.f54256c, ", bulkCartConstraints=");
        sb.append(this.f54257d);
        sb.append(")");
        return sb.toString();
    }

    public p(int i2, double d2, double d3, c cVar) {
        this.f54255a = i2;
        this.b = d2;
        this.f54256c = d3;
        this.f54257d = cVar;
    }
}
