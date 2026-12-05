package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class s0 {

    @NotNull
    public static final r0 Companion = new r0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84459a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84460c;

    public /* synthetic */ s0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, q0.f84451a.getDescriptor());
            throw null;
        }
        this.f84459a = str;
        this.b = str2;
        this.f84460c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Intrinsics.e(this.f84459a, s0Var.f84459a) && Intrinsics.e(this.b, s0Var.b) && Intrinsics.e(this.f84460c, s0Var.f84460c);
    }

    public final int hashCode() {
        return this.f84460c.hashCode() + defpackage.w.b(this.f84459a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("Toast(cartLock=", this.f84459a, ", itemsRevertedError=", this.b, ", genericError="), this.f84460c, ")");
    }
}
