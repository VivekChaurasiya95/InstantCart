package com.swiggy.android.dw.schema.model.v2;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d1 {

    @NotNull
    public static final c1 Companion = new c1();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(19))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f26013a;

    public /* synthetic */ d1(int i2, Map map) {
        if ((i2 & 1) == 0) {
            this.f26013a = kotlin.collections.p0.c();
        } else {
            this.f26013a = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && Intrinsics.e(this.f26013a, ((d1) obj).f26013a);
    }

    public final int hashCode() {
        return this.f26013a.hashCode();
    }

    public final String toString() {
        return "ThemeProperties(colors=" + this.f26013a + ")";
    }

    public d1() {
        this.f26013a = kotlin.collections.p0.c();
    }
}
