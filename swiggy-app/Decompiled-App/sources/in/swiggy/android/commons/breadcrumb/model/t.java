package in.swiggy.android.commons.breadcrumb.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t extends b {

    @NotNull
    public static final s Companion = new s();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31874c;

    public /* synthetic */ t(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, r.f31873a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f31874c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f31874c, tVar.f31874c);
    }

    public final int hashCode() {
        return this.f31874c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return w.n("BC -> WidgetId: ", this.b, ", WidgetType: ", this.f31874c);
    }
}
