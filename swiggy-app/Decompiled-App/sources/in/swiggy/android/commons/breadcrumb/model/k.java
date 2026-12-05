package in.swiggy.android.commons.breadcrumb.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k extends b {

    @NotNull
    public static final j Companion = new j();
    public final String b;

    public /* synthetic */ k(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            a2.b(i2, 1, i.f31867a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.b, ((k) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return w.k("BC -> ", this.b);
    }
}
