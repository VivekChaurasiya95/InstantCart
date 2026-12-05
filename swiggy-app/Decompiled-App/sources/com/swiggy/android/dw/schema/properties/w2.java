package com.swiggy.android.dw.schema.properties;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w2 extends x2 {

    @NotNull
    public static final v2 Companion = new v2();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy[] f26277i;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f26279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f26280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f26282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f26283h;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26277i = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(25)), null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(26)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(27))};
    }

    public /* synthetic */ w2(int i2, List list, String str, Float f2, Float f3, boolean z, Map map, Map map2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, u2.f26269a.getDescriptor());
            throw null;
        }
        this.b = list;
        this.f26278c = str;
        if ((i2 & 4) == 0) {
            this.f26279d = null;
        } else {
            this.f26279d = f2;
        }
        if ((i2 & 8) == 0) {
            this.f26280e = null;
        } else {
            this.f26280e = f3;
        }
        if ((i2 & 16) == 0) {
            this.f26281f = true;
        } else {
            this.f26281f = z;
        }
        if ((i2 & 32) == 0) {
            this.f26282g = null;
        } else {
            this.f26282g = map;
        }
        if ((i2 & 64) == 0) {
            this.f26283h = null;
        } else {
            this.f26283h = map2;
        }
    }

    public static w2 a(w2 w2Var, ArrayList arrayList, String str, Float f2, Float f3, boolean z, Map map, int i2) {
        if ((i2 & 2) != 0) {
            str = w2Var.f26278c;
        }
        String str2 = str;
        Map map2 = w2Var.f26282g;
        w2Var.getClass();
        str2.getClass();
        return new w2(arrayList, str2, f2, f3, z, map2, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return Intrinsics.e(this.b, w2Var.b) && Intrinsics.e(this.f26278c, w2Var.f26278c) && Intrinsics.e(this.f26279d, w2Var.f26279d) && Intrinsics.e(this.f26280e, w2Var.f26280e) && this.f26281f == w2Var.f26281f && Intrinsics.e(this.f26282g, w2Var.f26282g) && Intrinsics.e(this.f26283h, w2Var.f26283h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.b.hashCode() * 31, 31, this.f26278c);
        Float f2 = this.f26279d;
        int iHashCode = (iB + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f26280e;
        int iC = defpackage.w.c((iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.f26281f);
        Map map = this.f26282g;
        int iHashCode2 = (iC + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f26283h;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("TransformedProvider(assetIds=", ", transformation=", this.f26278c, this.b, ", overrideWidth=");
        sbK.append(this.f26279d);
        sbK.append(", overrideHeight=");
        sbK.append(this.f26280e);
        sbK.append(", isOverrideInRelativePixels=");
        sbK.append(this.f26281f);
        sbK.append(", assetEncoding=");
        sbK.append(this.f26282g);
        sbK.append(", imageMetaInfo=");
        return androidx.appcompat.widget.a1.n(sbK, this.f26283h, ")");
    }

    public w2(List list, String str, Float f2, Float f3, boolean z, Map map, Map map2) {
        list.getClass();
        this.b = list;
        this.f26278c = str;
        this.f26279d = f2;
        this.f26280e = f3;
        this.f26281f = z;
        this.f26282g = map;
        this.f26283h = map2;
    }

    public /* synthetic */ w2(EmptyList emptyList) {
        this(emptyList, "", null, null, true, null, null);
    }
}
