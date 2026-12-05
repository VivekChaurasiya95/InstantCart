package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.x7;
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
public final class k1 {

    @NotNull
    public static final j1 Companion = new j1();
    public static final Lazy[] w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26051a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c8 f26052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c8 f26053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f26055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f26056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f26057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e5 f26058i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f26059j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f26060k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f26061l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f26062m;
    public final com.swiggy.android.dw.schema.properties.b0 n;
    public final com.swiggy.android.dw.schema.model.v2.properties.h o;
    public final com.swiggy.android.dw.schema.properties.v0 p;
    public final com.swiggy.android.dw.schema.properties.c q;
    public final List r;
    public final Map s;
    public final List t;
    public final List u;
    public Boolean v;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        w = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(24)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(25)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(26)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(27)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(28)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(29)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h1(0)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h1(1)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h1(2))};
    }

    public k1(int i2, float f2, float f3, c8 c8Var, c8 c8Var2, float f4, float f5, float f6, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, com.swiggy.android.dw.schema.properties.s1 s1Var, float f7, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.model.v2.properties.h hVar, com.swiggy.android.dw.schema.properties.v0 v0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, List list3) {
        int i3;
        if ((i2 & 1) == 0) {
            this.f26051a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26051a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f26052c = com.swiggy.android.dw.schema.utils.a.f26299a;
        } else {
            this.f26052c = c8Var;
        }
        if ((i2 & 8) == 0) {
            this.f26053d = com.swiggy.android.dw.schema.utils.a.b;
        } else {
            this.f26053d = c8Var2;
        }
        if ((i2 & 16) == 0) {
            this.f26054e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26054e = f4;
        }
        if ((i2 & 32) == 0) {
            this.f26055f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26055f = f5;
        }
        if ((i2 & 64) == 0) {
            this.f26056g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26056g = f6;
        }
        if ((i2 & 128) == 0) {
            this.f26057h = true;
        } else {
            this.f26057h = z;
        }
        if ((i2 & 256) == 0) {
            this.f26058i = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f26058i = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f26059j = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f26059j = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f26060k = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f26060k = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.f26061l = i3;
        this.f26062m = (i2 & 4096) == 0 ? 1.0f : f7;
        if ((i2 & 8192) == 0) {
            b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.n = null;
        } else {
            this.n = b0Var;
        }
        if ((i2 & 16384) == 0) {
            b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.o = null;
        } else {
            this.o = hVar;
        }
        if ((32768 & i2) == 0) {
            b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.p = null;
        } else {
            this.p = v0Var;
        }
        if ((65536 & i2) == 0) {
            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.q = null;
        } else {
            this.q = cVar;
        }
        this.r = (131072 & i2) == 0 ? EmptyList.f87280a : list;
        this.s = (262144 & i2) == 0 ? com.swiggy.android.dw.schema.utils.a.f26303f : map;
        this.t = (524288 & i2) == 0 ? EmptyList.f87280a : list2;
        this.u = (i2 & 1048576) == 0 ? EmptyList.f87280a : list3;
        this.v = null;
    }

    public static k1 a(float f2, float f3, c8 c8Var, c8 c8Var2, float f4, float f5, float f6, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, int i2, float f7, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.model.v2.properties.h hVar, com.swiggy.android.dw.schema.properties.v0 v0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, List list3) {
        c8Var.getClass();
        c8Var2.getClass();
        e5Var.getClass();
        e5Var2.getClass();
        b1Var.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        return new k1(f2, f3, c8Var, c8Var2, f4, f5, f6, z, e5Var, e5Var2, b1Var, i2, f7, b0Var, hVar, v0Var, cVar, list, map, list2, list3);
    }

    public static /* synthetic */ k1 b(k1 k1Var, float f2, float f3, x7 x7Var, x7 x7Var2, float f4, float f5, float f6, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, float f7, com.swiggy.android.dw.schema.properties.a0 a0Var, int i2) {
        float f8 = (i2 & 1) != 0 ? k1Var.f26051a : f2;
        float f9 = (i2 & 2) != 0 ? k1Var.b : f3;
        c8 c8Var = (i2 & 4) != 0 ? k1Var.f26052c : x7Var;
        c8 c8Var2 = (i2 & 8) != 0 ? k1Var.f26053d : x7Var2;
        float f10 = (i2 & 16) != 0 ? k1Var.f26054e : f4;
        float f11 = (i2 & 32) != 0 ? k1Var.f26055f : f5;
        float f12 = (i2 & 64) != 0 ? k1Var.f26056g : f6;
        boolean z2 = (i2 & 128) != 0 ? k1Var.f26057h : z;
        e5 e5Var3 = (i2 & 256) != 0 ? k1Var.f26058i : e5Var;
        e5 e5Var4 = (i2 & 512) != 0 ? k1Var.f26059j : e5Var2;
        com.swiggy.android.dw.schema.properties.b1 b1Var2 = (i2 & 1024) != 0 ? k1Var.f26060k : b1Var;
        int i3 = k1Var.f26061l;
        float f13 = (i2 & 4096) != 0 ? k1Var.f26062m : f7;
        com.swiggy.android.dw.schema.properties.b0 b0Var = (i2 & 8192) != 0 ? k1Var.n : a0Var;
        com.swiggy.android.dw.schema.model.v2.properties.h hVar = (i2 & 16384) != 0 ? k1Var.o : null;
        com.swiggy.android.dw.schema.properties.v0 v0Var = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? k1Var.p : null;
        com.swiggy.android.dw.schema.properties.c cVar = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? k1Var.q : null;
        List list = k1Var.r;
        Map map = (i2 & 262144) != 0 ? k1Var.s : null;
        List list2 = k1Var.t;
        List list3 = k1Var.u;
        k1Var.getClass();
        return a(f8, f9, c8Var, c8Var2, f10, f11, f12, z2, e5Var3, e5Var4, b1Var2, i3, f13, b0Var, hVar, v0Var, cVar, list, map, list2, list3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return Float.compare(this.f26051a, k1Var.f26051a) == 0 && Float.compare(this.b, k1Var.b) == 0 && Intrinsics.e(this.f26052c, k1Var.f26052c) && Intrinsics.e(this.f26053d, k1Var.f26053d) && Float.compare(this.f26054e, k1Var.f26054e) == 0 && Float.compare(this.f26055f, k1Var.f26055f) == 0 && Float.compare(this.f26056g, k1Var.f26056g) == 0 && this.f26057h == k1Var.f26057h && Intrinsics.e(this.f26058i, k1Var.f26058i) && Intrinsics.e(this.f26059j, k1Var.f26059j) && Intrinsics.e(this.f26060k, k1Var.f26060k) && this.f26061l == k1Var.f26061l && Float.compare(this.f26062m, k1Var.f26062m) == 0 && Intrinsics.e(this.n, k1Var.n) && Intrinsics.e(this.o, k1Var.o) && Intrinsics.e(this.p, k1Var.p) && Intrinsics.e(this.q, k1Var.q) && Intrinsics.e(this.r, k1Var.r) && Intrinsics.e(this.s, k1Var.s) && Intrinsics.e(this.t, k1Var.t) && Intrinsics.e(this.u, k1Var.u);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.f26062m, androidx.camera.camera2.internal.l.b(this.f26061l, (this.f26060k.hashCode() + com.appsflyer.internal.k.c(this.f26059j, com.appsflyer.internal.k.c(this.f26058i, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f26056g, androidx.appcompat.widget.a1.c(this.f26055f, androidx.appcompat.widget.a1.c(this.f26054e, (this.f26053d.hashCode() + ((this.f26052c.hashCode() + androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f26051a) * 31, 31)) * 31)) * 31, 31), 31), 31), 31, this.f26057h), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.n;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.model.v2.properties.h hVar = this.o;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.v0 v0Var = this.p;
        int iHashCode3 = (iHashCode2 + (v0Var == null ? 0 : v0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.q;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.r);
        Map map = this.s;
        return this.u.hashCode() + androidx.camera.camera2.internal.l.d((iD + (map != null ? map.hashCode() : 0)) * 31, 31, this.t);
    }

    public final String toString() {
        String strA = com.swiggy.android.dw.schema.properties.s1.a(this.f26061l);
        StringBuilder sbT = defpackage.w.t("ViewData(offsetX=", this.f26051a, ", offsetY=", this.b, ", width=");
        sbT.append(this.f26052c);
        sbT.append(", height=");
        sbT.append(this.f26053d);
        sbT.append(", minWidth=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f26054e, ", minHeight=", this.f26055f, ", aspectRatio=");
        com.appsflyer.internal.k.z(sbT, this.f26056g, ", isVisible=", this.f26057h, ", padding=");
        sbT.append(this.f26058i);
        sbT.append(", margin=");
        sbT.append(this.f26059j);
        sbT.append(", cornerRadius=");
        sbT.append(this.f26060k);
        sbT.append(", elevation=");
        sbT.append(strA);
        sbT.append(", alpha=");
        sbT.append(this.f26062m);
        sbT.append(", background=");
        sbT.append(this.n);
        sbT.append(", border=");
        sbT.append(this.o);
        sbT.append(", clickTarget=");
        sbT.append(this.p);
        sbT.append(", accessibility=");
        sbT.append(this.q);
        sbT.append(", behaviours=");
        sbT.append(this.r);
        sbT.append(", analytics=");
        sbT.append(this.s);
        sbT.append(", effects=");
        sbT.append(this.t);
        sbT.append(", dataBindings=");
        return androidx.appcompat.widget.a1.m(sbT, this.u, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k1(float f2, float f3, c8 c8Var, c8 c8Var2, float f4, float f5, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, int i2, float f6, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.model.v2.properties.h hVar, com.swiggy.android.dw.schema.properties.v0 v0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, int i3) {
        int i4;
        com.swiggy.android.dw.schema.properties.b0 b0Var2;
        com.swiggy.android.dw.schema.model.v2.properties.h hVar2;
        com.swiggy.android.dw.schema.properties.v0 v0Var2;
        com.swiggy.android.dw.schema.properties.c cVar2;
        float f7 = (i3 & 1) != 0 ? 0.0f : f2;
        float f8 = (i3 & 2) != 0 ? 0.0f : f3;
        c8 c8Var3 = (i3 & 4) != 0 ? com.swiggy.android.dw.schema.utils.a.f26299a : c8Var;
        c8 c8Var4 = (i3 & 8) != 0 ? com.swiggy.android.dw.schema.utils.a.b : c8Var2;
        float f9 = (i3 & 16) != 0 ? 0.0f : f4;
        float f10 = (i3 & 32) != 0 ? 0.0f : f5;
        boolean z2 = (i3 & 128) != 0 ? true : z;
        e5 e5Var3 = (i3 & 256) != 0 ? com.swiggy.android.dw.schema.utils.a.f26300c : e5Var;
        e5 e5Var4 = (i3 & 512) != 0 ? com.swiggy.android.dw.schema.utils.a.f26301d : e5Var2;
        com.swiggy.android.dw.schema.properties.b1 b1Var2 = (i3 & 1024) != 0 ? com.swiggy.android.dw.schema.utils.a.f26302e : b1Var;
        if ((i3 & Barcode.FORMAT_PDF417) != 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i4 = 0;
        } else {
            i4 = i2;
        }
        float f11 = (i3 & 4096) != 0 ? 1.0f : f6;
        if ((i3 & 8192) != 0) {
            b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
            b0Var2 = null;
        } else {
            b0Var2 = b0Var;
        }
        if ((i3 & 16384) != 0) {
            b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
            hVar2 = null;
        } else {
            hVar2 = hVar;
        }
        if ((32768 & i3) != 0) {
            b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
            v0Var2 = null;
        } else {
            v0Var2 = v0Var;
        }
        if ((65536 & i3) != 0) {
            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
            cVar2 = null;
        } else {
            cVar2 = cVar;
        }
        this(f7, f8, c8Var3, c8Var4, f9, f10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2, e5Var3, e5Var4, b1Var2, i4, f11, b0Var2, hVar2, v0Var2, cVar2, (131072 & i3) != 0 ? EmptyList.f87280a : list, (262144 & i3) != 0 ? com.swiggy.android.dw.schema.utils.a.f26303f : map, (i3 & 524288) != 0 ? EmptyList.f87280a : list2, EmptyList.f87280a);
    }

    public k1(float f2, float f3, c8 c8Var, c8 c8Var2, float f4, float f5, float f6, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, int i2, float f7, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.model.v2.properties.h hVar, com.swiggy.android.dw.schema.properties.v0 v0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, List list3) {
        c8Var.getClass();
        c8Var2.getClass();
        e5Var.getClass();
        e5Var2.getClass();
        b1Var.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f26051a = f2;
        this.b = f3;
        this.f26052c = c8Var;
        this.f26053d = c8Var2;
        this.f26054e = f4;
        this.f26055f = f5;
        this.f26056g = f6;
        this.f26057h = z;
        this.f26058i = e5Var;
        this.f26059j = e5Var2;
        this.f26060k = b1Var;
        this.f26061l = i2;
        this.f26062m = f7;
        this.n = b0Var;
        this.o = hVar;
        this.p = v0Var;
        this.q = cVar;
        this.r = list;
        this.s = map;
        this.t = list2;
        this.u = list3;
    }
}
