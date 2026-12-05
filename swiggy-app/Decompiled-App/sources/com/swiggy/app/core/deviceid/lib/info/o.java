package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26460a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26461c;

    public /* synthetic */ o(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            kotlinx.serialization.internal.a2.b(i2, 7, m.f26450a.getDescriptor());
            throw null;
        }
        this.f26460a = str;
        this.b = str2;
        this.f26461c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f26460a, oVar.f26460a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f26461c, oVar.f26461c);
    }

    public final int hashCode() {
        return this.f26461c.hashCode() + defpackage.w.b(this.f26460a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("Camera(type=", this.f26460a, ", orientation=", this.b, ", name="), this.f26461c, ")");
    }

    public o(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.f26460a = str;
        this.b = str2;
        this.f26461c = str3;
    }
}
