package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e0 extends f1 {

    @NotNull
    public static final d0 Companion = new d0();
    public static final Lazy[] y;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25880m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final x3 v;
    public final int w;
    public final String x;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        y = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(9)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(12)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(13)), null, null};
    }

    public e0(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, x3 x3Var, k3 k3Var, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, c0.f25857a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25870c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25870c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25871d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25871d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25872e = -2.0f;
        } else {
            this.f25872e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25873f = -2.0f;
        } else {
            this.f25873f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25874g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25874g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25875h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25875h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25876i = true;
        } else {
            this.f25876i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25877j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25877j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25878k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25878k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25879l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25879l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.f25880m = 0;
        } else {
            this.f25880m = s1Var.f26253a;
        }
        this.n = (i2 & 4096) == 0 ? 1.0f : f8;
        if ((i2 & 8192) == 0) {
            b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.o = null;
        } else {
            this.o = b0Var;
        }
        if ((i2 & 16384) == 0) {
            b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.p = null;
        } else {
            this.p = m0Var;
        }
        if ((32768 & i2) == 0) {
            b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.q = null;
        } else {
            this.q = y0Var;
        }
        if ((65536 & i2) == 0) {
            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.r = null;
        } else {
            this.r = cVar;
        }
        this.s = (131072 & i2) == 0 ? EmptyList.f87280a : list;
        this.t = (262144 & i2) == 0 ? com.swiggy.android.dw.schema.utils.a.f26303f : map;
        this.u = (524288 & i2) == 0 ? EmptyList.f87280a : list2;
        this.v = (1048576 & i2) == 0 ? w3.INSTANCE : x3Var;
        if ((2097152 & i2) == 0) {
            k3.Companion.getClass();
            this.w = 0;
        } else {
            this.w = k3Var.f26208a;
        }
        this.x = (i2 & 4194304) == 0 ? "#000000" : str2;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.c a() {
        return this.r;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float b() {
        return this.n;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final Map c() {
        return this.t;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b0 d() {
        return this.o;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List e() {
        return this.s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.b, e0Var.b) && Float.compare(this.f25870c, e0Var.f25870c) == 0 && Float.compare(this.f25871d, e0Var.f25871d) == 0 && Float.compare(this.f25872e, e0Var.f25872e) == 0 && Float.compare(this.f25873f, e0Var.f25873f) == 0 && Float.compare(this.f25874g, e0Var.f25874g) == 0 && Float.compare(this.f25875h, e0Var.f25875h) == 0 && this.f25876i == e0Var.f25876i && Intrinsics.e(this.f25877j, e0Var.f25877j) && Intrinsics.e(this.f25878k, e0Var.f25878k) && Intrinsics.e(this.f25879l, e0Var.f25879l) && this.f25880m == e0Var.f25880m && Float.compare(this.n, e0Var.n) == 0 && Intrinsics.e(this.o, e0Var.o) && Intrinsics.e(this.p, e0Var.p) && Intrinsics.e(this.q, e0Var.q) && Intrinsics.e(this.r, e0Var.r) && Intrinsics.e(this.s, e0Var.s) && Intrinsics.e(this.t, e0Var.t) && Intrinsics.e(this.u, e0Var.u) && Intrinsics.e(this.v, e0Var.v) && this.w == e0Var.w && Intrinsics.e(this.x, e0Var.x);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.m0 f() {
        return this.p;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.y0 g() {
        return this.q;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b1 h() {
        return this.f25879l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25880m, (this.f25879l.hashCode() + com.appsflyer.internal.k.c(this.f25878k, com.appsflyer.internal.k.c(this.f25877j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25875h, androidx.appcompat.widget.a1.c(this.f25874g, androidx.appcompat.widget.a1.c(this.f25873f, androidx.appcompat.widget.a1.c(this.f25872e, androidx.appcompat.widget.a1.c(this.f25871d, androidx.appcompat.widget.a1.c(this.f25870c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25876i), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.o;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.p;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.q;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.r;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.s);
        Map map = this.t;
        return this.x.hashCode() + androidx.camera.camera2.internal.l.b(this.w, (this.v.hashCode() + androidx.camera.camera2.internal.l.d((iD + (map != null ? map.hashCode() : 0)) * 31, 31, this.u)) * 31, 31);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25880m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25873f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25878k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25875h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25874g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25870c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25871d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25877j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25872e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25876i;
    }

    public final String toString() {
        String strA = s1.a(this.f25880m);
        String strA2 = k3.a(this.w);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("LineDataModel(id=", this.b, ", offsetX=", this.f25870c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25871d, ", width=", this.f25872e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25873f, ", minWidth=", this.f25874g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25875h, ", isVisible=", this.f25876i, ", padding=");
        sbJ.append(this.f25877j);
        sbJ.append(", margin=");
        sbJ.append(this.f25878k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25879l);
        sbJ.append(", elevation=");
        sbJ.append(strA);
        sbJ.append(", alpha=");
        sbJ.append(this.n);
        sbJ.append(", background=");
        sbJ.append(this.o);
        sbJ.append(", border=");
        sbJ.append(this.p);
        sbJ.append(", clickTarget=");
        sbJ.append(this.q);
        sbJ.append(", accessibility=");
        sbJ.append(this.r);
        sbJ.append(", behaviours=");
        sbJ.append(this.s);
        sbJ.append(", analytics=");
        sbJ.append(this.t);
        sbJ.append(", effects=");
        sbJ.append(this.u);
        sbJ.append(", lineType=");
        sbJ.append(this.v);
        sbJ.append(", lineOrientation=");
        sbJ.append(strA2);
        sbJ.append(", lineColor=");
        return androidx.camera.camera2.internal.l.v(sbJ, this.x, ")");
    }
}
