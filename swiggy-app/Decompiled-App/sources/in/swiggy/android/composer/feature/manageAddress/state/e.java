package in.swiggy.android.composer.feature.manageAddress.state;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y2 f37986a;
    public final y2 b;

    public e(h1 h1Var, h1 h1Var2) {
        h1Var.getClass();
        h1Var2.getClass();
        this.f37986a = h1Var;
        this.b = h1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f37986a, eVar.f37986a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37986a.hashCode() * 31);
    }

    public final String toString() {
        return "GenericSectionHeaderUiState(title=" + this.f37986a + ", contentDescription=" + this.b + ")";
    }
}
