package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i7 extends j7 {

    @NotNull
    public static final h7 Companion = new h7();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f26187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f26188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26189e;

    public /* synthetic */ i7(int i2, String str, Float f2, Float f3, boolean z) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, g7.f26167a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26187c = null;
        } else {
            this.f26187c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f26188d = null;
        } else {
            this.f26188d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f26189e = true;
        } else {
            this.f26189e = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7)) {
            return false;
        }
        i7 i7Var = (i7) obj;
        return Intrinsics.e(this.b, i7Var.b) && Intrinsics.e(this.f26187c, i7Var.f26187c) && Intrinsics.e(this.f26188d, i7Var.f26188d) && this.f26189e == i7Var.f26189e;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Float f2 = this.f26187c;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f26188d;
        return Boolean.hashCode(this.f26189e) + ((iHashCode2 + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Provider(assetId=" + this.b + ", overrideWidth=" + this.f26187c + ", overrideHeight=" + this.f26188d + ", isOverrideInRelativePixels=" + this.f26189e + ")";
    }

    public i7(String str, Float f2, Float f3, boolean z) {
        str.getClass();
        this.b = str;
        this.f26187c = f2;
        this.f26188d = f3;
        this.f26189e = z;
    }
}
