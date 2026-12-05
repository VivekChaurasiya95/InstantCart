package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m7 {

    @NotNull
    public static final l7 Companion = new l7();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26224a;
    public final boolean b;

    public /* synthetic */ m7(int i2, boolean z, boolean z2) {
        this.f26224a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = true;
        } else {
            this.b = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7)) {
            return false;
        }
        m7 m7Var = (m7) obj;
        return this.f26224a == m7Var.f26224a && this.b == m7Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f26224a) * 31);
    }

    public final String toString() {
        return "VideoUIConfig(showOnLoad=" + this.f26224a + ", showOnClick=" + this.b + ")";
    }

    public m7(boolean z, boolean z2) {
        this.f26224a = z;
        this.b = z2;
    }

    public /* synthetic */ m7() {
        this(false, true);
    }
}
