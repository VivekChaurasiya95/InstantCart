package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class p0 {

    @NotNull
    public static final o0 Companion = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84448a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84450d;

    public /* synthetic */ p0(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, n0.f84442a.getDescriptor());
            throw null;
        }
        this.f84448a = str;
        this.b = str2;
        this.f84449c = str3;
        this.f84450d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.e(this.f84448a, p0Var.f84448a) && Intrinsics.e(this.b, p0Var.b) && Intrinsics.e(this.f84449c, p0Var.f84449c) && Intrinsics.e(this.f84450d, p0Var.f84450d);
    }

    public final int hashCode() {
        return this.f84450d.hashCode() + defpackage.w.b(defpackage.w.b(this.f84448a.hashCode() * 31, 31, this.b), 31, this.f84449c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("QrScreen(primaryCta=", this.f84448a, ", secondaryCta=", this.b, ", subtitle="), this.f84449c, ", title=", this.f84450d, ")");
    }
}
