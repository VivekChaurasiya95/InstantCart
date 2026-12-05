package in.swiggy.android.compass.reverseGeocode;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c0 {

    @NotNull
    public static final b0 Companion = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33083a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33084c;

    public /* synthetic */ c0(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a0.f33080a.getDescriptor());
            throw null;
        }
        this.f33083a = str;
        this.b = str2;
        this.f33084c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f33083a, c0Var.f33083a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f33084c, c0Var.f33084c);
    }

    public final int hashCode() {
        return this.f33084c.hashCode() + defpackage.w.b(this.f33083a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("RgRequestHeaders(clientId=", this.f33083a, ", source=", this.b, ", recommendsId="), this.f33084c, ")");
    }

    public c0(String str) {
        str.getClass();
        this.f33083a = "android-consumer-app";
        this.b = "address";
        this.f33084c = str;
    }
}
