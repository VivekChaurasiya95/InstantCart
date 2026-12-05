package in.swiggy.android.mediabucketizer.model;

import defpackage.w;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55631a;
    public final int b;

    public /* synthetic */ f(int i2, int i3, int i4) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.f55630a.getDescriptor());
            throw null;
        }
        this.f55631a = i3;
        this.b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f55631a == fVar.f55631a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f55631a) * 31);
    }

    public final String toString() {
        return w.l("Range(start=", ", end=", this.f55631a, this.b, ")");
    }
}
