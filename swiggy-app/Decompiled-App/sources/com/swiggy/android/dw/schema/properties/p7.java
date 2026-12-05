package com.swiggy.android.dw.schema.properties;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p7 extends u7 {

    @NotNull
    public static final o7 Companion = new o7();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26240c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(26))};
    public final Map b;

    public /* synthetic */ p7(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.b = map;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, n7.f26231a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p7) && Intrinsics.e(this.b, ((p7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Click(fields=" + this.b + ")";
    }

    public p7(LinkedHashMap linkedHashMap) {
        this.b = linkedHashMap;
    }
}
