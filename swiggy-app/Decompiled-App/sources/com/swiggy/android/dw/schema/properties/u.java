package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.d
@kotlinx.serialization.g
public final class u extends b0 {

    @NotNull
    public static final t Companion = new t();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26267d;

    public /* synthetic */ u(int i2, int i3, String str, String str2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, s.f26251a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f26266c = str2;
        if ((i2 & 4) == 0) {
            this.f26267d = 2;
        } else {
            this.f26267d = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f26266c, uVar.f26266c) && this.f26267d == uVar.f26267d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26267d) + defpackage.w.b(this.b.hashCode() * 31, 31, this.f26266c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(defpackage.w.w("LinearGradient(startColor=", this.b, ", endColor=", this.f26266c, ", orientation="), this.f26267d, ")");
    }
}
