package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84435a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84439f;

    public /* synthetic */ l(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, j.f84430a.getDescriptor());
            throw null;
        }
        this.f84435a = str;
        this.b = str2;
        this.f84436c = str3;
        this.f84437d = str4;
        this.f84438e = str5;
        this.f84439f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f84435a, lVar.f84435a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f84436c, lVar.f84436c) && Intrinsics.e(this.f84437d, lVar.f84437d) && Intrinsics.e(this.f84438e, lVar.f84438e) && Intrinsics.e(this.f84439f, lVar.f84439f);
    }

    public final int hashCode() {
        return this.f84439f.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84435a.hashCode() * 31, 31, this.b), 31, this.f84436c), 31, this.f84437d), 31, this.f84438e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DeleteGroupHalfCard(loadingTitle=", this.f84435a, ", primaryCta=", this.b, ", secondaryCta=");
        androidx.compose.ui.unit.a.z(sbW, this.f84436c, ", subtitle=", this.f84437d, ", successTitle=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f84438e, ", title=", this.f84439f, ")");
    }
}
