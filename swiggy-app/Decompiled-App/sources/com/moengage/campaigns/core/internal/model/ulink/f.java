package com.moengage.campaigns.core.internal.model.ulink;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23866a;
    public final kotlinx.serialization.json.d b;

    public /* synthetic */ f(int i2, int i3, kotlinx.serialization.json.d dVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.f23865a.getDescriptor());
            throw null;
        }
        this.f23866a = i3;
        this.b = dVar;
    }

    public final int a() {
        return this.f23866a;
    }

    public final kotlinx.serialization.json.d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f23866a == fVar.f23866a && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        return this.b.f88608a.hashCode() + (Integer.hashCode(this.f23866a) * 31);
    }

    public final String toString() {
        return "UniversalLinkClickDebugMetaData(retryCount=" + this.f23866a + ", retryReason=" + this.b + ')';
    }

    public f(int i2, kotlinx.serialization.json.d dVar) {
        this.f23866a = i2;
        this.b = dVar;
    }
}
