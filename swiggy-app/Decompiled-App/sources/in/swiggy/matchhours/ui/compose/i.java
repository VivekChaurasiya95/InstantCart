package in.swiggy.matchhours.ui.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.state.f f85290a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f85293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85294f;

    public i(in.swiggy.matchhours_kit.state.f fVar, boolean z, String str, String str2, String str3, boolean z2) {
        this.f85290a = fVar;
        this.b = z;
        this.f85291c = str;
        this.f85292d = str2;
        this.f85293e = str3;
        this.f85294f = z2;
    }

    public static i a(i iVar, boolean z, boolean z2, int i2) {
        in.swiggy.matchhours_kit.state.f fVar = iVar.f85290a;
        if ((i2 & 2) != 0) {
            z = iVar.b;
        }
        boolean z3 = z;
        String str = iVar.f85291c;
        String str2 = iVar.f85292d;
        String str3 = iVar.f85293e;
        if ((i2 & 32) != 0) {
            z2 = iVar.f85294f;
        }
        iVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new i(fVar, z3, str, str2, str3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f85290a, iVar.f85290a) && this.b == iVar.b && Intrinsics.e(this.f85291c, iVar.f85291c) && Intrinsics.e(this.f85292d, iVar.f85292d) && Intrinsics.e(this.f85293e, iVar.f85293e) && this.f85294f == iVar.f85294f;
    }

    public final int hashCode() {
        in.swiggy.matchhours_kit.state.f fVar = this.f85290a;
        return Boolean.hashCode(this.f85294f) + w.b(w.b(w.b(w.c((fVar == null ? 0 : fVar.hashCode()) * 31, 31, this.b), 31, this.f85291c), 31, this.f85292d), 31, this.f85293e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatchHourFloatyUiState(state=");
        sb.append(this.f85290a);
        sb.append(", isVisible=");
        sb.append(this.b);
        sb.append(", anchorAssetUrl=");
        androidx.compose.ui.unit.a.z(sb, this.f85291c, ", slideOutAssetUrl=", this.f85292d, ", closeAssetUrl=");
        return x0.n(sb, this.f85293e, ", isPaused=", this.f85294f, ")");
    }

    public /* synthetic */ i() {
        this(null, false, "", "", "", false);
    }
}
