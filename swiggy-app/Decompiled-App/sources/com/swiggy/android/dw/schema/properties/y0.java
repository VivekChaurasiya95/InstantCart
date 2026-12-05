package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y0 {

    @NotNull
    public static final x0 Companion = new x0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26291a;

    public /* synthetic */ y0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f26291a = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, w0.f26276a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && Intrinsics.e(this.f26291a, ((y0) obj).f26291a);
    }

    public final int hashCode() {
        return this.f26291a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ClickTargetV1(cta=", this.f26291a, ")");
    }
}
