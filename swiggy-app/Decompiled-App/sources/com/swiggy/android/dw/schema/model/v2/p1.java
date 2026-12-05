package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p1 {

    @NotNull
    public static final o1 Companion = new o1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26081d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new h1(4)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26082a;
    public final SystemTheme b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d1 f26083c;

    public /* synthetic */ p1(int i2, String str, SystemTheme systemTheme, d1 d1Var) {
        if ((i2 & 1) == 0) {
            this.f26082a = null;
        } else {
            this.f26082a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = systemTheme;
        }
        if ((i2 & 4) == 0) {
            this.f26083c = new d1();
        } else {
            this.f26083c = d1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return Intrinsics.e(this.f26082a, p1Var.f26082a) && this.b == p1Var.b && Intrinsics.e(this.f26083c, p1Var.f26083c);
    }

    public final int hashCode() {
        String str = this.f26082a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SystemTheme systemTheme = this.b;
        return this.f26083c.f26013a.hashCode() + ((iHashCode + (systemTheme != null ? systemTheme.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WidgetTheme(parentTheme=" + this.f26082a + ", systemTheme=" + this.b + ", values=" + this.f26083c + ")";
    }
}
