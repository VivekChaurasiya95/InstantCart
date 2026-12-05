package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class x {

    @NotNull
    public static final w Companion = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84473a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84477f;

    public /* synthetic */ x(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, v.f84472a.getDescriptor());
            throw null;
        }
        this.f84473a = str;
        this.b = str2;
        this.f84474c = str3;
        this.f84475d = str4;
        this.f84476e = str5;
        this.f84477f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f84473a, xVar.f84473a) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f84474c, xVar.f84474c) && Intrinsics.e(this.f84475d, xVar.f84475d) && Intrinsics.e(this.f84476e, xVar.f84476e) && Intrinsics.e(this.f84477f, xVar.f84477f);
    }

    public final int hashCode() {
        return this.f84477f.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84473a.hashCode() * 31, 31, this.b), 31, this.f84474c), 31, this.f84475d), 31, this.f84476e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HomeCrouton(checkoutTitle=", this.f84473a, ", croutonTitle=", this.b, ", viewFullMenu=");
        androidx.compose.ui.unit.a.z(sbW, this.f84474c, ", orderPlacedTitle=", this.f84475d, ", orderPlacedTitlePrefix=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f84476e, ", orderPlacedSubtitle=", this.f84477f, ")");
    }
}
