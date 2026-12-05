package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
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
public final class x0 extends f1 {

    @NotNull
    public static final w0 Companion = new w0();
    public static final Lazy[] y;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25988m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final s5 v;
    public final s4 w;
    public final String x;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        y = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(1)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(2)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(3)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(4)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(5)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(6)), null};
    }

    public x0(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, s5 s5Var, s4 s4Var, String str2) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, v0.f25976a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25978c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25978c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25979d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25979d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25980e = -2.0f;
        } else {
            this.f25980e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25981f = -2.0f;
        } else {
            this.f25981f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25982g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25982g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25983h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25983h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25984i = true;
        } else {
            this.f25984i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25985j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25985j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25986k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25986k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25987l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25987l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.f25988m = i3;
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
        if ((1048576 & i2) == 0) {
            this.v = null;
        } else {
            this.v = s5Var;
        }
        if ((2097152 & i2) == 0) {
            this.w = null;
        } else {
            this.w = s4Var;
        }
        if ((i2 & 4194304) == 0) {
            this.x = null;
        } else {
            this.x = str2;
        }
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
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.e(this.b, x0Var.b) && Float.compare(this.f25978c, x0Var.f25978c) == 0 && Float.compare(this.f25979d, x0Var.f25979d) == 0 && Float.compare(this.f25980e, x0Var.f25980e) == 0 && Float.compare(this.f25981f, x0Var.f25981f) == 0 && Float.compare(this.f25982g, x0Var.f25982g) == 0 && Float.compare(this.f25983h, x0Var.f25983h) == 0 && this.f25984i == x0Var.f25984i && Intrinsics.e(this.f25985j, x0Var.f25985j) && Intrinsics.e(this.f25986k, x0Var.f25986k) && Intrinsics.e(this.f25987l, x0Var.f25987l) && this.f25988m == x0Var.f25988m && Float.compare(this.n, x0Var.n) == 0 && Intrinsics.e(this.o, x0Var.o) && Intrinsics.e(this.p, x0Var.p) && Intrinsics.e(this.q, x0Var.q) && Intrinsics.e(this.r, x0Var.r) && Intrinsics.e(this.s, x0Var.s) && Intrinsics.e(this.t, x0Var.t) && Intrinsics.e(this.u, x0Var.u) && Intrinsics.e(this.v, x0Var.v) && Intrinsics.e(this.w, x0Var.w) && Intrinsics.e(this.x, x0Var.x);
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
        return this.f25987l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25988m, (this.f25987l.hashCode() + com.appsflyer.internal.k.c(this.f25986k, com.appsflyer.internal.k.c(this.f25985j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25983h, androidx.appcompat.widget.a1.c(this.f25982g, androidx.appcompat.widget.a1.c(this.f25981f, androidx.appcompat.widget.a1.c(this.f25980e, androidx.appcompat.widget.a1.c(this.f25979d, androidx.appcompat.widget.a1.c(this.f25978c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25984i), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.o;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.p;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.q;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.r;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.s);
        Map map = this.t;
        int iD2 = androidx.camera.camera2.internal.l.d((iD + (map == null ? 0 : map.hashCode())) * 31, 31, this.u);
        s5 s5Var = this.v;
        int iHashCode4 = (iD2 + (s5Var == null ? 0 : s5Var.hashCode())) * 31;
        s4 s4Var = this.w;
        int iHashCode5 = (iHashCode4 + (s4Var == null ? 0 : s4Var.hashCode())) * 31;
        String str = this.x;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25988m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25981f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25986k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25983h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25982g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25978c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25979d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25985j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25980e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25984i;
    }

    public final String toString() {
        String strA = s1.a(this.f25988m);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("SvgDataModel(id=", this.b, ", offsetX=", this.f25978c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25979d, ", width=", this.f25980e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25981f, ", minWidth=", this.f25982g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25983h, ", isVisible=", this.f25984i, ", padding=");
        sbJ.append(this.f25985j);
        sbJ.append(", margin=");
        sbJ.append(this.f25986k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25987l);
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
        sbJ.append(", src=");
        sbJ.append(this.v);
        sbJ.append(", placeholder=");
        sbJ.append(this.w);
        sbJ.append(", tint=");
        return androidx.camera.camera2.internal.l.v(sbJ, this.x, ")");
    }
}
