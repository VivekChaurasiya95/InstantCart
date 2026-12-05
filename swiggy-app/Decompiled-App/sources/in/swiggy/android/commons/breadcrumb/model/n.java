package in.swiggy.android.commons.breadcrumb.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class n extends b {

    @NotNull
    public static final m Companion = new m();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31869c;

    public /* synthetic */ n(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, l.f31868a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f31869c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f31869c, nVar.f31869c);
    }

    public final int hashCode() {
        return this.f31869c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return w.n("BC -> ", this.b, " -> ", this.f31869c);
    }

    public n(String str, String str2) {
        this.b = str;
        this.f31869c = str2;
    }
}
