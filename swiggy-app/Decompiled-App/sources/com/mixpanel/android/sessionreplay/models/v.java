package com.mixpanel.android.sessionreplay.models;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v extends c0 {

    @NotNull
    public static final u Companion = new u();
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23701d;

    public /* synthetic */ v(int i2, int i3, int i4, String str) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, t.f23699a.getDescriptor());
            throw null;
        }
        this.b = i3;
        this.f23700c = i4;
        if ((i2 & 4) == 0) {
            this.f23701d = "dimension";
        } else {
            this.f23701d = str;
        }
    }

    @Override // com.mixpanel.android.sessionreplay.models.c0
    public final String a() {
        return this.f23701d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.b == vVar.b && this.f23700c == vVar.f23700c && Intrinsics.e(this.f23701d, vVar.f23701d);
    }

    public final int hashCode() {
        return this.f23701d.hashCode() + androidx.camera.camera2.internal.l.b(this.f23700c, Integer.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.u("DimensionData(width=", ", height=", this.b, this.f23700c, ", discriminator="), this.f23701d, ")");
    }

    public v(int i2, int i3) {
        this.b = i2;
        this.f23700c = i3;
        this.f23701d = "dimension";
    }
}
