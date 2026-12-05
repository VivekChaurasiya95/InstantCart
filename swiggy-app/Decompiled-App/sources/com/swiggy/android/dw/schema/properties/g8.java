package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g8 extends k8 {

    @NotNull
    public static final f8 Companion = new f8();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f26168g = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a8(2)), null, null, null, null};
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f26172f;

    public /* synthetic */ g8(int i2, List list, float f2, float f3, float f4, float f5) {
        if (31 != (i2 & 31)) {
            kotlinx.serialization.internal.a2.b(i2, 31, e8.f26158a.getDescriptor());
            throw null;
        }
        this.b = list;
        this.f26169c = f2;
        this.f26170d = f3;
        this.f26171e = f4;
        this.f26172f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8)) {
            return false;
        }
        g8 g8Var = (g8) obj;
        return Intrinsics.e(this.b, g8Var.b) && Float.compare(this.f26169c, g8Var.f26169c) == 0 && Float.compare(this.f26170d, g8Var.f26170d) == 0 && Float.compare(this.f26171e, g8Var.f26171e) == 0 && Float.compare(this.f26172f, g8Var.f26172f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26172f) + androidx.appcompat.widget.a1.c(this.f26171e, androidx.appcompat.widget.a1.c(this.f26170d, androidx.appcompat.widget.a1.c(this.f26169c, this.b.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HolographicEffect(colors=");
        sb.append(this.b);
        sb.append(", glareIntensity=");
        sb.append(this.f26169c);
        sb.append(", glareWidth=");
        com.google.android.gms.internal.ads.a.x(sb, this.f26170d, ", angle=", this.f26171e, ", speed=");
        return androidx.activity.a.h(this.f26172f, ")", sb);
    }
}
