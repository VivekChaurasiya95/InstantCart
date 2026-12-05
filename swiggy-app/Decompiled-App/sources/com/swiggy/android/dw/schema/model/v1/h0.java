package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.s4;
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
public final class h0 extends f1 {
    public static final Lazy[] C;

    @NotNull
    public static final g0 Companion = new g0();
    public final s4 A;
    public final a4 B;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25894m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final String v;
    public final int w;
    public final s4 x;
    public final i4 y;
    public final float z;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        C = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(14)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(15)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(17)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(18)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(19)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(20)), null};
    }

    public h0(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, String str2, m2 m2Var, s4 s4Var, i4 i4Var, float f9, s4 s4Var2, a4 a4Var) {
        int i3;
        int i4;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, f0.f25881a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25884c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25884c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25885d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25885d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25886e = -2.0f;
        } else {
            this.f25886e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25887f = -2.0f;
        } else {
            this.f25887f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25888g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25888g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25889h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25889h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25890i = true;
        } else {
            this.f25890i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25891j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25891j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25892k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25892k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25893l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25893l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.f25894m = i3;
        if ((i2 & 4096) == 0) {
            this.n = 1.0f;
        } else {
            this.n = f8;
        }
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
        this.v = (1048576 & i2) == 0 ? "" : str2;
        if ((2097152 & i2) == 0) {
            m2.Companion.getClass();
            i4 = 2;
        } else {
            i4 = m2Var.f26221a;
        }
        this.w = i4;
        if ((4194304 & i2) == 0) {
            this.x = null;
        } else {
            this.x = s4Var;
        }
        this.y = (8388608 & i2) == 0 ? f4.INSTANCE : i4Var;
        if ((16777216 & i2) == 0) {
            this.z = 1.0f;
        } else {
            this.z = f9;
        }
        if ((33554432 & i2) == 0) {
            this.A = null;
        } else {
            this.A = s4Var2;
        }
        if ((i2 & 67108864) == 0) {
            this.B = null;
        } else {
            this.B = a4Var;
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
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.b, h0Var.b) && Float.compare(this.f25884c, h0Var.f25884c) == 0 && Float.compare(this.f25885d, h0Var.f25885d) == 0 && Float.compare(this.f25886e, h0Var.f25886e) == 0 && Float.compare(this.f25887f, h0Var.f25887f) == 0 && Float.compare(this.f25888g, h0Var.f25888g) == 0 && Float.compare(this.f25889h, h0Var.f25889h) == 0 && this.f25890i == h0Var.f25890i && Intrinsics.e(this.f25891j, h0Var.f25891j) && Intrinsics.e(this.f25892k, h0Var.f25892k) && Intrinsics.e(this.f25893l, h0Var.f25893l) && this.f25894m == h0Var.f25894m && Float.compare(this.n, h0Var.n) == 0 && Intrinsics.e(this.o, h0Var.o) && Intrinsics.e(this.p, h0Var.p) && Intrinsics.e(this.q, h0Var.q) && Intrinsics.e(this.r, h0Var.r) && Intrinsics.e(this.s, h0Var.s) && Intrinsics.e(this.t, h0Var.t) && Intrinsics.e(this.u, h0Var.u) && Intrinsics.e(this.v, h0Var.v) && this.w == h0Var.w && Intrinsics.e(this.x, h0Var.x) && Intrinsics.e(this.y, h0Var.y) && Float.compare(this.z, h0Var.z) == 0 && Intrinsics.e(this.A, h0Var.A) && Intrinsics.e(this.B, h0Var.B);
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
        return this.f25893l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25894m, (this.f25893l.hashCode() + com.appsflyer.internal.k.c(this.f25892k, com.appsflyer.internal.k.c(this.f25891j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25889h, androidx.appcompat.widget.a1.c(this.f25888g, androidx.appcompat.widget.a1.c(this.f25887f, androidx.appcompat.widget.a1.c(this.f25886e, androidx.appcompat.widget.a1.c(this.f25885d, androidx.appcompat.widget.a1.c(this.f25884c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25890i), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.o;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.p;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.q;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.r;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.s);
        Map map = this.t;
        int iB = androidx.camera.camera2.internal.l.b(this.w, defpackage.w.b(androidx.camera.camera2.internal.l.d((iD + (map == null ? 0 : map.hashCode())) * 31, 31, this.u), 31, this.v), 31);
        s4 s4Var = this.x;
        int iC2 = androidx.appcompat.widget.a1.c(this.z, (this.y.hashCode() + ((iB + (s4Var == null ? 0 : s4Var.hashCode())) * 31)) * 31, 31);
        s4 s4Var2 = this.A;
        int iHashCode4 = (iC2 + (s4Var2 == null ? 0 : s4Var2.hashCode())) * 31;
        a4 a4Var = this.B;
        return iHashCode4 + (a4Var != null ? a4Var.hashCode() : 0);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25894m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25887f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25892k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25889h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25888g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25884c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25885d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25891j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25886e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25890i;
    }

    public final String toString() {
        String strA = s1.a(this.f25894m);
        String strA2 = m2.a(this.w);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("LottieDataModel(id=", this.b, ", offsetX=", this.f25884c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25885d, ", width=", this.f25886e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25887f, ", minWidth=", this.f25888g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25889h, ", isVisible=", this.f25890i, ", padding=");
        sbJ.append(this.f25891j);
        sbJ.append(", margin=");
        sbJ.append(this.f25892k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25893l);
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
        androidx.compose.ui.unit.a.z(sbJ, this.v, ", scaleType=", strA2, ", placeholder=");
        sbJ.append(this.x);
        sbJ.append(", repeatMode=");
        sbJ.append(this.y);
        sbJ.append(", speed=");
        sbJ.append(this.z);
        sbJ.append(", fallbackImage=");
        sbJ.append(this.A);
        sbJ.append(", dynamicDataDelegates=");
        sbJ.append(this.B);
        sbJ.append(")");
        return sbJ.toString();
    }
}
