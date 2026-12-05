package in.swiggy.android.searchlandingkit.model;

import defpackage.w;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63803a;
    public final int b;

    public /* synthetic */ d(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, b.f63802a.getDescriptor());
            throw null;
        }
        this.f63803a = i3;
        this.b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f63803a == dVar.f63803a && this.b == dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f63803a) * 31);
    }

    public final String toString() {
        return w.l("RecentTabsConfig(maximumNumberOfLines=", ", maximumItems=", this.f63803a, this.b, ")");
    }

    public d() {
        this.f63803a = 2;
        this.b = 5;
    }
}
