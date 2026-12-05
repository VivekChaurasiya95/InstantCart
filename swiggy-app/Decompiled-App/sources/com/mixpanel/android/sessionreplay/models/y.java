package com.mixpanel.android.sessionreplay.models;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y extends c0 {

    @NotNull
    public static final x Companion = new x();
    public final g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23703c;

    public /* synthetic */ y(int i2, g0 g0Var, String str) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, w.f23702a.getDescriptor());
            throw null;
        }
        this.b = g0Var;
        if ((i2 & 2) == 0) {
            this.f23703c = "node";
        } else {
            this.f23703c = str;
        }
    }

    @Override // com.mixpanel.android.sessionreplay.models.c0
    public final String a() {
        return this.f23703c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.b, yVar.b) && Intrinsics.e(this.f23703c, yVar.f23703c);
    }

    public final int hashCode() {
        return this.f23703c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "NodeData(node=" + this.b + ", discriminator=" + this.f23703c + ")";
    }
}
