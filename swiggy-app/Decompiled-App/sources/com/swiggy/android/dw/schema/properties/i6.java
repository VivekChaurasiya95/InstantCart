package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i6 {

    @NotNull
    public static final h6 Companion = new h6();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26184d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(18)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26185a;
    public final a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26186c;

    public /* synthetic */ i6(int i2, String str, a2 a2Var, boolean z) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, g6.f26166a.getDescriptor());
            throw null;
        }
        this.f26185a = str;
        this.b = a2Var;
        if ((i2 & 4) == 0) {
            this.f26186c = true;
        } else {
            this.f26186c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) obj;
        return Intrinsics.e(this.f26185a, i6Var.f26185a) && Intrinsics.e(this.b, i6Var.b) && this.f26186c == i6Var.f26186c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f26186c) + ((this.b.hashCode() + (this.f26185a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextHighlight(tag=");
        sb.append(this.f26185a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", hasClosingTag=");
        return defpackage.w.q(sb, this.f26186c, ")");
    }
}
