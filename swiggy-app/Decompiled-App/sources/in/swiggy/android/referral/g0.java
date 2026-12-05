package in.swiggy.android.referral;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62606a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62607c;

    public /* synthetic */ g0(int i2, int i3, String str, String str2) {
        this.f62606a = (i2 & 1) == 0 ? 0 : i3;
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f62607c = "";
        } else {
            this.f62607c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f62606a == g0Var.f62606a && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f62607c, g0Var.f62607c);
    }

    public final int hashCode() {
        return this.f62607c.hashCode() + defpackage.w.b(Integer.hashCode(this.f62606a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(androidx.compose.ui.unit.a.n(this.f62606a, "ToingReferralRiveDataModel(minOSVersion=", ", blacklistedModels=", this.b, ", blacklistedManufactures="), this.f62607c, ")");
    }

    public g0() {
        this.f62606a = 0;
        this.b = "";
        this.f62607c = "";
    }
}
