package in.swiggy.android.commons.breadcrumb.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h extends b {

    @NotNull
    public static final g Companion = new g();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31866c;

    public /* synthetic */ h(int i2, String str, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, f.f31865a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f31866c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.b, hVar.b) && this.f31866c == hVar.f31866c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31866c) + (this.b.hashCode() * 31);
    }

    @Override // in.swiggy.android.commons.breadcrumb.model.b
    public final String toString() {
        return "BC -> DeepLink: " + this.b + ", Processed: " + this.f31866c;
    }

    public h(String str) {
        this.b = str;
        this.f31866c = true;
    }
}
