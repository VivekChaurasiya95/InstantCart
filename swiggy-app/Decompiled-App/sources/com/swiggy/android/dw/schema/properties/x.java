package com.swiggy.android.dw.schema.properties;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class x extends b0 {

    @NotNull
    public static final w Companion = new w();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26284d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(13)), null};
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26285c;

    public x(int i2, int i3, List list) {
        this.b = (i2 & 1) == 0 ? EmptyList.f87280a : list;
        if ((i2 & 2) == 0) {
            this.f26285c = 90;
        } else {
            this.f26285c = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.b, xVar.b) && this.f26285c == xVar.f26285c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26285c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "LinearGradientV2(colorList=" + this.b + ", angle=" + this.f26285c + ")";
    }

    public x(int i2, ArrayList arrayList) {
        this.b = arrayList;
        this.f26285c = i2;
    }
}
