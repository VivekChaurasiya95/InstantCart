package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m extends q {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26219c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(11))};
    public final Map b;

    public /* synthetic */ m(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.b = map;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, k.f26206a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.b, ((m) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "StringMap(value=" + this.b + ")";
    }

    public m(Map map) {
        map.getClass();
        this.b = map;
    }
}
