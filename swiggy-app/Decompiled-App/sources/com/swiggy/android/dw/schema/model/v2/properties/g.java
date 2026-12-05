package com.swiggy.android.dw.schema.model.v2.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g extends h {

    @NotNull
    public static final f Companion = new f();
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26089c;

    public /* synthetic */ g(String str, float f2, int i2) {
        this.b = (i2 & 1) == 0 ? 1.0f : f2;
        if ((i2 & 2) == 0) {
            this.f26089c = "#000000";
        } else {
            this.f26089c = str;
        }
    }

    @Override // com.swiggy.android.dw.schema.model.v2.properties.h
    public final float a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.b, gVar.b) == 0 && Intrinsics.e(this.f26089c, gVar.f26089c);
    }

    public final int hashCode() {
        return this.f26089c.hashCode() + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "Solid(width=" + this.b + ", color=" + this.f26089c + ")";
    }

    public g(float f2, String str) {
        str.getClass();
        this.b = f2;
        this.f26089c = str;
    }
}
