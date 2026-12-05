package com.mixpanel.android.sessionreplay.models;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b0 extends c0 {

    @NotNull
    public static final a0 Companion = new a0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f23650e = {null, new kotlinx.serialization.internal.e(h0.f23677a, 0), null};
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f23651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23652d;

    public /* synthetic */ b0(String str, int i2, int i3, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, z.f23704a.getDescriptor());
            throw null;
        }
        this.b = i3;
        this.f23651c = list;
        if ((i2 & 4) == 0) {
            this.f23652d = "position";
        } else {
            this.f23652d = str;
        }
    }

    @Override // com.mixpanel.android.sessionreplay.models.c0
    public final String a() {
        return this.f23652d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.b == b0Var.b && Intrinsics.e(this.f23651c, b0Var.f23651c) && Intrinsics.e(this.f23652d, b0Var.f23652d);
    }

    public final int hashCode() {
        return this.f23652d.hashCode() + androidx.camera.camera2.internal.l.d(Integer.hashCode(this.b) * 31, 31, this.f23651c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PositionData(source=");
        sb.append(this.b);
        sb.append(", positions=");
        sb.append(this.f23651c);
        sb.append(", discriminator=");
        return androidx.camera.camera2.internal.l.v(sb, this.f23652d, ")");
    }
}
