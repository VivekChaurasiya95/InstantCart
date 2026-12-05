package in.swiggy.android.discovery.reorder;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f42336a;
    public final String b;

    public /* synthetic */ l(int i2, String str, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, j.f42335a.getDescriptor());
            throw null;
        }
        this.f42336a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f42336a == lVar.f42336a && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f42336a) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("ReorderOnSearchConfig(isSearchBarEnabled=", ", searchBarText=", this.b, this.f42336a, ")");
    }

    public l() {
        this.f42336a = true;
        this.b = "Search by restaurant or dish";
    }
}
