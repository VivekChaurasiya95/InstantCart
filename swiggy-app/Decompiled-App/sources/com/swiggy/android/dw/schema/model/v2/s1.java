package com.swiggy.android.dw.schema.model.v2;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s1 {

    @NotNull
    public static final r1 Companion = new r1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26100c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new h1(5))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26101a;
    public final Map b;

    public /* synthetic */ s1(int i2, String str, Map map) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, q1.f26091a.getDescriptor());
            throw null;
        }
        this.f26101a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return Intrinsics.e(this.f26101a, s1Var.f26101a) && Intrinsics.e(this.b, s1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26101a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetThemeSet(defaultTheme=" + this.f26101a + ", themes=" + this.b + ")";
    }
}
