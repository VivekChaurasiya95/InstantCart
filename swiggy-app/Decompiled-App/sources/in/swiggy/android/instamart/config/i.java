package in.swiggy.android.instamart.config;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f53420a;
    public final h b;

    public /* synthetic */ i(int i2, e eVar, h hVar) {
        if ((i2 & 1) == 0) {
            this.f53420a = null;
        } else {
            this.f53420a = eVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = hVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f53420a, iVar.f53420a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        e eVar = this.f53420a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        h hVar = this.b;
        return iHashCode + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "IMDifferentialAssortmentBrandingConfig(featuredProductCard=" + this.f53420a + ", imReel=" + this.b + ")";
    }

    public i() {
        this.f53420a = null;
        this.b = null;
    }
}
