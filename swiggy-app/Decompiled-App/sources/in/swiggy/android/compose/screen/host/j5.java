package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35101a;
    public final in.swiggy.dls.componentkit.basecrouton.models.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35104e;

    public j5(boolean z, in.swiggy.dls.componentkit.basecrouton.models.i iVar, String str, boolean z2, String str2) {
        this.f35101a = z;
        this.b = iVar;
        this.f35102c = str;
        this.f35103d = z2;
        this.f35104e = str2;
    }

    public static j5 a(j5 j5Var, boolean z, in.swiggy.dls.componentkit.basecrouton.models.i iVar, String str, boolean z2, String str2, int i2) {
        if ((i2 & 1) != 0) {
            z = j5Var.f35101a;
        }
        boolean z3 = z;
        if ((i2 & 2) != 0) {
            iVar = j5Var.b;
        }
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = iVar;
        if ((i2 & 4) != 0) {
            str = j5Var.f35102c;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            z2 = j5Var.f35103d;
        }
        boolean z4 = z2;
        if ((i2 & 16) != 0) {
            str2 = j5Var.f35104e;
        }
        j5Var.getClass();
        str3.getClass();
        return new j5(z3, iVar2, str3, z4, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return this.f35101a == j5Var.f35101a && Intrinsics.e(this.b, j5Var.b) && this.f35102c.equals(j5Var.f35102c) && this.f35103d == j5Var.f35103d && Intrinsics.e(this.f35104e, j5Var.f35104e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f35101a) * 31;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = this.b;
        int iC = defpackage.w.c(defpackage.w.b((iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31, 31, this.f35102c), 31, this.f35103d);
        String str = this.f35104e;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LandingCollectionCartCroutonUiState(visible=");
        sb.append(this.f35101a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", accessibilityLabel=");
        androidx.compose.ui.unit.a.A(sb, this.f35102c, ", animateRemoval=", this.f35103d, ", eoUnlockAnimationUrl=");
        return androidx.camera.camera2.internal.l.v(sb, this.f35104e, ")");
    }
}
