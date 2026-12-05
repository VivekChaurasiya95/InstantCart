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
public final class t7 extends u7 {

    @NotNull
    public static final s7 Companion = new s7();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26265c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(27))};
    public final Map b;

    public /* synthetic */ t7(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.b = map;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, r7.f26250a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t7) && Intrinsics.e(this.b, ((t7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Impression(fields=" + this.b + ")";
    }

    public t7(LinkedHashMap linkedHashMap) {
        this.b = linkedHashMap;
    }
}
