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
public final class t2 extends x2 {

    @NotNull
    public static final s2 Companion = new s2();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f26257g = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(24))};
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f26258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f26259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f26261f;

    public /* synthetic */ t2(int i2, String str, Float f2, Float f3, boolean z, Map map) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, r2.f26246a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26258c = null;
        } else {
            this.f26258c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f26259d = null;
        } else {
            this.f26259d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f26260e = true;
        } else {
            this.f26260e = z;
        }
        if ((i2 & 16) == 0) {
            this.f26261f = null;
        } else {
            this.f26261f = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return Intrinsics.e(this.b, t2Var.b) && Intrinsics.e(this.f26258c, t2Var.f26258c) && Intrinsics.e(this.f26259d, t2Var.f26259d) && this.f26260e == t2Var.f26260e && Intrinsics.e(this.f26261f, t2Var.f26261f);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Float f2 = this.f26258c;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f26259d;
        int iC = defpackage.w.c((iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.f26260e);
        Map map = this.f26261f;
        return iC + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Provider(assetId=");
        sb.append(this.b);
        sb.append(", overrideWidth=");
        sb.append(this.f26258c);
        sb.append(", overrideHeight=");
        sb.append(this.f26259d);
        sb.append(", isOverrideInRelativePixels=");
        sb.append(this.f26260e);
        sb.append(", imageMetaInfo=");
        return androidx.appcompat.widget.a1.n(sb, this.f26261f, ")");
    }

    public t2(String str, Float f2, Float f3, boolean z, Map map) {
        str.getClass();
        this.b = str;
        this.f26258c = f2;
        this.f26259d = f3;
        this.f26260e = z;
        this.f26261f = map;
    }

    public /* synthetic */ t2(int i2, String str, Map map) {
        this(str, null, null, true, (i2 & 16) != 0 ? null : map);
    }
}
