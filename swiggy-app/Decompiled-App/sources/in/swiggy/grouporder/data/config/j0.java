package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class j0 {

    @NotNull
    public static final i0 Companion = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84431a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84433d;

    public /* synthetic */ j0(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, h0.f84426a.getDescriptor());
            throw null;
        }
        this.f84431a = str;
        this.b = str2;
        this.f84432c = str3;
        this.f84433d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f84431a, j0Var.f84431a) && Intrinsics.e(this.b, j0Var.b) && Intrinsics.e(this.f84432c, j0Var.f84432c) && Intrinsics.e(this.f84433d, j0Var.f84433d);
    }

    public final int hashCode() {
        return this.f84433d.hashCode() + defpackage.w.b(defpackage.w.b(this.f84431a.hashCode() * 31, 31, this.b), 31, this.f84432c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("MenuCrouton(ctaTitle=", this.f84431a, ", subtitle=", this.b, ", itemCount="), this.f84432c, ", itemCountDefault=", this.f84433d, ")");
    }
}
