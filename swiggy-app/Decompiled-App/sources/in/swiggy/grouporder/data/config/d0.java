package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class d0 {

    @NotNull
    public static final c0 Companion = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84412a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84416f;

    public /* synthetic */ d0(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, b0.f84404a.getDescriptor());
            throw null;
        }
        this.f84412a = str;
        this.b = str2;
        this.f84413c = str3;
        this.f84414d = str4;
        this.f84415e = str5;
        this.f84416f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f84412a, d0Var.f84412a) && Intrinsics.e(this.b, d0Var.b) && Intrinsics.e(this.f84413c, d0Var.f84413c) && Intrinsics.e(this.f84414d, d0Var.f84414d) && Intrinsics.e(this.f84415e, d0Var.f84415e) && Intrinsics.e(this.f84416f, d0Var.f84416f);
    }

    public final int hashCode() {
        return this.f84416f.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f84412a.hashCode() * 31, 31, this.b), 31, this.f84413c), 31, this.f84414d), 31, this.f84415e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LeaveGroupHalfCard(loadingTitle=", this.f84412a, ", primaryCta=", this.b, ", secondaryCta=");
        androidx.compose.ui.unit.a.z(sbW, this.f84413c, ", subtitle=", this.f84414d, ", successTitle=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f84415e, ", title=", this.f84416f, ")");
    }
}
