package in.swiggy.android.commons.breadcrumb.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class e extends b {

    @NotNull
    public static final d Companion = new d();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31864c;

    public /* synthetic */ e(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, c.f31863a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f31864c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f31864c, eVar.f31864c);
    }

    public final int hashCode() {
        return this.f31864c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return w.n("BC -> Activity Launch: ", this.b, ", Mode: ", this.f31864c);
    }

    public e(String str, String str2) {
        this.b = str;
        this.f31864c = str2;
    }
}
