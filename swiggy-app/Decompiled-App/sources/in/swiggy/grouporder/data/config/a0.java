package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class a0 {

    @NotNull
    public static final z Companion = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84396a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f84402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f84403i;

    public /* synthetic */ a0(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (511 != (i2 & 511)) {
            a2.b(i2, 511, y.f84478a.getDescriptor());
            throw null;
        }
        this.f84396a = str;
        this.b = str2;
        this.f84397c = str3;
        this.f84398d = str4;
        this.f84399e = str5;
        this.f84400f = str6;
        this.f84401g = str7;
        this.f84402h = str8;
        this.f84403i = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f84396a, a0Var.f84396a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f84397c, a0Var.f84397c) && Intrinsics.e(this.f84398d, a0Var.f84398d) && Intrinsics.e(this.f84399e, a0Var.f84399e) && Intrinsics.e(this.f84400f, a0Var.f84400f) && Intrinsics.e(this.f84401g, a0Var.f84401g) && Intrinsics.e(this.f84402h, a0Var.f84402h) && Intrinsics.e(this.f84403i, a0Var.f84403i);
    }

    public final int hashCode() {
        return this.f84403i.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84396a.hashCode() * 31, 31, this.b), 31, this.f84397c), 31, this.f84398d), 31, this.f84399e), 31, this.f84400f), 31, this.f84401g), 31, this.f84402h);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("JoinGroupHalfCard(loadingTitle=", this.f84396a, ", primaryCta=", this.b, ", secondaryCta=");
        androidx.compose.ui.unit.a.z(sbW, this.f84397c, ", subtitle=", this.f84398d, ", successTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f84399e, ", title=", this.f84400f, ", image=");
        androidx.compose.ui.unit.a.z(sbW, this.f84401g, ", assetType=", this.f84402h, ", videoId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f84403i, ")");
    }
}
