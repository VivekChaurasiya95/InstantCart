package in.swiggy.android.compose.search.cart;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.dls.componentkit.basecrouton.models.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36024a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36026d;

    public /* synthetic */ e(boolean z, i iVar, String str, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : iVar, (i2 & 4) != 0 ? "" : str, false);
    }

    public static e a(e eVar, int i2) {
        i iVar = (i2 & 2) != 0 ? eVar.b : null;
        String str = eVar.f36025c;
        boolean z = (i2 & 8) != 0 ? eVar.f36026d : true;
        eVar.getClass();
        str.getClass();
        return new e(false, iVar, str, z);
    }

    public final boolean b() {
        return this.f36024a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f36024a == eVar.f36024a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f36025c, eVar.f36025c) && this.f36026d == eVar.f36026d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f36024a) * 31;
        i iVar = this.b;
        return Boolean.hashCode(this.f36026d) + w.b((iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31, 31, this.f36025c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchCartCroutonUiState(visible=");
        sb.append(this.f36024a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", accessibilityLabel=");
        return x0.n(sb, this.f36025c, ", animateRemoval=", this.f36026d, ")");
    }

    public e(boolean z, i iVar, String str, boolean z2) {
        str.getClass();
        this.f36024a = z;
        this.b = iVar;
        this.f36025c = str;
        this.f36026d = z2;
    }
}
